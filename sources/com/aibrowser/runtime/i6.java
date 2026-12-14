package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i6 implements q82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ i6(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.k;
        wz7 wz7Var = dx0.a;
        nm6 nm6Var = nm6.a;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                lw3 lw3Var = (lw3) obj5;
                z92 z92Var = (z92) obj3;
                ((Integer) obj4).getClass();
                ((ql) obj).getClass();
                ((pv3) obj2).getClass();
                boolean zH = z92Var.h(lw3Var);
                Object objK = z92Var.K();
                if (zH || objK == wz7Var) {
                    objK = new r6(lw3Var, (byte) 3);
                    z92Var.g0(objK);
                }
                z72 z72Var = (z72) objK;
                boolean zH2 = z92Var.h(lw3Var);
                Object objK2 = z92Var.K();
                if (zH2 || objK2 == wz7Var) {
                    objK2 = new n6(lw3Var, (byte) 0);
                    z92Var.g0(objK2);
                }
                gs8.a(z72Var, (z72) objK2, null, z92Var, 0);
                break;
            case 1:
                lw3 lw3Var2 = (lw3) obj5;
                z92 z92Var2 = (z92) obj3;
                ((Integer) obj4).getClass();
                ((ql) obj).getClass();
                ((pv3) obj2).getClass();
                boolean zH3 = z92Var2.h(lw3Var2);
                Object objK3 = z92Var2.K();
                if (zH3 || objK3 == wz7Var) {
                    r6 r6Var = new r6(0, lw3Var2, lw3.class, "popBackStack", "popBackStack()Z", 8, (byte) 9);
                    z92Var2.g0(r6Var);
                    objK3 = r6Var;
                }
                z72 z72Var2 = (z72) objK3;
                boolean zH4 = z92Var2.h(lw3Var2);
                Object objK4 = z92Var2.K();
                if (zH4 || objK4 == wz7Var) {
                    objK4 = new b6(lw3Var2, (byte) 1);
                    z92Var2.g0(objK4);
                }
                pu7.b(z72Var2, (k82) objK4, null, z92Var2, 0);
                break;
            case 2:
                lw3 lw3Var3 = (lw3) obj5;
                z92 z92Var3 = (z92) obj3;
                ((Integer) obj4).getClass();
                ((ql) obj).getClass();
                ((pv3) obj2).getClass();
                boolean zH5 = z92Var3.h(lw3Var3);
                Object objK5 = z92Var3.K();
                if (zH5 || objK5 == wz7Var) {
                    objK5 = new r6(lw3Var3, (byte) 0);
                    z92Var3.g0(objK5);
                }
                x8.a((z72) objK5, null, z92Var3, 0);
                break;
            case 3:
                lw3 lw3Var4 = (lw3) obj5;
                z92 z92Var4 = (z92) obj3;
                ((Integer) obj4).getClass();
                ((ql) obj).getClass();
                ((pv3) obj2).getClass();
                boolean zH6 = z92Var4.h(lw3Var4);
                Object objK6 = z92Var4.K();
                if (zH6 || objK6 == wz7Var) {
                    objK6 = new r6(lw3Var4, (byte) 1);
                    z92Var4.g0(objK6);
                }
                s58.a((z72) objK6, null, z92Var4, 0);
                break;
            case 4:
                lw3 lw3Var5 = (lw3) obj5;
                z92 z92Var5 = (z92) obj3;
                ((Integer) obj4).getClass();
                ((ql) obj).getClass();
                ((pv3) obj2).getClass();
                boolean zH7 = z92Var5.h(lw3Var5);
                Object objK7 = z92Var5.K();
                if (zH7 || objK7 == wz7Var) {
                    objK7 = new r6(lw3Var5, (byte) 2);
                    z92Var5.g0(objK7);
                }
                x88.a((z72) objK7, null, z92Var5, 0);
                break;
            default:
                p82 p82Var = (p82) obj5;
                h83 h83Var = (h83) obj;
                ((Integer) obj2).intValue();
                z92 z92Var6 = (z92) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= z92Var6.f(h83Var) ? 4 : 2;
                }
                if (!z92Var6.N(iIntValue & 1, (iIntValue & 131) != 130)) {
                    z92Var6.Q();
                } else {
                    p82Var.f(h83Var, z92Var6, Integer.valueOf(iIntValue & 14));
                }
                break;
        }
        return nm6Var;
    }
}
