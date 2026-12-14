package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j12 implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ bu4 l;

    public /* synthetic */ j12(bu4 bu4Var, byte b) {
        this.k = b;
        this.l = bu4Var;
    }

    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        bu4 bu4Var = this.l;
        switch (b) {
            case 0:
                bu4Var.setValue(obj);
                break;
            default:
                bu4Var.setValue(obj);
                break;
        }
        return nm6Var;
    }
}
