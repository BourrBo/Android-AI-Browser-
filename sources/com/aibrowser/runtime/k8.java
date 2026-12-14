package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k8 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ k8(Context context, g84 g84Var, r46 r46Var, String str, z72 z72Var) {
        this.k = (byte) 2;
        this.l = context;
        this.m = g84Var;
        this.o = r46Var;
        this.p = str;
        this.n = z72Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.p;
        Object obj4 = this.o;
        Object obj5 = this.m;
        Object obj6 = this.n;
        Object obj7 = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                x8.g((y8) obj7, (k82) obj5, (z72) obj6, (z72) obj4, (z72) obj3, (z92) obj, hw2.z(9));
                break;
            case 1:
                g84 g84Var = (g84) obj7;
                String[] strArr = (String[]) obj5;
                uk ukVar = (uk) obj6;
                zs5 zs5Var = (zs5) obj4;
                r46 r46Var = (r46) obj3;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    boolean zH = z92Var.h(g84Var) | z92Var.h(strArr) | z92Var.h(ukVar) | z92Var.h(zs5Var) | z92Var.h(r46Var);
                    Object objK = z92Var.K();
                    if (zH || objK == dx0.a) {
                        ph phVar = new ph(g84Var, strArr, ukVar, zs5Var, r46Var, (byte) 2);
                        z92Var.g0(phVar);
                        objK = phVar;
                    }
                    y75.a((z72) objK, null, false, null, null, null, null, null, fl7.f, z92Var, 805306368, 510);
                }
                break;
            case 2:
                Context context = (Context) obj7;
                g84 g84Var2 = (g84) obj5;
                r46 r46Var2 = (r46) obj4;
                String str = (String) obj3;
                z72 z72Var = (z72) obj6;
                String str2 = (String) obj;
                String str3 = (String) obj2;
                str2.getClass();
                if (str3 == null) {
                    str3 = "";
                }
                if (!uc0.W(context, str2, str3, g84Var2)) {
                    r46.k(r46Var2, str, null, 6);
                }
                z72Var.a();
                break;
            case 3:
                ((Integer) obj2).getClass();
                vp8.b((o82) obj7, (o82) obj5, (mv0) obj6, (o82) obj4, (o82) obj3, (z92) obj, hw2.z(385));
                break;
            default:
                ((Integer) obj2).getClass();
                bt7.C((String) obj7, (z72) obj6, (k82) obj5, (bj5) obj4, (h53) obj3, (z92) obj, hw2.z(1));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ k8(g84 g84Var, String[] strArr, uk ukVar, zs5 zs5Var, r46 r46Var) {
        this.k = (byte) 1;
        this.l = g84Var;
        this.m = strArr;
        this.n = ukVar;
        this.o = zs5Var;
        this.p = r46Var;
    }

    public /* synthetic */ k8(Object obj, w82 w82Var, w82 w82Var2, w82 w82Var3, w82 w82Var4, int i, byte b) {
        this.k = b;
        this.l = obj;
        this.m = w82Var;
        this.n = w82Var2;
        this.o = w82Var3;
        this.p = w82Var4;
    }

    public /* synthetic */ k8(String str, z72 z72Var, k82 k82Var, bj5 bj5Var, h53 h53Var, int i) {
        this.k = (byte) 4;
        this.l = str;
        this.n = z72Var;
        this.m = k82Var;
        this.o = bj5Var;
        this.p = h53Var;
    }
}
