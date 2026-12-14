package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wk5 implements o82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ cm5 l;
    public final /* synthetic */ mv0 m;
    public final /* synthetic */ rl5 n;

    public /* synthetic */ wk5(rl5 rl5Var, cm5 cm5Var, mv0 mv0Var) {
        this.n = rl5Var;
        this.l = cm5Var;
        this.m = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        rl5 rl5Var = this.n;
        mv0 mv0Var = this.m;
        cm5 cm5Var = this.l;
        z92 z92Var = (z92) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    ds3.e(rl5Var, ds3.e0(201187952, new wk5(cm5Var, mv0Var, rl5Var), z92Var), z92Var, 48);
                }
                break;
            default:
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    b91.f(dm5.a.a(cm5Var), ds3.e0(1199015344, new qt0(mv0Var, rl5Var), z92Var), z92Var, 56);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ wk5(cm5 cm5Var, mv0 mv0Var, rl5 rl5Var) {
        this.l = cm5Var;
        this.m = mv0Var;
        this.n = rl5Var;
    }
}
