package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fe5 implements k82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ um4 l;
    public final /* synthetic */ int m;
    public final /* synthetic */ Object n;

    public /* synthetic */ fe5(he5 he5Var, int i, um4 um4Var) {
        this.n = he5Var;
        this.m = i;
        this.l = um4Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.m;
        um4 um4Var = this.l;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                he5 he5Var = (he5) obj2;
                tm4 tm4Var = (tm4) obj;
                int iG = he5Var.y.a.g();
                if (iG < 0) {
                    iG = 0;
                }
                if (iG <= i) {
                    i = iG;
                }
                int i2 = -i;
                boolean z = he5Var.z;
                int i3 = z ? 0 : i2;
                if (!z) {
                    i2 = 0;
                }
                tm4Var.k = true;
                tm4.k(tm4Var, um4Var, i3, i2);
                tm4Var.k = false;
                break;
            default:
                lr6 lr6Var = (lr6) obj2;
                tm4 tm4Var2 = (tm4) obj;
                int i4 = lr6Var.l;
                p96 p96Var = lr6Var.k;
                yf6 yf6Var = lr6Var.m;
                qb6 qb6Var = (qb6) lr6Var.n.a();
                p96Var.a(c74.k, qu2.t(tm4Var2, i4, yf6Var, qb6Var != null ? qb6Var.a : null, false, um4Var.k), i, um4Var.l);
                tm4.i(tm4Var2, um4Var, 0, Math.round(-p96Var.a.g()));
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ fe5(lr6 lr6Var, um4 um4Var, int i) {
        this.n = lr6Var;
        this.l = um4Var;
        this.m = i;
    }
}
