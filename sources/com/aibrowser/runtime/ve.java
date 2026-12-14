package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ve {
    public static final float a = (25.0f * 2.0f) / 2.4142137f;

    public static final void a(final l34 l34Var, final lq3 lq3Var, long j, z92 z92Var, final int i, final int i2) {
        z92Var.X(1776202187);
        int i3 = (z92Var.f(l34Var) ? 4 : 2) | i | (z92Var.f(lq3Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && z92Var.e(j)) ? 256 : 128;
        }
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            z92Var.S();
            if ((i & 1) != 0 && !z92Var.x()) {
                z92Var.Q();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                i3 &= -897;
                j = 9205357640488583168L;
            }
            z92Var.q();
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objK = z92Var.K();
            if (z || objK == dx0.a) {
                objK = new f0(l34Var, (byte) 9);
                z92Var.g0(objK);
            }
            f78.a(l34Var, lr0.m, ds3.e0(-1653527038, new qe(j, jm5.a(lq3Var, false, (k82) objK)), z92Var), z92Var, i4 | 432);
        } else {
            z92Var.Q();
        }
        final long j2 = j;
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.re
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ve.a(l34Var, lq3Var, j2, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(lq3 lq3Var, z92 z92Var, int i, int i2) {
        int i3;
        z92Var.X(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        }
        if (z92Var.N(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                lq3Var = iq3.k;
            }
            vp2.a(z92Var, qp2.I(qt5.i(lq3Var, a, 25.0f), new te(((dc6) z92Var.j(ec6.a)).a, (byte) 0)));
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new se(lq3Var, i, i2);
        }
    }
}
