package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lc1 extends kc1 {
    public final zr5 l;

    public lc1(zr5 zr5Var) {
        this.l = zr5Var;
    }

    @Override // com.aibrowser.runtime.zr5
    /* JADX INFO: renamed from: v0 */
    public final zr5 s0(boolean z) {
        return z == p0() ? this : this.l.s0(z).u0(n0());
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public final zr5 u0(ui6 ui6Var) {
        ui6Var.getClass();
        return ui6Var != n0() ? new cs5(this, ui6Var) : this;
    }

    @Override // com.aibrowser.runtime.kc1
    public final zr5 x0() {
        return this.l;
    }
}
