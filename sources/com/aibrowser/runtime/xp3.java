package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xp3 implements o82 {
    public final /* synthetic */ long k;
    public final /* synthetic */ z72 l;
    public final /* synthetic */ xq5 m;
    public final /* synthetic */ al n;
    public final /* synthetic */ d31 o;
    public final /* synthetic */ k82 p;
    public final /* synthetic */ lq3 q;
    public final /* synthetic */ float r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ bq5 t;
    public final /* synthetic */ long u;
    public final /* synthetic */ long v;
    public final /* synthetic */ o82 w;
    public final /* synthetic */ o82 x;
    public final /* synthetic */ mv0 y;

    public xp3(long j, z72 z72Var, xq5 xq5Var, bq3 bq3Var, al alVar, d31 d31Var, k82 k82Var, lq3 lq3Var, float f, boolean z, bq5 bq5Var, long j2, long j3, o82 o82Var, o82 o82Var2, mv0 mv0Var) {
        this.k = j;
        this.l = z72Var;
        this.m = xq5Var;
        this.n = alVar;
        this.o = d31Var;
        this.p = k82Var;
        this.q = lq3Var;
        this.r = f;
        this.s = z;
        this.t = bq5Var;
        this.u = j2;
        this.v = j3;
        this.w = o82Var;
        this.x = o82Var2;
        this.y = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            lq3 lq3VarB = su7.b(qt5.c);
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new hn2((byte) 24);
                z92Var.g0(objK);
            }
            lq3 lq3VarA = jm5.a(lq3VarB, false, (k82) objK);
            am3 am3VarC = g70.c(lr0.l, false);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarA);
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
            xq5 xq5Var = this.m;
            boolean z = ((yq5) xq5Var.c.h.getValue()) != yq5.k;
            long j = this.k;
            z72 z72Var = this.l;
            aq3.c(j, z72Var, z, z92Var, 0);
            aq3.b(this.n, this.o, z72Var, this.p, this.q, xq5Var, this.r, this.s, this.t, this.u, this.v, 0.0f, this.w, this.x, this.y, z92Var, 70);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
