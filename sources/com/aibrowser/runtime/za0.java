package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class za0 implements o82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ z72 l;
    public final /* synthetic */ z72 m;

    public /* synthetic */ za0(z72 z72Var, z72 z72Var2) {
        this.l = z72Var;
        this.m = z72Var2;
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
                    lq3 lq3VarX = ds3.X(iq3.k, 12.0f, 4.0f);
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var, 0);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarX);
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
                    qu2.M(tv0Var, z92Var, gt0VarA);
                    tv0 tv0Var2 = wz7.o;
                    qu2.M(tv0Var2, z92Var, zl4VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    tv0 tv0Var3 = wz7.q;
                    qu2.M(tv0Var3, z92Var, numValueOf);
                    qu2.F(z92Var);
                    tv0 tv0Var4 = wz7.n;
                    qu2.M(tv0Var4, z92Var, lq3VarD0);
                    mb6.b(ao2.B(R.string.browser_search_challenge_body, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).l, z92Var, 0, 0, 131070);
                    zy1 zy1Var = qt5.a;
                    la5 la5VarA = ka5.a(ds3.f, lr0.u, z92Var, 6);
                    int iHashCode2 = Long.hashCode(z92Var.T);
                    zl4 zl4VarL2 = z92Var.l();
                    lq3 lq3VarD1 = he.d0(z92Var, zy1Var);
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(tv0Var, z92Var, la5VarA);
                    qu2.M(tv0Var2, z92Var, zl4VarL2);
                    ps4.t(iHashCode2, z92Var, tv0Var3, z92Var);
                    qu2.M(tv0Var4, z92Var, lq3VarD1);
                    y75.l(this.l, ma5.a(1.0f), false, null, null, null, fl7.i, z92Var, 805306368, 508);
                    y75.l(this.m, ma5.a(1.0f), false, null, null, null, fl7.j, z92Var, 805306368, 508);
                    z92Var.p(true);
                    z92Var.p(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                uc0.K(this.l, this.m, (z92) obj, hw2.z(1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ za0(z72 z72Var, z72 z72Var2, int i) {
        this.l = z72Var;
        this.m = z72Var2;
    }
}
