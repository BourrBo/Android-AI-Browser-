package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tr3 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ rd0 l;

    public /* synthetic */ tr3(rd0 rd0Var, byte b) {
        this.k = b;
        this.l = rd0Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        rd0 rd0Var = this.l;
        switch (b) {
            case 0:
                return (ur3) rn0.a(rd0Var.f());
            default:
                return (nf6) rn0.a(rd0Var.f());
        }
    }
}
