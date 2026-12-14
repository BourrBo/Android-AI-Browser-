package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qa0 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ k36 l;
    public final /* synthetic */ wc0 m;

    public /* synthetic */ qa0(k36 k36Var, wc0 wc0Var, byte b) {
        this.k = b;
        this.l = k36Var;
        this.m = wc0Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        wc0 wc0Var = this.m;
        k36 k36Var = this.l;
        switch (b) {
            case 0:
                k36Var.d.A(wc0Var);
                break;
            case 1:
                k36Var.e.A(wc0Var);
                break;
            case 2:
                k36Var.c.A(wc0Var);
                break;
            default:
                k36Var.b.A(wc0Var);
                break;
        }
        return nm6Var;
    }
}
