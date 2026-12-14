package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x20 implements l34 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ra6 l;

    public /* synthetic */ x20(ra6 ra6Var, byte b) {
        this.k = b;
        this.l = ra6Var;
    }

    @Override // com.aibrowser.runtime.l34
    public final long a() {
        byte b = this.k;
        ra6 ra6Var = this.l;
        switch (b) {
            case 0:
                return ra6Var.j(true).b;
            case 1:
                return ra6Var.q(true, true).b;
            default:
                return ra6Var.q(false, true).b;
        }
    }
}
