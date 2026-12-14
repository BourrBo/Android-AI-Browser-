package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ud2 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ k15 l;
    public final /* synthetic */ k15 m;

    public /* synthetic */ ud2(k15 k15Var, k15 k15Var2, byte b) {
        this.k = b;
        this.l = k15Var;
        this.m = k15Var2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        k15 k15Var = this.m;
        k15 k15Var2 = this.l;
        kl3 kl3Var = (kl3) obj;
        switch (b) {
            case 0:
                if (k15Var2.k == -1) {
                    k15Var2.k = ((nl3) kl3Var).b().k;
                }
                k15Var.k = ((nl3) kl3Var).b().l + 1;
                break;
            default:
                if (k15Var2.k == -1) {
                    k15Var2.k = ((nl3) kl3Var).b().k;
                }
                k15Var.k = ((nl3) kl3Var).b().l + 1;
                break;
        }
        return "";
    }
}
