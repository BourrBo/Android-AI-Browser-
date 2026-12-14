package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pl3 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ pl3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
        this.p = obj4;
        this.q = obj5;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.l;
        Object obj3 = this.q;
        Object obj4 = this.n;
        Object obj5 = this.m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ql3.a((us0) obj5, (pr3) obj4, (gq5) this.o, (zk6) this.p, (mv0) obj3, (z92) obj, hw2.z(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int iZ = hw2.z(i | 1);
                he.f((pg6) obj5, (mg6) obj4, this.o, this.p, (mz1) obj3, (z92) obj, iZ);
                break;
        }
        return nm6Var;
    }
}
