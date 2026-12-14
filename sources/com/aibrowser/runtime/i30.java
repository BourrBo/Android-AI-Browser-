package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i30 implements o82 {
    public final /* synthetic */ byte k;
    public final Object l;
    public final Object m;

    public /* synthetic */ i30(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        xx0 xx0Var = i63.c0;
        wz7 wz7Var = dx0.a;
        iq3 iq3Var = iq3.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.m;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Number) obj2).intValue();
                String str = (String) obj4;
                if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zF = z92Var.f(str);
                    Object objK = z92Var.K();
                    if (zF || objK == wz7Var) {
                        objK = new h30(str, (byte) 0);
                        z92Var.g0(objK);
                    }
                    lq3 lq3VarA = jm5.a(iq3Var, false, (k82) objK);
                    mv0 mv0Var = (mv0) obj3;
                    am3 am3VarC = g70.c(lr0.l, false);
                    int iB = y75.B(z92Var);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarA);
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
                    mv0Var.invoke(z92Var, 0);
                    z92Var.p(true);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 1:
                return Boolean.valueOf(qp2.o((f91) obj, (ak0) obj4) && qp2.o((f91) obj2, (ak0) obj3));
            case 2:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    vp8.c(((hf3) obj4).b, kn7.j, (mv0) obj3, z92Var2, 48);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            default:
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                if (z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ku3 ku3Var = (ku3) obj4;
                    Object objK2 = z92Var3.K();
                    if (objK2 == wz7Var) {
                        objK2 = new e8(ku3Var, (byte) 25);
                        z92Var3.g0(objK2);
                    }
                    lq3 lq3VarA0 = qp2.a0(iq3Var, (k82) objK2);
                    mv0 mv0Var2 = (mv0) obj3;
                    am3 am3VarC2 = g70.c(lr0.l, false);
                    int iB2 = y75.B(z92Var3);
                    zl4 zl4VarL2 = z92Var3.l();
                    lq3 lq3VarD1 = he.d0(z92Var3, lq3VarA0);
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
                    mv0Var2.invoke(z92Var3, 0);
                    z92Var3.p(true);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
        }
    }
}
