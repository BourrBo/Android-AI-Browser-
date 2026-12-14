package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g33 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ tj0 l;

    public /* synthetic */ g33(tj0 tj0Var, byte b) {
        this.k = b;
        this.l = tj0Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        tj0 tj0Var = this.l;
        switch (b) {
            case 0:
                tj0Var.cancel();
                break;
            case 1:
                tj0Var.cancel();
                break;
            default:
                tj0Var.cancel();
                break;
        }
        return nm6Var;
    }
}
