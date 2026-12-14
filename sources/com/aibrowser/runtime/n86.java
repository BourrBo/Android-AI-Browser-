package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class n86 implements o82 {
    public final /* synthetic */ ku3 k;
    public final /* synthetic */ x86 l;
    public final /* synthetic */ se4 m;
    public final /* synthetic */ mv0 n;

    public n86(ku3 ku3Var, x86 x86Var, se4 se4Var, mv0 mv0Var) {
        this.k = ku3Var;
        this.l = x86Var;
        this.m = se4Var;
        this.n = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            lq3 lq3VarT = ds3.T(iq3.k, "Container");
            m86 m86Var = new m86(this.k, ku3.class, "value", "getValue()Ljava/lang/Object;", 0);
            et2.w(this.l);
            lq3 lq3VarJ = qp2.J(lq3VarT, new q20(m86Var, this.m, lr0.x, (byte) 4));
            am3 am3VarC = g70.c(lr0.l, true);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarJ);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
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
            this.n.invoke(z92Var, 0);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
