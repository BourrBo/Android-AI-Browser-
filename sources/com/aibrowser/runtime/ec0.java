package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ec0 implements o82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ ec0(m46 m46Var, q90 q90Var, uk ukVar, oa0 oa0Var, boolean z, lq3 lq3Var, int i) {
        this.m = m46Var;
        this.n = q90Var;
        this.o = ukVar;
        this.p = oa0Var;
        this.l = z;
        this.q = lq3Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.q;
        Object obj4 = this.p;
        Object obj5 = this.o;
        Object obj6 = this.n;
        Object obj7 = this.m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(9);
                uc0.l((m46) obj7, (q90) obj6, (uk) obj5, (oa0) obj4, this.l, (lq3) obj3, (z92) obj, iZ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ2 = hw2.z(1);
                bt7.w((String) obj7, (String) obj6, this.l, (k82) obj5, (z72) obj4, (z72) obj3, (z92) obj, iZ2);
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ ec0(String str, String str2, boolean z, k82 k82Var, z72 z72Var, z72 z72Var2, int i) {
        this.m = str;
        this.n = str2;
        this.l = z;
        this.o = k82Var;
        this.p = z72Var;
        this.q = z72Var2;
    }
}
