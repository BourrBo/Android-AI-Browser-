package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class o00 extends kq3 {
    public hd6 y;
    public final /* synthetic */ p00 z;

    public o00(p00 p00Var) {
        this.z = p00Var;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        p00 p00Var = this.z;
        p00Var.k = this;
        if (p00Var.l != null) {
            this.y = ys8.a(this, new v(this, p00Var, (byte) 10));
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        p00 p00Var = this.z;
        if (p00Var.k == this) {
            p00Var.k = null;
        }
        hd6 hd6Var = this.y;
        if (hd6Var != null) {
            hd6Var.b();
        }
        this.y = null;
    }
}
