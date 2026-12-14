package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oh implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ cq4 l;
    public final /* synthetic */ ku3 m;

    public /* synthetic */ oh(cq4 cq4Var, ku3 ku3Var, byte b) {
        this.k = b;
        this.l = cq4Var;
        this.m = ku3Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ku3 ku3Var = this.m;
        cq4 cq4Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    b91.f(uh.b.a(Boolean.TRUE), ds3.e0(1022273628, new oh(cq4Var, ku3Var, (byte) 1), z92Var), z92Var, 56);
                }
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    Object objK = z92Var2.K();
                    wz7 wz7Var = dx0.a;
                    if (objK == wz7Var) {
                        objK = new w1((byte) 14);
                        z92Var2.g0(objK);
                    }
                    lq3 lq3VarA = jm5.a(iq3.k, false, (k82) objK);
                    boolean zH = z92Var2.h(cq4Var);
                    Object objK2 = z92Var2.K();
                    if (zH || objK2 == wz7Var) {
                        objK2 = new nh(cq4Var, (byte) 0);
                        z92Var2.g0(objK2);
                    }
                    lq3 lq3VarY0 = lq3VarA.y0(new t44((k82) objK2));
                    float f = cq4Var.getCanCalculatePosition() ? 1.0f : 0.0f;
                    if (f != 1.0f) {
                        lq3VarY0 = y75.F(lq3VarY0, 0.0f, 0.0f, f, 0.0f, 0L, null, true, 0L, 0L, 1044475);
                    }
                    o82 o82Var = (o82) ku3Var.getValue();
                    Object objK3 = z92Var2.K();
                    if (objK3 == wz7Var) {
                        objK3 = af.c;
                        z92Var2.g0(objK3);
                    }
                    am3 am3Var = (am3) objK3;
                    int iHashCode = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL = z92Var2.l();
                    lq3 lq3VarD0 = he.d0(z92Var2, lq3VarY0);
                    xw0.c.getClass();
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(i63.c0);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(wz7.p, z92Var2, am3Var);
                    qu2.M(wz7.o, z92Var2, zl4VarL);
                    qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
                    qu2.F(z92Var2);
                    qu2.M(wz7.n, z92Var2, lq3VarD0);
                    o82Var.invoke(z92Var2, 0);
                    z92Var2.p(true);
                }
                break;
        }
        return nm6Var;
    }
}
