package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uo5 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ k82 l;
    public final /* synthetic */ ku3 m;

    public /* synthetic */ uo5(k82 k82Var, ku3 ku3Var, byte b) {
        this.k = b;
        this.l = k82Var;
        this.m = ku3Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ku3 ku3Var = this.m;
        k82 k82Var = this.l;
        switch (b) {
            case 0:
                k82Var.A((String) ku3Var.getValue());
                break;
            default:
                k82Var.A((cd0) ku3Var.getValue());
                break;
        }
        return nm6Var;
    }
}
