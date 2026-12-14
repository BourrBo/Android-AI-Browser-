package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends kc1 {
    public final zr5 l;
    public final zr5 m;

    public g(zr5 zr5Var, zr5 zr5Var2) {
        zr5Var.getClass();
        zr5Var2.getClass();
        this.l = zr5Var;
        this.m = zr5Var2;
    }

    @Override // com.aibrowser.runtime.zr5
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public final g s0(boolean z) {
        return new g(this.l.s0(z), this.m.s0(z));
    }

    @Override // com.aibrowser.runtime.kc1
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final g q0(x43 x43Var) {
        zr5 zr5Var = this.l;
        zr5Var.getClass();
        zr5 zr5Var2 = this.m;
        zr5Var2.getClass();
        return new g(zr5Var, zr5Var2);
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: w0 */
    public final zr5 u0(ui6 ui6Var) {
        ui6Var.getClass();
        return new g(this.l.u0(ui6Var), this.m);
    }

    @Override // com.aibrowser.runtime.kc1
    public final zr5 x0() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.kc1
    public final kc1 z0(zr5 zr5Var) {
        return new g(zr5Var, this.m);
    }
}
