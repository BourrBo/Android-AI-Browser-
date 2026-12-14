package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qe implements o82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ long l;
    public final /* synthetic */ Object m;

    public /* synthetic */ qe(long j, o82 o82Var, int i) {
        this.l = j;
        this.m = o82Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.m;
        long j = this.l;
        switch (b) {
            case 0:
                lq3 lq3Var = (lq3) obj3;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else if (j == 9205357640488583168L) {
                    z92Var.W(-1243644858);
                    ve.b(lq3Var, z92Var, 0, 0);
                    z92Var.p(false);
                } else {
                    z92Var.W(-1244013944);
                    lq3 lq3VarG = qt5.g(lq3Var, yk1.b(j), yk1.a(j), 0.0f, 0.0f, 12);
                    am3 am3VarC = g70.c(lr0.m, false);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarG);
                    xw0.c.getClass();
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(i63.c0);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(wz7.p, z92Var, am3VarC);
                    qu2.M(wz7.o, z92Var, zl4VarL);
                    qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
                    qu2.F(z92Var);
                    qu2.M(wz7.n, z92Var, lq3VarD0);
                    ve.b(null, z92Var, 0, 1);
                    z92Var.p(true);
                    z92Var.p(false);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                et2.c(j, (o82) obj3, (z92) obj, hw2.z(1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ qe(long j, lq3 lq3Var) {
        this.l = j;
        this.m = lq3Var;
    }
}
