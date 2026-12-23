import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

/**
 * Moves default-package classes into package p000 (forward) or back (reverse).
 * Java source cannot reference default-package classes from a named package, but R8 output does.
 * usage: RemapTool forward|reverse in.jar out.jar
 */
public class RemapTool {
    static final String PKG = "p000/";
    static final Set<String> noInitOut = new TreeSet<>();
    /** compiled code does `new C; dup; invokespecial C.<init>()V`; the original dex has `new C` only -> drop dup+invokespecial */
    static byte[] stripNoInit(byte[] data, Map<String,String> noInit) {
        ClassReader cr = new ClassReader(data);
        org.objectweb.asm.tree.ClassNode cn = new org.objectweb.asm.tree.ClassNode();
        cr.accept(cn, 0);
        for (Object mo : cn.methods) {
            org.objectweb.asm.tree.MethodNode mn = (org.objectweb.asm.tree.MethodNode) mo;
            for (org.objectweb.asm.tree.AbstractInsnNode in : mn.instructions.toArray()) {
                if (in.getOpcode() == Opcodes.INVOKESPECIAL) {
                    org.objectweb.asm.tree.MethodInsnNode mi = (org.objectweb.asm.tree.MethodInsnNode) in;
                    if (mi.name.equals("<init>") && mi.desc.equals("()V") && noInit.containsKey(mi.owner)) {
                        String sup = noInit.get(mi.owner);
                        if (sup.equals("java/lang/Object")) {          // what R8 emitted: Object.<init> on the new instance
                            System.err.println("  <init> of " + mi.owner + " -> Object.<init> in " + cn.name + "." + mn.name);
                            mi.owner = "java/lang/Object";
                        } else {
                            org.objectweb.asm.tree.AbstractInsnNode p = mi.getPrevious();
                            if (p != null && p.getOpcode() == Opcodes.DUP) {
                                mn.instructions.remove(p); mn.instructions.remove(mi);
                                System.err.println("  stripped <init> of " + mi.owner + " in " + cn.name + "." + mn.name);
                            }
                        }
                    }
                }
            }
        }
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cn.accept(cw);
        return cw.toByteArray();
    }
    public static void main(String[] a) throws Exception {
        final boolean fwd = a[0].equals("forward");
        final Map<String,String> noInit = new HashMap<>();
        if (!fwd && a.length > 3) {   // reverse: 4th arg = file with original names of classes lacking <init>
            for (String l : java.nio.file.Files.readAllLines(java.nio.file.Paths.get(a[3]))) if (!l.isBlank()) { String[] p = l.trim().split(" "); noInit.put(p[0], p.length > 1 ? p[1] : "java/lang/Object"); }
        }
        Remapper rm = new Remapper() {
            @Override public String map(String n) {
                if (fwd) return n.indexOf('/') < 0 ? PKG + n : n;
                return (n.startsWith(PKG) && n.indexOf('/', PKG.length()) < 0) ? n.substring(PKG.length()) : n;
            }
        };
        try (ZipInputStream in = new ZipInputStream(new FileInputStream(a[1]));
             ZipOutputStream out = new ZipOutputStream(new FileOutputStream(a[2]))) {
            ZipEntry e; int n = 0;
            while ((e = in.getNextEntry()) != null) {
                if (e.isDirectory()) continue;
                byte[] data = in.readAllBytes();
                String name = e.getName();
                if (name.endsWith(".class")) {
                    ClassReader cr = new ClassReader(data);
                    if (fwd) {
                        org.objectweb.asm.tree.ClassNode cn = new org.objectweb.asm.tree.ClassNode();
                        cr.accept(cn, ClassReader.SKIP_CODE);
                        boolean has = false; for (Object m : cn.methods) if (((org.objectweb.asm.tree.MethodNode) m).name.equals("<init>")) has = true;
                        if (!has && (cn.access & (Opcodes.ACC_INTERFACE | Opcodes.ACC_ABSTRACT | Opcodes.ACC_ANNOTATION)) == 0) {
                            noInitOut.add(cn.name + " " + cn.superName);
                            ClassWriter cw0 = new ClassWriter(0);
                            cr.accept(new ClassVisitor(Opcodes.ASM9, cw0) {
                                @Override public void visitEnd() {
                                    MethodVisitor mv = super.visitMethod(Opcodes.ACC_PUBLIC, "<init>", "()V", null, null);
                                    mv.visitCode(); mv.visitVarInsn(Opcodes.ALOAD, 0);
                                    mv.visitMethodInsn(Opcodes.INVOKESPECIAL, cn.superName, "<init>", "()V", false);
                                    mv.visitInsn(Opcodes.RETURN); mv.visitMaxs(1, 1); mv.visitEnd();
                                    super.visitEnd();
                                }
                            }, 0);
                            cr = new ClassReader(cw0.toByteArray());
                        }
                    }
                    ClassWriter cw = new ClassWriter(0);
                    ClassVisitor sink = cw;
                    if (fwd) {   // compile-classpath only: un-hide synthetic (non-bridge) members so javac can call them
                        sink = new ClassVisitor(Opcodes.ASM9, cw) {
                            int fix(int acc) { if ((acc & Opcodes.ACC_STATIC) != 0) return acc & ~(Opcodes.ACC_BRIDGE | Opcodes.ACC_SYNTHETIC); return ((acc & Opcodes.ACC_BRIDGE) != 0) ? acc : (acc & ~Opcodes.ACC_SYNTHETIC); }
                            @Override public void visit(int v, int acc, String n, String sig, String sup, String[] itf) { super.visit(v, fix(acc), n, sig, sup, itf); }
                            @Override public MethodVisitor visitMethod(int acc, String n, String d, String sig, String[] ex) { return super.visitMethod(fix(acc), n, d, sig, ex); }
                            @Override public FieldVisitor visitField(int acc, String n, String d, String sig, Object val) { return super.visitField(fix(acc), n, d, sig, val); }
                        };
                    }
                    cr.accept(new ClassRemapper(sink, rm), 0);
                    data = cw.toByteArray();
                    if (!fwd && !noInit.isEmpty()) data = stripNoInit(data, noInit);
                    String base = name.substring(0, name.length() - 6);
                    name = rm.map(base) + ".class";
                    n++;
                }
                out.putNextEntry(new ZipEntry(name));
                out.write(data);
                out.closeEntry();
            }
            System.err.println(a[0] + ": " + n + " classes");
            if (fwd && a.length > 3) { java.nio.file.Files.write(java.nio.file.Paths.get(a[3]), noInitOut); System.err.println("classes without <init>: " + noInitOut.size()); }
        }
    }
}
