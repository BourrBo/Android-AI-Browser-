package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class st0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ y96 l;
    public final /* synthetic */ mv0 m;
    public final /* synthetic */ int n;

    public /* synthetic */ st0(y96 y96Var, mv0 mv0Var, int i, byte b) {
        this.k = b;
        this.l = y96Var;
        this.m = mv0Var;
        this.n = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.n;
        mv0 mv0Var = this.m;
        y96 y96Var = this.l;
        z92 z92Var = (z92) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                t60.g(y96Var, mv0Var, z92Var, hw2.z(i | 1));
                break;
            default:
                ds3.f(y96Var, mv0Var, z92Var, hw2.z(i | 1));
                break;
        }
        return nm6Var;
    }
}
