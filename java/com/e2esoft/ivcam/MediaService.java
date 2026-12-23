package com.e2esoft.ivcam;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import p000.c2;
import p000.ew1;
import p000.iw1;
import p000.lh1;
import p000.lw1;
import p000.mw1;
import p000.rm1;
import p000.s11;
import p000.tm1;
import p000.we3;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class MediaService extends Service {
    public static final /* synthetic */ int B = 0;
    public String A;
    public ew1 v;
    public final tm1 w = new tm1(this);
    public final lh1 x = new lh1(this, (byte) 1);
    public long y = 0;
    public int z = 0;

    public static void b(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                s11.n();
                NotificationChannel notificationChannel = new NotificationChannel("iVCam.notification.channel", context.getString(2131886371), 3);
                notificationChannel.enableVibration(false);
                notificationChannel.setLockscreenVisibility(1);
                ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(notificationChannel);
            } catch (Exception unused) {
            }
        }
    }

    public final ew1 a(String str, boolean z) {
        Context applicationContext = getApplicationContext();
        ew1 ew1Var = new ew1(applicationContext, "iVCam.notification.channel");
        ew1Var.t.icon = 2131230901;
        ew1Var.j = 0;
        CharSequence[] charSequenceArrL = we3.U.l();
        int length = charSequenceArrL.length;
        if (!TextUtils.isEmpty(str)) {
            ew1Var.d(str);
        } else if (charSequenceArrL.length > 1) {
            ew1Var.d(getString(2131886433, Integer.valueOf(charSequenceArrL.length)));
            int length2 = this.z % charSequenceArrL.length;
            this.A = charSequenceArrL[length2].toString();
            ew1Var.f = ew1.c(charSequenceArrL[length2]);
        } else if (charSequenceArrL.length > 0) {
            ew1Var.d(charSequenceArrL[0]);
        } else {
            ew1Var.d(getString(2131886431));
        }
        if (z) {
            ew1Var.a(2131230904, PendingIntent.getService(this, 0, new Intent(applicationContext, (Class<?>) MediaService.class).setAction("stop"), 201326592), getString(2131886374));
        } else {
            if (length > 1) {
                ew1Var.a(2131230905, PendingIntent.getService(this, 0, new Intent(applicationContext, (Class<?>) MediaService.class).setAction("next"), 201326592), getString(2131886375));
            }
            if (length > 0) {
                ew1Var.a(2131230902, PendingIntent.getService(this, 0, new Intent(applicationContext, (Class<?>) MediaService.class).setAction("play"), 201326592), getString(2131886372));
            }
        }
        ew1Var.a(2131230903, PendingIntent.getService(this, 0, new Intent(applicationContext, (Class<?>) MediaService.class).setAction("quit"), 201326592), getString(2131886373));
        ew1Var.e(16, false);
        ew1Var.e(8, true);
        ew1Var.e(2, true);
        ew1Var.u = true;
        ew1Var.n = "service";
        ew1Var.q = 1;
        return ew1Var;
    }

    public final void c() {
        try {
            ew1 ew1VarA = this.v;
            if (ew1VarA == null) {
                ew1VarA = a(getString(2131886431), false);
            }
            if (Build.VERSION.SDK_INT >= 29) {
                c2.l(this, ew1VarA.b());
            } else {
                startForeground(1, ew1VarA.b());
            }
            rm1 rm1Var = rm1.y0;
            rm1Var.f.set(true);
            rm1Var.i.obtainMessage(128, this.x).sendToTarget();
        } catch (Exception unused) {
        }
    }

    public final void d() {
        try {
            we3 we3Var = we3.U;
            we3Var.v(true);
            rm1.y0.F();
            we3Var.C(true);
        } catch (Exception unused) {
        }
        try {
            rm1.y0.f.set(false);
            stopForeground(1);
        } catch (Exception unused2) {
        }
        try {
            stopSelf();
        } catch (Exception unused3) {
        }
    }

    public final void e(String str, boolean z) {
        ew1 ew1VarA = a(str, z);
        mw1 mw1Var = new mw1(this);
        Notification notificationB = ew1VarA.b();
        Bundle bundle = notificationB.extras;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            mw1Var.a.notify(null, 1, notificationB);
            return;
        }
        iw1 iw1Var = new iw1(getPackageName(), notificationB);
        synchronized (mw1.e) {
            lw1 lw1Var = mw1.f;
            if (lw1Var == null) {
                lw1Var = new lw1(getApplicationContext());
                mw1.f = lw1Var;
            }
            lw1Var.w.obtainMessage(0, iw1Var).sendToTarget();
        }
        mw1Var.a.cancel(null, 1);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.w;
    }

    @Override // android.app.Service
    public final void onCreate() {
        ew1 ew1Var;
        if (this.v == null) {
            try {
                Context applicationContext = getApplicationContext();
                ew1Var = new ew1(applicationContext, "iVCam.notification.channel");
                ew1Var.t.icon = 2131230901;
                ew1Var.j = 0;
                ew1Var.e = ew1.c(getString(2131886431));
                ew1Var.a(2131230903, PendingIntent.getService(this, 0, new Intent(applicationContext, (Class<?>) MediaService.class).setAction("quit"), 201326592), getString(2131886373));
                ew1Var.e(16, false);
                ew1Var.e(8, true);
                ew1Var.e(2, true);
                ew1Var.u = true;
                ew1Var.n = "service";
                ew1Var.q = 1;
            } catch (Exception unused) {
                ew1Var = null;
            }
            this.v = ew1Var;
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        rm1.y0.f.set(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return 1;
            }
            try {
                switch (action.hashCode()) {
                    case 3377907:
                        if (!action.equals("next")) {
                            d();
                        } else if (!rm1.y0.e.get()) {
                            int iK = we3.U.k();
                            if (iK > 0) {
                                this.z = (this.z + 1) % iK;
                            } else {
                                this.z = 0;
                            }
                            e(null, false);
                        }
                        break;
                    case 3443508:
                        if (!action.equals("play")) {
                            d();
                        } else {
                            rm1 rm1Var = rm1.y0;
                            Context applicationContext = getApplicationContext();
                            rm1Var.i.obtainMessage(129, this.z, 0, applicationContext).sendToTarget();
                        }
                        break;
                    case 3482191:
                        action.equals("quit");
                        d();
                        break;
                    case 3540994:
                        if (!action.equals("stop")) {
                            d();
                        } else {
                            we3 we3Var = we3.U;
                            we3Var.v(false);
                            rm1 rm1Var2 = rm1.y0;
                            rm1Var2.x();
                            rm1Var2.F();
                            e(null, false);
                            we3Var.A();
                        }
                        break;
                    case 109757538:
                        if (!action.equals("start")) {
                            d();
                        } else {
                            c();
                        }
                        break;
                    default:
                        d();
                        break;
                }
            } catch (Exception unused) {
            }
        }
        return 1;
    }
}
