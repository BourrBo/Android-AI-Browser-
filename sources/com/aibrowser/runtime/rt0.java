package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rt0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ra6 l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ mv0 n;
    public final /* synthetic */ int o;

    public /* synthetic */ rt0(ra6 ra6Var, boolean z, mv0 mv0Var, int i, byte b) {
        this.k = b;
        this.l = ra6Var;
        this.m = z;
        this.n = mv0Var;
        this.o = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.o;
        mv0 mv0Var = this.n;
        boolean z = this.m;
        ra6 ra6Var = this.l;
        z92 z92Var = (z92) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                t60.h(ra6Var, z, mv0Var, z92Var, hw2.z(i | 1));
                break;
            default:
                ds3.g(ra6Var, z, mv0Var, z92Var, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }
}
