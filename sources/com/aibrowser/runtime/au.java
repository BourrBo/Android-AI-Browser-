package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class au implements o82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ hv l;
    public final /* synthetic */ nr m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ yt o;
    public final /* synthetic */ vs p;

    public /* synthetic */ au(hv hvVar, nr nrVar, boolean z, yt ytVar, vs vsVar) {
        this.l = hvVar;
        this.m = nrVar;
        this.n = z;
        this.o = ytVar;
        this.p = vsVar;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    lq3 lq3VarB = su7.b(su7.c(qt5.c));
                    am3 am3VarC = g70.c(lr0.p, false);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarB);
                    xw0.c.getClass();
                    z92Var.Z();
                    boolean z = z92Var.S;
                    xx0 xx0Var = i63.c0;
                    if (z) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    tv0 tv0Var = wz7.p;
                    qu2.M(tv0Var, z92Var, am3VarC);
                    tv0 tv0Var2 = wz7.o;
                    qu2.M(tv0Var2, z92Var, zl4VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    tv0 tv0Var3 = wz7.q;
                    qu2.M(tv0Var3, z92Var, numValueOf);
                    qu2.F(z92Var);
                    tv0 tv0Var4 = wz7.n;
                    qu2.M(tv0Var4, z92Var, lq3VarD0);
                    iq3 iq3Var = iq3.k;
                    lq3 lq3VarW = ds3.W(ys7.b(qt5.m(iq3Var, 520.0f, 1).y0(qt5.a), ys7.a(z92Var), true), 24.0f);
                    gt0 gt0VarA = et0.a(new pw(16.0f, new lw((byte) 0)), lr0.x, z92Var, 6);
                    int iHashCode2 = Long.hashCode(z92Var.T);
                    zl4 zl4VarL2 = z92Var.l();
                    lq3 lq3VarD1 = he.d0(z92Var, lq3VarW);
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(tv0Var, z92Var, gt0VarA);
                    qu2.M(tv0Var2, z92Var, zl4VarL2);
                    ps4.t(iHashCode2, z92Var, tv0Var3, z92Var);
                    qu2.M(tv0Var4, z92Var, lq3VarD1);
                    String strB = ao2.B(R.string.app_lock_title, z92Var);
                    Object objK = z92Var.K();
                    if (objK == dx0.a) {
                        objK = new w1((byte) 22);
                        z92Var.g0(objK);
                    }
                    mb6.b(strB, jm5.a(iq3Var, false, (k82) objK), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).e, z92Var, 0, 0, 131068);
                    t75.a(this.l, this.m, this.n, this.o, this.p, z92Var, 0);
                    z92Var.p(true);
                    z92Var.p(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                t75.a(this.l, this.m, this.n, this.o, this.p, (z92) obj, hw2.z(1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ au(hv hvVar, nr nrVar, boolean z, yt ytVar, vs vsVar, int i) {
        this.l = hvVar;
        this.m = nrVar;
        this.n = z;
        this.o = ytVar;
        this.p = vsVar;
    }
}
