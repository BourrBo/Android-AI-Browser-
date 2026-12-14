package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q86 implements p82 {
    public final /* synthetic */ uy5 k;
    public final /* synthetic */ long l;
    public final /* synthetic */ jc6 m;
    public final /* synthetic */ o82 n;

    public q86(mg6 mg6Var, long j, jc6 jc6Var, o82 o82Var) {
        this.k = mg6Var;
        this.l = j;
        this.m = jc6Var;
        this.n = o82Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        lq3 lq3Var = (lq3) obj;
        z92 z92Var = (z92) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= z92Var.f(lq3Var) ? 4 : 2;
        }
        if (z92Var.N(iIntValue & 1, (iIntValue & 19) != 18)) {
            uy5 uy5Var = this.k;
            boolean zF = z92Var.f(uy5Var);
            Object objK = z92Var.K();
            if (zF || objK == dx0.a) {
                objK = new fb1(uy5Var, (byte) 1);
                z92Var.g0(objK);
            }
            lq3 lq3VarE = y75.E(lq3Var, (k82) objK);
            am3 am3VarC = g70.c(lr0.l, false);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarE);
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
            et2.b(this.l, this.m, this.n, z92Var, 0);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
