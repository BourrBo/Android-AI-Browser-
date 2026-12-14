package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bu implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ int o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ bu(hv hvVar, boolean z, rd3 rd3Var, cd3 cd3Var, vs vsVar, int i) {
        this.k = (byte) 1;
        this.l = hvVar;
        this.m = z;
        this.p = rd3Var;
        this.q = cd3Var;
        this.n = vsVar;
        this.o = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.o;
        Object obj3 = this.n;
        Object obj4 = this.q;
        Object obj5 = this.p;
        Object obj6 = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(i | 1);
                t75.d((hv) obj6, (nr) obj5, this.m, (yt) obj4, (vs) obj3, (z92) obj, iZ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iZ2 = hw2.z(i | 1);
                t75.b((hv) obj6, this.m, (rd3) obj5, (cd3) obj4, (vs) obj3, (z92) obj, iZ2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iZ3 = hw2.z(i | 1);
                uc0.O((q90) obj6, (h55) obj5, this.m, (at5) obj4, (z72) obj3, (z92) obj, iZ3);
                break;
            default:
                ((Integer) obj2).intValue();
                int iZ4 = hw2.z(i | 1);
                xm7.a((String) obj6, (z72) obj5, (String) obj4, this.m, (z72) obj3, (z92) obj, iZ4);
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ bu(Object obj, Object obj2, boolean z, Object obj3, Object obj4, int i, byte b) {
        this.k = b;
        this.l = obj;
        this.p = obj2;
        this.m = z;
        this.q = obj3;
        this.n = obj4;
        this.o = i;
    }

    public /* synthetic */ bu(String str, z72 z72Var, String str2, boolean z, z72 z72Var2, int i) {
        this.k = (byte) 3;
        this.l = str;
        this.p = z72Var;
        this.q = str2;
        this.m = z;
        this.n = z72Var2;
        this.o = i;
    }
}
