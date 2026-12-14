package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ic0 implements p82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ q90 l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ ic0(m46 m46Var, q90 q90Var, uk ukVar, oa0 oa0Var, boolean z) {
        this.n = m46Var;
        this.l = q90Var;
        this.o = ukVar;
        this.p = oa0Var;
        this.m = z;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj4 = this.p;
        Object obj5 = this.o;
        Object obj6 = this.n;
        switch (b) {
            case 0:
                String str = (String) obj6;
                h55 h55Var = (h55) obj5;
                at5 at5Var = (at5) obj4;
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    z92Var.Q();
                } else {
                    lq3 lq3VarX = ds3.X(ys7.b(qt5.a, ys7.a(z92Var), true), 20.0f, 8.0f);
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var, 0);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarX);
                    xw0.c.getClass();
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(i63.c0);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(wz7.p, z92Var, gt0VarA);
                    qu2.M(wz7.o, z92Var, zl4VarL);
                    qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
                    qu2.F(z92Var);
                    qu2.M(wz7.n, z92Var, lq3VarD0);
                    String strB = ao2.B(R.string.browser_protection_title, z92Var);
                    Object objK = z92Var.K();
                    if (objK == dx0.a) {
                        objK = new o20((byte) 12);
                        z92Var.g0(objK);
                    }
                    iq3 iq3Var = iq3.k;
                    lq3 lq3VarA = jm5.a(iq3Var, false, (k82) objK);
                    zn1 zn1Var = bl6.a;
                    mb6.b(strB, lq3VarA, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).f, z92Var, 0, 0, 131068);
                    mb6.b(str, ds3.Z(iq3Var, 0.0f, 4.0f, 0.0f, 12.0f, 5), ((us0) z92Var.j(ws0.a)).s, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).k, z92Var, 48, 0, 131064);
                    if (h55Var == null) {
                        z92Var.W(-1988101339);
                    } else {
                        z92Var.W(-1988101338);
                        uc0.N(h55Var, this.m, at5Var, z92Var, 0);
                    }
                    z92Var.p(false);
                    hj2 hj2VarA = kt7.a();
                    String strB2 = ao2.B(R.string.browser_protection_trackers, z92Var);
                    q90 q90Var = this.l;
                    int i3 = q90Var.h;
                    uc0.H(hj2VarA, strB2, ao2.v(R.plurals.browser_trackers_blocked, i3, new Object[]{Integer.valueOf(i3)}, z92Var), z92Var, 0);
                    uc0.H(bq8.a(), ao2.B(R.string.browser_protection_connection, z92Var), uc0.V(q90Var.i), z92Var, 0);
                    hj2 hj2VarA2 = gu7.a();
                    String strB3 = ao2.B(R.string.browser_protection_controls, z92Var);
                    if (h55Var == null || !(!h55Var.e.c())) {
                        i = -1987166006;
                        i2 = R.string.browser_protection_global_defaults;
                    } else {
                        i = -1987269205;
                        i2 = R.string.browser_protection_site_overrides;
                    }
                    uc0.H(hj2VarA2, strB3, l8.h(z92Var, i, i2, z92Var, false), z92Var, 0);
                    vp2.a(z92Var, qt5.d(iq3Var, 24.0f));
                    z92Var.p(true);
                }
                break;
            default:
                m46 m46Var = (m46) obj6;
                uk ukVar = (uk) obj5;
                oa0 oa0Var = (oa0) obj4;
                se4 se4Var = (se4) obj;
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                se4Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= z92Var2.f(se4Var) ? 4 : 2;
                }
                if (!z92Var2.N(1 & iIntValue2, (iIntValue2 & 19) != 18)) {
                    z92Var2.Q();
                } else {
                    uc0.l(m46Var, this.l, ukVar, oa0Var, this.m, ds3.V(iq3.k, se4Var), z92Var2, 8);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ ic0(String str, h55 h55Var, q90 q90Var, boolean z, at5 at5Var) {
        this.n = str;
        this.o = h55Var;
        this.l = q90Var;
        this.m = z;
        this.p = at5Var;
    }
}
