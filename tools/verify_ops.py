#!/usr/bin/env python3
"""Compare, per method, the multiset of bytecode operations (calls, field access, new/checkcast/instanceof,
arithmetic, numeric constants) of the ORIGINAL classes vs. the classes compiled from java/.
Methods that differ are either intended edits or decompiler/compiler noise (see README).
usage: verify_ops.py ORIG_CLASSPATH NEW_CLASSPATH report.txt CLASS [CLASS...]"""
import subprocess, re, collections, sys

ARITH = set('iadd isub imul idiv irem ineg ishl ishr iushr iand ior ixor ladd lsub lmul ldiv lrem lneg lshl lshr lushr land lor lxor fadd fsub fmul fdiv frem fneg dadd dsub dmul ddiv drem dneg i2l i2f i2d l2i l2f l2d f2i f2l f2d d2i d2l d2f i2b i2c i2s lcmp arraylength baload bastore iaload iastore aaload aastore caload castore saload sastore laload lastore faload fastore daload dastore'.split())
NAN_VARIANTS = {'fcmpl': 'fcmp', 'fcmpg': 'fcmp', 'dcmpl': 'dcmp', 'dcmpg': 'dcmp'}   # differ only for NaN

def parse(cp, cls):
    out = subprocess.run(['javap', '-c', '-p', '-cp', cp, cls], capture_output=True, text=True).stdout
    methods, cur = {}, None
    for l in out.split('\n'):
        m = re.match(r'^  (?:[\w$.<>\[\],? ]+ )?([\w$<>.]+)\(([^)]*)\)', l)
        if m and not l.startswith('   '):
            cur = m.group(1).split('.')[-1] + '(' + m.group(2).replace(' ', '') + ')'
            methods.setdefault(cur, collections.Counter()); continue
        if cur is None: continue
        m = re.match(r'\s*\d+:\s+(\w+)\s*(.*)', l)
        if not m: continue
        op, rest = m.group(1), m.group(2)
        key = None
        mm = re.search(r'//\s*(?:Method|Field|InterfaceMethod|class|String|float|int|long|double)\s+(.*)', rest)
        tg = mm.group(1).strip() if mm else ''
        if op in ('invokevirtual', 'invokeinterface'): key = 'call ' + re.sub(r'^[\w$/.]+\.(?=[\w$<"]+:)', '', tg)
        elif op in ('invokestatic', 'invokespecial'): key = op + ' ' + re.sub(r'^[\w$/.]+\.(?=[\w$<"]+:)', '', tg)
        elif op in ('getfield', 'putfield', 'getstatic', 'putstatic'): key = op + ' ' + re.sub(r'^[\w$/.]+\.', '', tg)
        elif op in ('new', 'instanceof', 'athrow', 'monitorenter'): key = op + ' ' + tg
        elif op in ARITH: key = op
        elif op in NAN_VARIANTS: key = NAN_VARIANTS[op]
        elif op.startswith('iconst_'): key = 'const ' + op[7:].replace('m1', '-1')
        elif op in ('bipush', 'sipush'): key = 'const ' + rest.strip().split()[0]
        elif op.startswith(('lconst', 'fconst', 'dconst')): key = None   # javac materialises some defaults differently
        elif op.startswith('ldc'): key = 'ldc ' + tg if tg else None
        if key and 'StringBuilder' not in key and 'valueOf:(Ljava/lang/Object' not in key:
            methods[cur][key] += 1
    return methods

def main():
    orig_cp, new_cp, report = sys.argv[1:4]; classes = sys.argv[4:]
    total = same = 0; rows = []
    for c in classes:
        a, b = parse(orig_cp, c), parse(new_cp, c)
        for k in sorted(set(a) | set(b)):
            ca, cb = a.get(k, collections.Counter()), b.get(k, collections.Counter())
            # javac materialises boolean/int constants more often than R8; compare small-int constants by presence only
            ca = collections.Counter({x: (1 if x.startswith('const ') else v) for x, v in ca.items()})
            cb = collections.Counter({x: (1 if x.startswith('const ') else v) for x, v in cb.items()})
            total += 1
            if ca == cb: same += 1; continue
            lost, gained = ca - cb, cb - ca
            rows.append((sum(lost.values()) + sum(gained.values()), c, k, dict(lost), dict(gained)))
    lines = ['methods compared: %d   identical: %d   different: %d' % (total, same, len(rows)), '']
    for d, c, k, lost, gained in sorted(rows, reverse=True):
        lines.append('%s.%s   (delta %d)' % (c, k, d))
        if lost: lines.append('    only in original: %s' % lost)
        if gained: lines.append('    only in new     : %s' % gained)
    open(report, 'w').write('\n'.join(lines) + '\n')
    print('\n'.join(lines[:1]) + '  -> see ' + report)

main()
