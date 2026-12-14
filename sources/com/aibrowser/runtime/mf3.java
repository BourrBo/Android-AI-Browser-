package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mf3 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ hf3 l;
    public final /* synthetic */ o82 m;

    public /* synthetic */ mf3(hf3 hf3Var, o82 o82Var, byte b) {
        this.k = b;
        this.l = hf3Var;
        this.m = o82Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        xx0 xx0Var = i63.c0;
        nm6 nm6Var = nm6.a;
        hf3 hf3Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    lq3 lq3VarZ = ds3.Z(iq3.k, 0.0f, 0.0f, 16.0f, 0.0f, 11);
                    am3 am3VarC = g70.c(lr0.l, false);
                    int iB = y75.B(z92Var);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarZ);
                    xw0.c.getClass();
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(wz7.p, z92Var, am3VarC);
                    qu2.M(wz7.o, z92Var, zl4VarL);
                    tv0 tv0Var = wz7.q;
                    if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                        ps4.s(iB, z92Var, iB, tv0Var);
                    }
                    qu2.M(wz7.n, z92Var, lq3VarD0);
                    b91.f(e01.a.a(new ps0(hf3Var.c)), this.m, z92Var, 8);
                    z92Var.p(true);
                }
                break;
            case 1:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    vp8.c(hf3Var.d, kn7.p, this.m, z92Var2, 48);
                }
                break;
            default:
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    z92Var3.Q();
                } else {
                    lq3 lq3VarZ2 = ds3.Z(iq3.k, 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    am3 am3VarC2 = g70.c(lr0.l, false);
                    int iB2 = y75.B(z92Var3);
                    zl4 zl4VarL2 = z92Var3.l();
                    lq3 lq3VarD1 = he.d0(z92Var3, lq3VarZ2);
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
                    vp8.c(hf3Var.e, kn7.s, this.m, z92Var3, 48);
                    z92Var3.p(true);
                }
                break;
        }
        return nm6Var;
    }
}
