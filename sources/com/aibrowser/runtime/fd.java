package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fd implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;

    public /* synthetic */ fd(int i, byte b) {
        this.k = b;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        boolean zL1;
        byte b = this.k;
        int i = this.l;
        w32 w32Var = (w32) obj;
        switch (b) {
            case 0:
                zL1 = w32Var.l1(i);
                break;
            case 1:
                zL1 = w32Var.l1(i);
                break;
            case 2:
                zL1 = w32Var.l1(i);
                break;
            case 3:
                zL1 = w32Var.l1(i);
                break;
            default:
                zL1 = w32Var.e1(i);
                break;
        }
        return Boolean.valueOf(zL1);
    }
}
