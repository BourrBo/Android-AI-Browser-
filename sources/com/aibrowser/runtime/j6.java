package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j6 implements q82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ lw3 l;
    public final /* synthetic */ k82 m;

    public /* synthetic */ j6(k82 k82Var, lw3 lw3Var) {
        this.k = (byte) 0;
        this.m = k82Var;
        this.l = lw3Var;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.k;
        k82 k82Var = this.m;
        nm6 nm6Var = nm6.a;
        wz7 wz7Var = dx0.a;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj3;
                ((Integer) obj4).getClass();
                ((ql) obj).getClass();
                ((pv3) obj2).getClass();
                lw3 lw3Var = this.l;
                boolean zH = z92Var.h(lw3Var);
                Object objK = z92Var.K();
                if (zH || objK == wz7Var) {
                    objK = new m6(lw3Var, (byte) 1);
                    z92Var.g0(objK);
                }
                k82 k82Var2 = (k82) objK;
                boolean zH2 = z92Var.h(lw3Var);
                Object objK2 = z92Var.K();
                if (zH2 || objK2 == wz7Var) {
                    objK2 = new o6(lw3Var, (byte) 0);
                    z92Var.g0(objK2);
                }
                xf2.g(this.m, k82Var2, (z72) objK2, null, z92Var, 0);
                break;
            case 1:
                z92 z92Var2 = (z92) obj3;
                ((Integer) obj4).getClass();
                ((ql) obj).getClass();
                ((pv3) obj2).getClass();
                lw3 lw3Var2 = this.l;
                boolean zH3 = z92Var2.h(lw3Var2);
                Object objK3 = z92Var2.K();
                if (zH3 || objK3 == wz7Var) {
                    r6 r6Var = new r6(0, lw3Var2, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 4);
                    z92Var2.g0(r6Var);
                    objK3 = r6Var;
                }
                xm7.b((z72) objK3, k82Var, null, z92Var2, 0);
                break;
            case 2:
                z92 z92Var3 = (z92) obj3;
                ((Integer) obj4).getClass();
                ((ql) obj).getClass();
                ((pv3) obj2).getClass();
                lw3 lw3Var3 = this.l;
                boolean zH4 = z92Var3.h(lw3Var3);
                Object objK4 = z92Var3.K();
                if (zH4 || objK4 == wz7Var) {
                    r6 r6Var2 = new r6(0, lw3Var3, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 5);
                    z92Var3.g0(r6Var2);
                    objK4 = r6Var2;
                }
                qk7.b((z72) objK4, k82Var, null, z92Var3, 0);
                break;
            case 3:
                pv3 pv3Var = (pv3) obj2;
                z92 z92Var4 = (z92) obj3;
                ((Integer) obj4).getClass();
                ((ql) obj).getClass();
                pv3Var.getClass();
                String str = ((p24) rr8.c(pv3Var, f35.a.b(p24.class))).a;
                lw3 lw3Var4 = this.l;
                boolean zH5 = z92Var4.h(lw3Var4);
                Object objK5 = z92Var4.K();
                if (zH5 || objK5 == wz7Var) {
                    r6 r6Var3 = new r6(0, lw3Var4, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 8);
                    z92Var4.g0(r6Var3);
                    objK5 = r6Var3;
                }
                y24.e(str, (z72) objK5, this.m, null, z92Var4, 0);
                break;
            default:
                pv3 pv3Var2 = (pv3) obj2;
                z92 z92Var5 = (z92) obj3;
                ((Integer) obj4).getClass();
                ((ql) obj).getClass();
                pv3Var2.getClass();
                String str2 = ((ig5) rr8.c(pv3Var2, f35.a.b(ig5.class))).a;
                lw3 lw3Var5 = this.l;
                boolean zH6 = z92Var5.h(lw3Var5);
                Object objK6 = z92Var5.K();
                if (zH6 || objK6 == wz7Var) {
                    r6 r6Var4 = new r6(0, lw3Var5, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 11);
                    z92Var5.g0(r6Var4);
                    objK6 = r6Var4;
                }
                bt7.C(str2, (z72) objK6, this.m, null, null, z92Var5, 0);
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ j6(lw3 lw3Var, k82 k82Var, byte b) {
        this.k = b;
        this.l = lw3Var;
        this.m = k82Var;
    }
}
