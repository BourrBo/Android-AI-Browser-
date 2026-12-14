package com.aibrowser.runtime;

import android.view.View;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cr8 {
    public static final void a(final z72 z72Var, final long j, final bq3 bq3Var, final al alVar, final mv0 mv0Var, z92 z92Var, final int i) {
        int i2;
        long j2;
        bq3 bq3Var2;
        p53 p53Var;
        boolean z;
        boolean z2;
        Object obj;
        z92Var.X(766784632);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(z72Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            j2 = j;
            i2 |= z92Var.e(j2) ? 32 : 16;
        } else {
            j2 = j;
        }
        if ((i & 384) == 0) {
            bq3Var2 = bq3Var;
            i2 |= z92Var.f(bq3Var2) ? 256 : 128;
        } else {
            bq3Var2 = bq3Var;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? z92Var.f(alVar) : z92Var.h(alVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.h(mv0Var) ? 16384 : 8192;
        }
        if (z92Var.N(i2 & 1, (i2 & 9363) != 9362)) {
            View view = (View) z92Var.j(ie.f);
            wc1 wc1Var = (wc1) z92Var.j(ay0.h);
            p53 p53Var2 = (p53) z92Var.j(ay0.n);
            x92 x92VarJ = y75.J(z92Var);
            ku3 ku3VarE = ip2.E(mv0Var, z92Var);
            Object[] objArr = new Object[0];
            Object objK = z92Var.K();
            Object obj2 = dx0.a;
            if (objK == obj2) {
                objK = new si2((byte) 15);
                z92Var.g0(objK);
            }
            UUID uuid = (UUID) ip2.B(objArr, (z72) objK, z92Var);
            Object objK2 = z92Var.K();
            if (objK2 == obj2) {
                objK2 = rl3.A(z92Var);
                z92Var.g0(objK2);
            }
            d31 d31Var = (d31) objK2;
            boolean zF = z92Var.f(view) | z92Var.f(wc1Var);
            Object objK3 = z92Var.K();
            if (zF || objK3 == obj2) {
                p53Var = p53Var2;
                z = true;
                z2 = false;
                qp3 qp3Var = new qp3(z72Var, bq3Var2, j2, view, p53Var, wc1Var, uuid, alVar, d31Var);
                mv0 mv0Var2 = new mv0(-1051373467, true, new v8(ku3VarE, (byte) 5));
                np3 np3Var = qp3Var.s;
                np3Var.setParentCompositionContext(x92VarJ);
                np3Var.u.setValue(mv0Var2);
                np3Var.v = true;
                np3Var.e();
                z92Var.g0(qp3Var);
                obj = qp3Var;
            } else {
                p53Var = p53Var2;
                z = true;
                z2 = false;
                obj = objK3;
            }
            final qp3 qp3Var2 = (qp3) obj;
            boolean zH = z92Var.h(qp3Var2);
            Object objK4 = z92Var.K();
            if (zH || objK4 == obj2) {
                objK4 = new rm1(qp3Var2, (byte) 12);
                z92Var.g0(objK4);
            }
            rl3.f(qp3Var2, (k82) objK4, z92Var);
            int i3 = i2;
            boolean zH2 = z92Var.h(qp3Var2) | ((i3 & 14) == 4 ? z : z2) | ((i3 & 896) == 256 ? z : z2) | ((i3 & 112) == 32 ? z : z2) | z92Var.d(p53Var.ordinal());
            Object objK5 = z92Var.K();
            if (zH2 || objK5 == obj2) {
                final p53 p53Var3 = p53Var;
                objK5 = new z72() { // from class: com.aibrowser.runtime.cq3
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        qp3Var2.f(z72Var, bq3Var, j, p53Var3);
                        return nm6.a;
                    }
                };
                z92Var.g0(objK5);
            }
            rl3.n((z72) objK5, z92Var);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.dq3
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    cr8.a(z72Var, j, bq3Var, alVar, mv0Var, (z92) obj3, hw2.z(i | 1));
                    return nm6.a;
                }
            };
        }
    }

    public static final boolean b(long j) {
        if (pl6.a(j, ps0.f)) {
            return false;
        }
        xs0 xs0VarE = ps0.e(j);
        if (!ds3.L(xs0VarE.b, 12884901888L)) {
            ql2.a("The specified color must be encoded in an RGB color space. The supplied color space is ".concat(ds3.l0(xs0VarE.b)));
        }
        w65 w65Var = ((a75) xs0VarE).p;
        float fB = (float) ((w65Var.b(ps0.d(j)) * 0.0722d) + (w65Var.b(ps0.f(j)) * 0.7152d) + (w65Var.b(ps0.g(j)) * 0.2126d));
        if (fB < 0.0f) {
            fB = 0.0f;
        }
        if (fB > 1.0f) {
            fB = 1.0f;
        }
        return ((double) fB) <= 0.5d;
    }
}
