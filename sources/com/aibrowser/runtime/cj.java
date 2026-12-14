package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cj implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ lq3 l;
    public final /* synthetic */ mv0 m;
    public final /* synthetic */ int n;

    public /* synthetic */ cj(lq3 lq3Var, mv0 mv0Var, int i, byte b) {
        this.k = b;
        this.l = lq3Var;
        this.m = mv0Var;
        this.n = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.n;
        mv0 mv0Var = this.m;
        lq3 lq3Var = this.l;
        z92 z92Var = (z92) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                he.d(lq3Var, mv0Var, z92Var, hw2.z(i | 1));
                break;
            case 1:
                he.e(lq3Var, mv0Var, z92Var, hw2.z(i | 1));
                break;
            default:
                qb1.d(lq3Var, mv0Var, z92Var, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }
}
