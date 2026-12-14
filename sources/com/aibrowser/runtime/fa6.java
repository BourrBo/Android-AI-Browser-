package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fa6 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ l15 l;
    public final /* synthetic */ l15 m;
    public final /* synthetic */ ra6 n;

    public /* synthetic */ fa6(l15 l15Var, l15 l15Var2, ra6 ra6Var, byte b) {
        this.k = b;
        this.l = l15Var;
        this.m = l15Var2;
        this.n = ra6Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        l15 l15Var = this.m;
        ra6 ra6Var = this.n;
        l15 l15Var2 = this.l;
        switch (b) {
            case 0:
                ra6.h(l15Var2, l15Var, ra6Var);
                break;
            case 1:
                ra6.f(l15Var2, l15Var, ra6Var);
                break;
            case 2:
                ra6.f(l15Var2, l15Var, ra6Var);
                break;
            default:
                ra6.h(l15Var2, l15Var, ra6Var);
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ fa6(l15 l15Var, ra6 ra6Var, l15 l15Var2, byte b) {
        this.k = b;
        this.l = l15Var;
        this.n = ra6Var;
        this.m = l15Var2;
    }
}
