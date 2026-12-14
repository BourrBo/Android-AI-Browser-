package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class o26 implements o82 {
    public final /* synthetic */ lq3 k;
    public final /* synthetic */ bq5 l;
    public final /* synthetic */ long m;
    public final /* synthetic */ float n;
    public final /* synthetic */ n60 o;
    public final /* synthetic */ gt3 p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ z72 r;
    public final /* synthetic */ float s;
    public final /* synthetic */ mv0 t;

    public o26(lq3 lq3Var, bq5 bq5Var, long j, float f, n60 n60Var, gt3 gt3Var, boolean z, z72 z72Var, float f2, mv0 mv0Var) {
        this.k = lq3Var;
        this.l = bq5Var;
        this.m = j;
        this.n = f;
        this.o = n60Var;
        this.p = gt3Var;
        this.q = z;
        this.r = z72Var;
        this.s = f2;
        this.t = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            fg2 fg2Var = po2.a;
            lq3 lq3VarQ = y75.q(qp2.w(q26.c(this.k.y0(ap3.k), this.l, q26.d(this.m, this.n, z92Var), this.o, ((wc1) z92Var.j(ay0.h)).m0(this.s)), this.p, i75.a(false, 0.0f, 7), this.q, null, this.r, 24));
            am3 am3VarC = g70.c(lr0.l, true);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarQ);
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
            this.t.invoke(z92Var, 0);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
