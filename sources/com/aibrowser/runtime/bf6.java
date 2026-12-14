package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bf6 implements o82 {
    public final /* synthetic */ float k;
    public final /* synthetic */ long l;
    public final /* synthetic */ mv0 m;

    public bf6(float f, long j, mv0 mv0Var) {
        this.k = f;
        this.l = j;
        this.m = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            ue4 ue4Var = cf6.a;
            lq3 lq3VarV = ds3.V(qt5.k(iq3.k, 40.0f, 24.0f, this.k, 8), cf6.a);
            am3 am3VarC = g70.c(lr0.l, false);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarV);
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
            b91.g(new rx4[]{e01.a.a(new ps0(this.l)), mb6.a.a(bl6.a(or7.d, z92Var))}, this.m, z92Var, 8);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
