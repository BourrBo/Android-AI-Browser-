package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ds5 extends kc1 implements nk6 {
    public final zr5 l;
    public final s43 m;

    public ds5(zr5 zr5Var, s43 s43Var) {
        s43Var.getClass();
        this.l = zr5Var;
        this.m = s43Var;
    }

    @Override // com.aibrowser.runtime.kc1
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ds5 q0(x43 x43Var) {
        s43 s43Var = this.m;
        s43Var.getClass();
        return new ds5(this.l, s43Var);
    }

    @Override // com.aibrowser.runtime.nk6
    public final s43 B() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.nk6
    public final pn6 k0() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.zr5
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.m + ")] " + this.l;
    }

    @Override // com.aibrowser.runtime.zr5
    /* JADX INFO: renamed from: v0 */
    public final zr5 s0(boolean z) {
        pn6 pn6VarD = v98.d(this.l.s0(z), this.m.r0().s0(z));
        pn6VarD.getClass();
        return (zr5) pn6VarD;
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: w0 */
    public final zr5 u0(ui6 ui6Var) {
        ui6Var.getClass();
        pn6 pn6VarD = v98.d(this.l.u0(ui6Var), this.m);
        pn6VarD.getClass();
        return (zr5) pn6VarD;
    }

    @Override // com.aibrowser.runtime.kc1
    public final zr5 x0() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.kc1
    public final kc1 z0(zr5 zr5Var) {
        return new ds5(zr5Var, this.m);
    }
}
