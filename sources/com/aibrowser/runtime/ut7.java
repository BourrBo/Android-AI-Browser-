package com.aibrowser.runtime;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ut7 implements v64 {
    public static final AtomicReference o = new AtomicReference();
    public static final Object p = new Object();
    public static boolean q;
    public final Context k;
    public final gc2 l;
    public final yl8 m;
    public final fm8 n;

    public ut7(Context context, gc2 gc2Var) {
        yl8 yl8Var;
        fm8 fm8Var = new fm8(context, (byte) 0);
        synchronized (nm8.class) {
            ol8 ol8Var = new ol8();
            synchronized (nm8.class) {
                try {
                    kj8 kj8Var = nm8.a;
                    if (kj8Var == null) {
                        kj8Var = new kj8((byte) 1);
                        nm8.a = kj8Var;
                    }
                    yl8Var = (yl8) kj8Var.e(ol8Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.m = yl8Var;
            this.k = context;
            this.l = gc2Var;
            this.n = fm8Var;
        }
        this.m = yl8Var;
        this.k = context;
        this.l = gc2Var;
        this.n = fm8Var;
    }

    public static void c(n10 n10Var, int i) {
        Pair pair = (Pair) o.getAndSet(null);
        if (pair == null) {
            Log.e("GmsBarcodeScannerImpl", "Scanning task source doesn't exist when setting back result.");
            return;
        }
        if (n10Var != null) {
            ((l56) pair.first).a.g(n10Var);
        } else {
            if (i == 201) {
                ((ml0) pair.second).a();
                return;
            }
            l56 l56Var = (l56) pair.first;
            l56Var.a.f(new jp3(i, "Failed to scan code."));
        }
    }

    @Override // com.aibrowser.runtime.v64
    public final tx1[] a() {
        return new tx1[]{w64.d};
    }

    public final void b(int i, long j, long j2) {
        zb8 zb8Var;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        yl8 yl8Var = this.m;
        os5 os5Var = new os5();
        o oVar = new o((byte) 26);
        oVar.l = Integer.valueOf(this.l.a & Integer.MAX_VALUE);
        this.l.getClass();
        oVar.o = Boolean.FALSE;
        oVar.m = Long.valueOf((jElapsedRealtime - j) & Long.MAX_VALUE);
        if (i == 0) {
            zb8Var = zb8.NO_ERROR;
        } else if (i != 207) {
            switch (i) {
                case 200:
                    zb8Var = zb8.CODE_SCANNER_UNAVAILABLE;
                    break;
                case 201:
                    zb8Var = zb8.CODE_SCANNER_CANCELLED;
                    break;
                case 202:
                    zb8Var = zb8.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED;
                    break;
                case 203:
                    zb8Var = zb8.CODE_SCANNER_APP_NAME_UNAVAILABLE;
                    break;
                case 204:
                    zb8Var = zb8.CODE_SCANNER_TASK_IN_PROGRESS;
                    break;
                case 205:
                    zb8Var = zb8.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR;
                    break;
                default:
                    zb8Var = zb8.UNKNOWN_ERROR;
                    break;
            }
        } else {
            zb8Var = zb8.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD;
        }
        oVar.n = zb8Var;
        os5Var.c = new k88(oVar);
        wx6 wx6Var = new wx6();
        wx6Var.l = new oe8();
        wx6Var.k = os5Var;
        pm8.L0();
        cc8 cc8Var = cc8.UNKNOWN_EVENT;
        pt8 pt8Var = yl8Var.e;
        ak7.a(1, new ya1(yl8Var, wx6Var, pt8Var.e() ? (String) pt8Var.c() : yc3.c.a(yl8Var.g)));
        fm8 fm8Var = this.n;
        synchronized (fm8Var) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (fm8Var.b.get() != -1 && jElapsedRealtime2 - fm8Var.b.get() <= 1800000) {
                return;
            }
            pt8 pt8VarB = fm8Var.a.b(new t56(0, Arrays.asList(new vo3(24323, i, 0, j2, jCurrentTimeMillis, null, null, 0, -1))));
            ie2 ie2Var = new ie2((byte) 2, jElapsedRealtime2, fm8Var);
            pt8VarB.getClass();
            pt8VarB.b.a(new y28(m56.a, ie2Var));
            pt8VarB.k();
        }
    }
}
