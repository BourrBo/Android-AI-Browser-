package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o02 extends k02 implements nk6 {
    public final k02 n;
    public final s43 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o02(k02 k02Var, s43 s43Var) {
        super(k02Var.l, k02Var.m);
        s43Var.getClass();
        this.n = k02Var;
        this.o = s43Var;
    }

    @Override // com.aibrowser.runtime.nk6
    public final s43 B() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.nk6
    public final pn6 k0() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.s43
    public final s43 q0(x43 x43Var) {
        s43 s43Var = this.o;
        s43Var.getClass();
        return new o02(this.n, s43Var);
    }

    @Override // com.aibrowser.runtime.pn6
    public final pn6 s0(boolean z) {
        return v98.d(this.n.s0(z), this.o.r0().s0(z));
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: t0 */
    public final pn6 q0(x43 x43Var) {
        s43 s43Var = this.o;
        s43Var.getClass();
        return new o02(this.n, s43Var);
    }

    @Override // com.aibrowser.runtime.k02
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.o + ")] " + this.n;
    }

    @Override // com.aibrowser.runtime.pn6
    public final pn6 u0(ui6 ui6Var) {
        ui6Var.getClass();
        return v98.d(this.n.u0(ui6Var), this.o);
    }

    @Override // com.aibrowser.runtime.k02
    public final zr5 v0() {
        return this.n.v0();
    }

    @Override // com.aibrowser.runtime.k02
    public final String w0(mf1 mf1Var, mf1 mf1Var2) {
        return mf1Var2.a.r() ? mf1Var.P(this.o) : this.n.w0(mf1Var, mf1Var2);
    }
}
