package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kc implements ld3 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ kc(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.ld3
    public final void b(od3 od3Var, bd3 bd3Var) {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                nc ncVar = (nc) obj;
                if (bd3Var == bd3.ON_DESTROY) {
                    ncVar.b((o62) od3Var);
                }
                break;
            case 1:
                ct[] ctVarArr = (ct[]) obj;
                if (bd3Var == bd3.ON_PAUSE || bd3Var == bd3.ON_STOP || bd3Var == bd3.ON_DESTROY) {
                    for (ct ctVar : ctVarArr) {
                        ctVar.a();
                    }
                }
                break;
            case 2:
                uk ukVar = (uk) obj;
                int i = rc0.a[bd3Var.ordinal()];
                if (i == 4) {
                    ukVar.n(true);
                    break;
                } else if (i == 5) {
                    ukVar.n(false);
                    break;
                }
                break;
            case 3:
                mj4 mj4Var = (mj4) obj;
                if (bd3Var == bd3.ON_STOP) {
                    xy5 xy5Var = mj4Var.d;
                    Boolean bool = Boolean.FALSE;
                    xy5Var.getClass();
                    xy5Var.j(null, bool);
                }
                break;
            default:
                k0 k0Var = (k0) obj;
                if (bd3Var == bd3.ON_DESTROY) {
                    k0Var.f();
                }
                break;
        }
    }
}
