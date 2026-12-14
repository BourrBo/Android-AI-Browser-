package com.aibrowser.runtime;

import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t68 {
    public static final void a(z72 z72Var, nh1 nh1Var, mv0 mv0Var, z92 z92Var, int i) {
        z92Var.X(826668973);
        int i2 = i | (z92Var.h(z72Var) ? 4 : 2) | (z92Var.f(nh1Var) ? 32 : 16);
        byte b = 0;
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            View view = (View) z92Var.j(ie.f);
            wc1 wc1Var = (wc1) z92Var.j(ay0.h);
            p53 p53Var = (p53) z92Var.j(ay0.n);
            x92 x92VarJ = y75.J(z92Var);
            ku3 ku3VarE = ip2.E(mv0Var, z92Var);
            Object[] objArr = new Object[0];
            Object objK = z92Var.K();
            Object obj = dx0.a;
            if (objK == obj) {
                objK = new t6((byte) 2);
                z92Var.g0(objK);
            }
            UUID uuid = (UUID) ip2.B(objArr, (z72) objK, z92Var);
            boolean zD = z92Var.d(nh1Var.g) | z92Var.f(view) | z92Var.f(wc1Var) | z92Var.f(null);
            Object objK2 = z92Var.K();
            if (zD || objK2 == obj) {
                qh1 qh1Var = new qh1(z72Var, nh1Var, view, p53Var, wc1Var, uuid);
                mv0 mv0Var2 = new mv0(-1338939603, true, new we(ku3VarE, b));
                kh1 kh1Var = qh1Var.r;
                kh1Var.setParentCompositionContext(x92VarJ);
                kh1Var.u.setValue(mv0Var2);
                kh1Var.y = true;
                kh1Var.e();
                z92Var.g0(qh1Var);
                objK2 = qh1Var;
            }
            qh1 qh1Var2 = (qh1) objK2;
            boolean zH = z92Var.h(qh1Var2);
            Object objK3 = z92Var.K();
            if (zH || objK3 == obj) {
                objK3 = new xe(qh1Var2, (byte) 0);
                z92Var.g0(objK3);
            }
            rl3.f(qh1Var2, (k82) objK3, z92Var);
            boolean zH2 = z92Var.h(qh1Var2) | ((i2 & 14) == 4) | ((i2 & 112) == 32) | z92Var.d(p53Var.ordinal());
            Object objK4 = z92Var.K();
            if (zH2 || objK4 == obj) {
                Object yeVar = new ye(qh1Var2, z72Var, nh1Var, p53Var, (byte) 0);
                z92Var.g0(yeVar);
                objK4 = yeVar;
            }
            rl3.n((z72) objK4, z92Var);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 1, i, z72Var, nh1Var, mv0Var);
        }
    }

    public static final void b(lq3 lq3Var, o82 o82Var, z92 z92Var, int i) {
        z92Var.X(1090521195);
        int i2 = (z92Var.f(lq3Var) ? 4 : 2) | i | (z92Var.h(o82Var) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = af.b;
                z92Var.g0(objK);
            }
            am3 am3Var = (am3) objK;
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3Var);
            xw0.c.getClass();
            int i3 = (((((i2 << 3) & 112) | (((i2 >> 3) & 14) | 384)) << 6) & 896) | 6;
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, am3Var);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            o82Var.invoke(z92Var, Integer.valueOf((i3 >> 6) & 14));
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new wa0((byte) 8, i, lq3Var, o82Var);
        }
    }

    public static final void c(boolean z, i55 i55Var, y96 y96Var, z92 z92Var, int i) {
        int i2;
        qb6 qb6VarD;
        z92Var.X(-1344558920);
        if ((i & 6) == 0) {
            i2 = (z92Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.d(i55Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(y96Var) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2 & 14;
            boolean zF = (i3 == 4) | z92Var.f(y96Var);
            Object objK = z92Var.K();
            Object obj = dx0.a;
            if (zF || objK == obj) {
                objK = new u96(y96Var, z);
                z92Var.g0(objK);
            }
            i76 i76Var = (i76) objK;
            boolean zH = z92Var.h(y96Var) | (i3 == 4);
            Object objK2 = z92Var.K();
            if (zH || objK2 == obj) {
                objK2 = new z96(y96Var, z);
                z92Var.g0(objK2);
            }
            l34 l34Var = (l34) objK2;
            boolean zH2 = zb6.h(y96Var.l().b);
            int i4 = (int) (z ? y96Var.l().b >> 32 : y96Var.l().b & 4294967295L);
            uc3 uc3Var = y96Var.d;
            float fP = (uc3Var == null || (qb6VarD = uc3Var.d()) == null) ? 0.0f : hw2.p(qb6VarD.a, i4);
            boolean zH3 = z92Var.h(i76Var);
            Object objK3 = z92Var.K();
            if (zH3 || objK3 == obj) {
                objK3 = new yk5(i76Var, (byte) 1);
                z92Var.g0(objK3);
            }
            f78.b(l34Var, z, i55Var, zH2, 0L, fP, z26.a(iq3.k, i76Var, (PointerInputEventHandler) objK3), z92Var, (i2 << 3) & 1008, 16);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new kt(z, i55Var, y96Var, i);
        }
    }

    public static final boolean d(y96 y96Var, boolean z) {
        o53 o53VarC;
        uc3 uc3Var = y96Var.d;
        if (uc3Var == null || (o53VarC = uc3Var.c()) == null) {
            return false;
        }
        return ht7.a(y96Var.j(z), ht7.d(o53VarC));
    }
}
