package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hd3 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ hd3(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
        this.p = obj4;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        Object obj3 = this.n;
        nm6 nm6Var = nm6.a;
        int i = this.l;
        Object obj4 = this.p;
        Object obj5 = this.o;
        Object obj6 = this.m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(i | 1);
                fo2.a((Boolean) obj6, this.n, (od3) obj5, (k82) obj4, (z92) obj, iZ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                ql3.b((us0) obj6, (gq5) obj3, (zk6) obj5, (mv0) obj4, (z92) obj, hw2.z(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                ds3.w((mp5) obj6, (z72) obj3, (av5) obj5, (mo5) obj4, (z92) obj, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }
}
