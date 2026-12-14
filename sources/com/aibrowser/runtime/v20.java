package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v20 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ gt3 l;
    public final /* synthetic */ d96 m;
    public final /* synthetic */ jc6 n;
    public final /* synthetic */ rb6 o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ ga6 q;
    public final /* synthetic */ bg6 r;
    public final /* synthetic */ ra6 s;
    public final /* synthetic */ ed0 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ le5 v;
    public final /* synthetic */ c74 w;
    public final /* synthetic */ ve6 x;
    public final /* synthetic */ fo4 y;
    public final /* synthetic */ x03 z;

    public /* synthetic */ v20(gt3 gt3Var, d96 d96Var, jc6 jc6Var, rb6 rb6Var, boolean z, ga6 ga6Var, bg6 bg6Var, ra6 ra6Var, ed0 ed0Var, boolean z2, le5 le5Var, c74 c74Var, ve6 ve6Var, fo4 fo4Var, x03 x03Var, byte b) {
        this.k = b;
        this.l = gt3Var;
        this.m = d96Var;
        this.n = jc6Var;
        this.o = rb6Var;
        this.p = z;
        this.q = ga6Var;
        this.r = bg6Var;
        this.s = ra6Var;
        this.t = ed0Var;
        this.u = z2;
        this.v = le5Var;
        this.w = c74Var;
        this.x = ve6Var;
        this.y = fo4Var;
        this.z = x03Var;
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
                    gt3 gt3Var = this.l;
                    ku3 ku3VarF = ds3.F(gt3Var, z92Var, 0);
                    Object objK = z92Var.K();
                    wz7 wz7Var = dx0.a;
                    if (objK == wz7Var) {
                        objK = ip2.A(Boolean.FALSE);
                        z92Var.g0(objK);
                    }
                    ku3 ku3Var = (ku3) objK;
                    boolean zF = z92Var.f(gt3Var);
                    Object objK2 = z92Var.K();
                    if (zF || objK2 == wz7Var) {
                        objK2 = new w(gt3Var, ku3Var, null, (byte) 29);
                        z92Var.g0(objK2);
                    }
                    rl3.i((o82) objK2, z92Var, gt3Var);
                    hv6 hv6Var = (hv6) z92Var.j(ay0.u);
                    boolean zF2 = z92Var.f(gt3Var) | z92Var.f(hv6Var);
                    Object objK3 = z92Var.K();
                    if (zF2 || objK3 == wz7Var) {
                        objK3 = zv5.b(new f8(hv6Var, ku3VarF, (byte) 9));
                        z92Var.g0(objK3);
                    }
                    uy5 uy5Var = (uy5) objK3;
                    ((Boolean) ku3VarF.getValue()).getClass();
                    int i = this.m instanceof c96 ? Integer.MAX_VALUE : 1;
                    rb6 rb6Var = this.o;
                    lq3 lq3VarK0 = pj6.k0(iq3.k, new z50(rb6Var, (byte) 8));
                    rl3.b0(1, i);
                    jc6 jc6Var = this.n;
                    boolean z = this.p;
                    if (i != Integer.MAX_VALUE && !z) {
                        lq3VarK0 = lq3VarK0.y0(new je2(jc6Var, 1, i));
                    }
                    lq3 lq3VarP = he.p(lq3VarK0.y0(new va6(jc6Var)));
                    boolean zBooleanValue = ((Boolean) uy5Var.getValue()).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) ku3Var.getValue()).booleanValue();
                    boolean z2 = this.q == ga6.l;
                    bg6 bg6Var = this.r;
                    ra6 ra6Var = this.s;
                    ed0 ed0Var = this.t;
                    boolean z3 = this.u;
                    lq3 lq3VarY0 = lq3VarP.y0(new n76(zBooleanValue, zBooleanValue2, z2, rb6Var, bg6Var, ra6Var, ed0Var, z3, this.v, this.w, this.x, this.y));
                    am3 am3VarC = g70.c(lr0.l, true);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarY0);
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
                    g70.a(new xa6(rb6Var, bg6Var, jc6Var, z, this.z), z92Var, 0);
                    if (z3 && ((Boolean) uy5Var.getValue()).booleanValue() && ra6Var.s()) {
                        z92Var.W(-810654004);
                        z20.e(ra6Var, z92Var, 0);
                        z92Var.W(-810526873);
                        z20.d(ra6Var, z92Var, 0);
                        z92Var.p(false);
                        z92Var.p(false);
                    } else {
                        z92Var.W(-810390690);
                        z92Var.p(false);
                    }
                    z92Var.p(true);
                }
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    hq3.l.l(ds3.e0(1969169726, new v20(this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, (byte) 0), z92Var2), z92Var2, 6);
                }
                break;
        }
        return nm6Var;
    }
}
