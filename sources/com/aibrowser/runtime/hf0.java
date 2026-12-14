package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hf0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public hf0(p82 p82Var, s86 s86Var) {
        this.k = (byte) 3;
        this.m = p82Var;
        this.l = s86Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        xx0 xx0Var = i63.c0;
        iq3 iq3Var = iq3.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.l;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    lq3 lq3VarV = ds3.V(qt5.a(iq3Var, ze0.c, ze0.d), (se4) obj3);
                    p82 p82Var = (p82) obj4;
                    la5 la5VarA = ka5.a(ds3.d, lr0.v, z92Var, 54);
                    int iB = y75.B(z92Var);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarV);
                    xw0.c.getClass();
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(wz7.p, z92Var, la5VarA);
                    qu2.M(wz7.o, z92Var, zl4VarL);
                    tv0 tv0Var = wz7.q;
                    if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                        ps4.s(iB, z92Var, iB, tv0Var);
                    }
                    qu2.M(wz7.n, z92Var, lq3VarD0);
                    p82Var.f(ma5.a, z92Var, 6);
                    z92Var.p(true);
                }
                break;
            case 1:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    mb6.a(((zk6) obj3).j, (mv0) obj4, z92Var2, 0);
                }
                break;
            case 2:
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    z92Var3.Q();
                } else {
                    mv0 mv0Var = (mv0) obj3;
                    bd5 bd5Var = (bd5) obj4;
                    am3 am3VarC = g70.c(lr0.l, false);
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
                    qu2.M(wz7.p, z92Var3, am3VarC);
                    qu2.M(wz7.o, z92Var3, zl4VarL2);
                    tv0 tv0Var2 = wz7.q;
                    if (z92Var3.S || !qp2.o(z92Var3.K(), Integer.valueOf(iB2))) {
                        ps4.s(iB2, z92Var3, iB2, tv0Var2);
                    }
                    qu2.M(wz7.n, z92Var3, lq3VarD1);
                    mv0Var.f(bd5Var, z92Var3, 6);
                    z92Var3.p(true);
                }
                break;
            default:
                z92 z92Var4 = (z92) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                if (!z92Var4.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    z92Var4.Q();
                } else {
                    ((p82) obj4).f((s86) obj3, z92Var4, 6);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ hf0(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }
}
