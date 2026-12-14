package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t20 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ra6 l;

    public /* synthetic */ t20(ra6 ra6Var, byte b) {
        this.k = b;
        this.l = ra6Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ra6 ra6Var = this.l;
        switch (b) {
            case 0:
                return new ze(ra6Var, (byte) 4);
            case 1:
                nc6 nc6Var = (nc6) ra6Var.t.getValue();
                nc6 nc6Var2 = nc6.l;
                if (nc6Var == nc6Var2) {
                    nc6Var2 = nc6.k;
                }
                ra6Var.z(nc6Var2);
                return nm6Var;
            default:
                ra6Var.b();
                return nm6Var;
        }
    }
}
