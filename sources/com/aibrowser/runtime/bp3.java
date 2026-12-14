package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bp3 implements k82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ um4 l;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;

    public /* synthetic */ bp3(int i, um4 um4Var, int i2) {
        this.m = i;
        this.l = um4Var;
        this.n = i2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.n;
        int i2 = this.m;
        um4 um4Var = this.l;
        tm4 tm4Var = (tm4) obj;
        switch (b) {
            case 0:
                tm4.f(tm4Var, um4Var, rl3.U((i2 - um4Var.k) / 2.0f), rl3.U((i - um4Var.l) / 2.0f));
                break;
            default:
                tm4.f(tm4Var, um4Var, i2, i);
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ bp3(um4 um4Var, int i, int i2) {
        this.l = um4Var;
        this.m = i;
        this.n = i2;
    }
}
