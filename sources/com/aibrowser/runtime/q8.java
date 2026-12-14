package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q8 implements q82 {
    public final /* synthetic */ List k;

    public q8(List list) {
        this.k = list;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        long j;
        h83 h83Var = (h83) obj;
        int iIntValue = ((Number) obj2).intValue();
        z92 z92Var = (z92) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (z92Var.f(h83Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= z92Var.d(iIntValue) ? 32 : 16;
        }
        if (z92Var.N(i & 1, (i & 147) != 146)) {
            x7 x7Var = (x7) this.k.get(iIntValue);
            z92Var.W(83723975);
            zy1 zy1Var = qt5.a;
            la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var, 0);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, zy1Var);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, la5VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            t9 t9Var = x7Var.a;
            t9 t9Var2 = t9.l;
            if (t9Var == t9Var2) {
                z92Var.W(1422320010);
                vp2.a(z92Var, ma5.a(0.18f));
            } else {
                z92Var.W(1142286753);
            }
            z92Var.p(false);
            lq3 lq3VarM = qt5.m(ma5.a(0.82f), 640.0f, 1);
            if (t9Var == t9Var2) {
                z92Var.W(1142515967);
                j = ((us0) z92Var.j(ws0.a)).c;
                z92Var.p(false);
            } else {
                z92Var.W(1142619259);
                j = ((us0) z92Var.j(ws0.a)).G;
                z92Var.p(false);
            }
            b91.e(lq3VarM, null, t60.o(j, z92Var), null, ds3.e0(-1483350861, new o8(x7Var, (byte) 0), z92Var), z92Var, 196608, 26);
            if (t9Var == t9.m) {
                z92Var.W(1422356266);
                vp2.a(z92Var, ma5.a(0.18f));
            } else {
                z92Var.W(1143410689);
            }
            z92Var.p(false);
            z92Var.p(true);
            z92Var.p(false);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
