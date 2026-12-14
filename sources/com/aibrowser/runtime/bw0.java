package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bw0 implements p82 {
    public static final bw0 l = new bw0();
    public final /* synthetic */ byte k;

    public /* synthetic */ bw0() {
        this.k = (byte) 0;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        xx0 xx0Var = i63.c0;
        iq3 iq3Var = iq3.k;
        wz7 wz7Var = dx0.a;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                xu5 xu5Var = (xu5) obj;
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= z92Var.f(xu5Var) ? 4 : 2;
                }
                if (!z92Var.N(iIntValue & 1, (iIntValue & 19) != 18)) {
                    z92Var.Q();
                } else {
                    hv7.c(xu5Var, null, null, 0L, 0L, 0L, 0L, 0L, z92Var, iIntValue & 14);
                }
                break;
            case 1:
                z92 z92Var2 = (z92) obj2;
                ((Number) obj3).intValue();
                lp0.g(z92Var2);
                Object objK = z92Var2.K();
                if (objK == wz7Var) {
                    objK = ip2.A(null);
                    z92Var2.g0(objK);
                }
                ku3 ku3Var = (ku3) objK;
                am3 am3VarC = g70.c(lr0.p, false);
                int iB = y75.B(z92Var2);
                zl4 zl4VarL = z92Var2.l();
                lq3 lq3VarD0 = he.d0(z92Var2, iq3Var);
                xw0.c.getClass();
                z92Var2.Z();
                if (z92Var2.S) {
                    z92Var2.k(xx0Var);
                } else {
                    z92Var2.j0();
                }
                qu2.M(wz7.p, z92Var2, am3VarC);
                qu2.M(wz7.o, z92Var2, zl4VarL);
                tv0 tv0Var = wz7.q;
                if (z92Var2.S || !qp2.o(z92Var2.K(), Integer.valueOf(iB))) {
                    ps4.s(iB, z92Var2, iB, tv0Var);
                }
                qu2.M(wz7.n, z92Var2, lq3VarD0);
                o82 o82Var = (o82) ku3Var.getValue();
                if (o82Var == null) {
                    z92Var2.W(-1538103400);
                } else {
                    z92Var2.W(-326710903);
                    o82Var.invoke(z92Var2, 0);
                }
                z92Var2.p(false);
                z92Var2.p(true);
                break;
            default:
                z92 z92Var3 = (z92) obj2;
                ((Number) obj3).intValue();
                lp0.h(z92Var3);
                Object objK2 = z92Var3.K();
                if (objK2 == wz7Var) {
                    objK2 = ip2.A(null);
                    z92Var3.g0(objK2);
                }
                ku3 ku3Var2 = (ku3) objK2;
                am3 am3VarC2 = g70.c(lr0.p, false);
                int iB2 = y75.B(z92Var3);
                zl4 zl4VarL2 = z92Var3.l();
                lq3 lq3VarD1 = he.d0(z92Var3, iq3Var);
                xw0.c.getClass();
                z92Var3.Z();
                if (z92Var3.S) {
                    z92Var3.k(xx0Var);
                } else {
                    z92Var3.j0();
                }
                qu2.M(wz7.p, z92Var3, am3VarC2);
                qu2.M(wz7.o, z92Var3, zl4VarL2);
                tv0 tv0Var2 = wz7.q;
                if (z92Var3.S || !qp2.o(z92Var3.K(), Integer.valueOf(iB2))) {
                    ps4.s(iB2, z92Var3, iB2, tv0Var2);
                }
                qu2.M(wz7.n, z92Var3, lq3VarD1);
                o82 o82Var2 = (o82) ku3Var2.getValue();
                if (o82Var2 == null) {
                    z92Var3.W(-2101783313);
                } else {
                    z92Var3.W(-344894126);
                    o82Var2.invoke(z92Var3, 0);
                }
                z92Var3.p(false);
                z92Var3.p(true);
                break;
        }
        return nm6Var;
    }
}
