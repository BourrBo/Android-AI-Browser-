package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hk3 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ z72 o;
    public final /* synthetic */ int p;
    public final /* synthetic */ byte q;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hk3(Object obj, Object obj2, boolean z, z72 z72Var, int i, int i2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = z;
        this.o = z72Var;
        this.p = i;
        this.q = i2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.p;
        Object obj3 = this.m;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(i | 1);
                pj6.H((lv) obj4, (tv) obj3, this.n, this.o, (z92) obj, iZ, this.q);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iZ2 = hw2.z(i | 1);
                pj6.H((lv) obj4, (tv) obj3, this.n, this.o, (z92) obj, iZ2, this.q);
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ3 = hw2.z(i | 1);
                rk7.b((String) obj4, (hj2) obj3, this.n, this.o, (z92) obj, iZ3, this.q);
                break;
        }
        return nm6Var;
    }
}
