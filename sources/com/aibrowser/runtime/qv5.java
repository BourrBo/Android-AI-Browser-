package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qv5 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ k82 l;
    public final /* synthetic */ k82 m;

    public /* synthetic */ qv5(k82 k82Var, k82 k82Var2, byte b) {
        this.k = b;
        this.l = k82Var;
        this.m = k82Var2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        k82 k82Var = this.m;
        k82 k82Var2 = this.l;
        switch (b) {
            case 0:
                k82Var2.A(obj);
                k82Var.A(obj);
                break;
            default:
                k82Var2.A(obj);
                k82Var.A(obj);
                break;
        }
        return nm6Var;
    }
}
