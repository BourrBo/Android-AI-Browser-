package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tn3 implements o82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ mv0 l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public tn3(lq3 lq3Var, le5 le5Var, mv0 mv0Var) {
        this.m = lq3Var;
        this.n = le5Var;
        this.l = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        xx0 xx0Var = i63.c0;
        Object obj3 = this.n;
        mv0 mv0Var = this.l;
        Object obj4 = this.m;
        byte b2 = 6;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    lq3 lq3VarB = ys7.b(en7.b(ds3.Y((lq3) obj4, 0.0f, 8.0f, 1)), (le5) obj3, true);
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var, 0);
                    int iB = y75.B(z92Var);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarB);
                    xw0.c.getClass();
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(wz7.p, z92Var, gt0VarA);
                    qu2.M(wz7.o, z92Var, zl4VarL);
                    tv0 tv0Var = wz7.q;
                    if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                        ps4.s(iB, z92Var, iB, tv0Var);
                    }
                    qu2.M(wz7.n, z92Var, lq3VarD0);
                    mv0Var.f(ht0.a, z92Var, 6);
                    z92Var.p(true);
                }
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    cx0 cx0Var = new cx0(new o8((pg6) obj4, b2));
                    ef6 ef6Var = (ef6) obj3;
                    am3 am3VarC = g70.c(lr0.l, false);
                    int iB2 = y75.B(z92Var2);
                    zl4 zl4VarL2 = z92Var2.l();
                    lq3 lq3VarD1 = he.d0(z92Var2, cx0Var);
                    xw0.c.getClass();
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(xx0Var);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(wz7.p, z92Var2, am3VarC);
                    qu2.M(wz7.o, z92Var2, zl4VarL2);
                    tv0 tv0Var2 = wz7.q;
                    if (z92Var2.S || !qp2.o(z92Var2.K(), Integer.valueOf(iB2))) {
                        ps4.s(iB2, z92Var2, iB2, tv0Var2);
                    }
                    qu2.M(wz7.n, z92Var2, lq3VarD1);
                    mv0Var.f(ef6Var, z92Var2, 6);
                    z92Var2.p(true);
                }
                break;
        }
        return nm6Var;
    }

    public tn3(pg6 pg6Var, mv0 mv0Var, ef6 ef6Var) {
        this.m = pg6Var;
        this.l = mv0Var;
        this.n = ef6Var;
    }
}
