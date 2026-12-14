package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fp5 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ fp5(Object obj, k82 k82Var, Object obj2, int i, byte b) {
        this.k = b;
        this.l = obj;
        this.m = k82Var;
        this.n = obj2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        byte b2 = 1;
        Object obj3 = this.n;
        Object obj4 = this.m;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ds3.p((nj5) obj5, (k82) obj4, (mv0) obj3, (z92) obj, hw2.z(1));
                break;
            case 1:
                l15 l15Var = (l15) obj5;
                ra6 ra6Var = (ra6) obj4;
                ap4 ap4Var = (ap4) obj;
                long jF = c34.f(l15Var.k, ((c34) obj2).a);
                l15Var.k = jF;
                ra6Var.C(kd2.k, c34.f(((l15) obj3).k, jF));
                if (ra6Var.w(ra6Var.o())) {
                    ap4Var.a();
                    wd2 wd2Var = ra6Var.k;
                    if (wd2Var != null) {
                        ((tn4) wd2Var).a(9);
                    }
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                pu7.b((z72) obj5, (k82) obj4, (nu6) obj3, (z92) obj, hw2.z(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                pu7.a((cn2) obj5, (k82) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                break;
            default:
                fy6 fy6Var = (fy6) obj5;
                bx0 bx0Var = (bx0) obj4;
                mv0 mv0Var = (mv0) obj3;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                byte b3 = 0;
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    sd sdVar = fy6Var.k;
                    boolean zH = z92Var.h(fy6Var);
                    Object objK = z92Var.K();
                    g11 g11Var = null;
                    wz7 wz7Var = dx0.a;
                    if (zH || objK == wz7Var) {
                        objK = new ey6(fy6Var, g11Var, b3);
                        z92Var.g0(objK);
                    }
                    rl3.i((o82) objK, z92Var, sdVar);
                    boolean zH2 = z92Var.h(fy6Var);
                    Object objK2 = z92Var.K();
                    if (zH2 || objK2 == wz7Var) {
                        objK2 = new ey6(fy6Var, g11Var, b2);
                        z92Var.g0(objK2);
                    }
                    rl3.i((o82) objK2, z92Var, sdVar);
                    bx0Var.a(sdVar, mv0Var, z92Var, 0);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ fp5(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }
}
