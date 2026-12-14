package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n20 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ra6 l;

    public /* synthetic */ n20(ra6 ra6Var, int i, byte b) {
        this.k = b;
        this.l = ra6Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ra6 ra6Var = this.l;
        z92 z92Var = (z92) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                z20.e(ra6Var, z92Var, hw2.z(1));
                break;
            default:
                z20.d(ra6Var, z92Var, hw2.z(1));
                break;
        }
        return nm6Var;
    }
}
