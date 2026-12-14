package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gh1 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ gh1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.o = obj4;
        this.p = obj5;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        wz7 wz7Var = dx0.a;
        Object obj3 = this.p;
        Object obj4 = this.o;
        Object obj5 = this.n;
        Object obj6 = this.m;
        Object obj7 = this.l;
        switch (b) {
            case 0:
                pv3 pv3Var = (pv3) obj7;
                mh1 mh1Var = (mh1) obj6;
                rb5 rb5Var = (rb5) obj5;
                cw5 cw5Var = (cw5) obj4;
                lh1 lh1Var = (lh1) obj3;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    boolean zH = z92Var.h(pv3Var) | z92Var.h(mh1Var);
                    Object objK = z92Var.K();
                    if (zH || objK == wz7Var) {
                        objK = new p6(cw5Var, pv3Var, mh1Var, (byte) 13);
                        z92Var.g0(objK);
                    }
                    rl3.f(pv3Var, (k82) objK, z92Var);
                    qu2.d(pv3Var, rb5Var, ds3.e0(-497631156, new wa0(lh1Var, pv3Var, (byte) 22), z92Var), z92Var, 384);
                }
                break;
            default:
                lq3 lq3Var = (lq3) obj7;
                ku3 ku3Var = (ku3) obj6;
                mv0 mv0Var = (mv0) obj5;
                l20 l20Var = (l20) obj4;
                z72 z72Var = (z72) obj3;
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    Object objK2 = z92Var2.K();
                    if (objK2 == wz7Var) {
                        objK2 = new qn4(ku3Var, (byte) 0);
                        z92Var2.g0(objK2);
                    }
                    lq3 lq3VarA0 = qp2.a0(lq3Var, (k82) objK2);
                    am3 am3VarC = g70.c(lr0.l, true);
                    int iHashCode = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL = z92Var2.l();
                    lq3 lq3VarD0 = he.d0(z92Var2, lq3VarA0);
                    xw0.c.getClass();
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(i63.c0);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(wz7.p, z92Var2, am3VarC);
                    qu2.M(wz7.o, z92Var2, zl4VarL);
                    qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
                    qu2.F(z92Var2);
                    qu2.M(wz7.n, z92Var2, lq3VarD0);
                    mv0Var.invoke(z92Var2, 0);
                    l20Var.b(z72Var, z92Var2, 6);
                    z92Var2.p(true);
                }
                break;
        }
        return nm6Var;
    }
}
