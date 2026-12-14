package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ma6 implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ra6 l;

    public /* synthetic */ ma6(ra6 ra6Var, byte b) {
        this.k = b;
        this.l = ra6Var;
    }

    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        vx5 vx5Var;
        byte b = this.k;
        ra6 ra6Var = this.l;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                ra6Var.y(false);
                ra6Var.z(nc6.k);
                break;
            default:
                if (((c15) obj) == null) {
                    c76 c76Var = ra6Var.e.a;
                    if (c76Var != null && (vx5Var = c76Var.E) != null) {
                        vx5Var.a(null);
                        c76Var.E = null;
                    }
                } else {
                    ra6Var.e.a();
                }
                break;
        }
        return nm6Var;
    }
}
