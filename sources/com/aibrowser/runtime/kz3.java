package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kz3 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ tt3 l;

    public /* synthetic */ kz3(tt3 tt3Var, byte b) {
        this.k = b;
        this.l = tt3Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        tt3 tt3Var = this.l;
        switch (b) {
            case 0:
                tt3Var.a((jq3) obj);
                return Boolean.TRUE;
            default:
                return obj == tt3Var ? "(this)" : String.valueOf(obj);
        }
    }
}
