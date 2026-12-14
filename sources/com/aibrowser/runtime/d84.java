package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d84 extends ic1 {
    public hc1 A;

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        hc1 hc1Var = this.A;
        if (hc1Var == null || ((kq3) hc1Var).k.x) {
            hc1Var = null;
        } else {
            e1(hc1Var);
        }
        this.A = hc1Var;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        hc1 hc1Var = this.A;
        if (hc1Var != null) {
            f1(hc1Var);
        }
    }
}
