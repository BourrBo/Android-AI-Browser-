package com.aibrowser.runtime;

import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h78 {
    public static final long a(long j, c15 c15Var) {
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float fIntBitsToFloat2 = c15Var.a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i);
            fIntBitsToFloat2 = c15Var.c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
        float fIntBitsToFloat5 = c15Var.b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
            fIntBitsToFloat5 = c15Var.d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i2);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    public static final long b(rb6 rb6Var, long j) {
        c34 c34Var;
        o53 o53VarE = rb6Var.e();
        if (o53VarE != null) {
            o53 o53VarB = rb6Var.b();
            if (o53VarB != null) {
                c34Var = new c34((o53VarE.s() && o53VarB.s()) ? o53VarE.T(o53VarB, j) : j);
            } else {
                c34Var = null;
            }
            if (c34Var != null) {
                return c34Var.a;
            }
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final void c(lh lhVar, bg6 bg6Var, rb6 rb6Var, rj2 rj2Var, k82 k82Var, z72 z72Var, eh0 eh0Var, hu3 hu3Var, as6 as6Var, k82 k82Var2, h11 h11Var) {
        fj fjVar;
        if (h11Var instanceof fj) {
            fjVar = (fj) h11Var;
            int i = fjVar.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                fjVar.l = i - Integer.MIN_VALUE;
            } else {
                fjVar = new fj(h11Var);
            }
        } else {
            fjVar = new fj(h11Var);
        }
        Object obj = fjVar.k;
        int i2 = fjVar.l;
        if (i2 == 0) {
            et2.M(obj);
            jj jjVar = new jj(hu3Var, bg6Var, rb6Var, eh0Var, lhVar, rj2Var, k82Var, z72Var, as6Var, k82Var2, null);
            fjVar.l = 1;
            if (qp2.E(jjVar, fjVar) == e31.k) {
                return;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            et2.M(obj);
        }
        bv1.t();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final void d(lh lhVar, bg6 bg6Var, rb6 rb6Var, rj2 rj2Var, xd5 xd5Var, w76 w76Var, hu3 hu3Var, as6 as6Var, x76 x76Var, h11 h11Var) {
        ej ejVar;
        if (h11Var instanceof ej) {
            ejVar = (ej) h11Var;
            int i = ejVar.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                ejVar.l = i - Integer.MIN_VALUE;
            } else {
                ejVar = new ej(h11Var);
            }
        } else {
            ejVar = new ej(h11Var);
        }
        ej ejVar2 = ejVar;
        Object obj = ejVar2.k;
        int i2 = ejVar2.l;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return;
            } else {
                et2.M(obj);
                bv1.t();
                return;
            }
        }
        et2.M(obj);
        View view = lhVar.k;
        eh0 gw0Var = Build.VERSION.SDK_INT >= 34 ? new gw0(view, (byte) 24) : new eh0(view, (byte) 24);
        ejVar2.l = 1;
        c(lhVar, bg6Var, rb6Var, rj2Var, xd5Var, w76Var, gw0Var, hu3Var, as6Var, x76Var, ejVar2);
    }
}
