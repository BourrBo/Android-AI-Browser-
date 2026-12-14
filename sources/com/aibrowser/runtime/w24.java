package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w24 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ k82 l;
    public final /* synthetic */ l24 m;

    public /* synthetic */ w24(k82 k82Var, l24 l24Var, byte b) {
        this.k = b;
        this.l = k82Var;
        this.m = l24Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        l24 l24Var = this.m;
        k82 k82Var = this.l;
        switch (b) {
            case 0:
                k82Var.A(l24Var.a);
                break;
            case 1:
                k82Var.A(l24Var.b);
                break;
            default:
                k82Var.A(l24Var.a);
                break;
        }
        return nm6Var;
    }
}
