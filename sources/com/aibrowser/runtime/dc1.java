package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dc1 extends kc1 implements h41, ec1 {
    public final zr5 l;
    public final boolean m;

    public dc1(zr5 zr5Var, boolean z) {
        this.l = zr5Var;
        this.m = z;
    }

    @Override // com.aibrowser.runtime.h41
    public final pn6 R(s43 s43Var) {
        s43Var.getClass();
        return kw7.b(s43Var.r0(), this.m);
    }

    @Override // com.aibrowser.runtime.h41
    public final boolean f0() {
        zr5 zr5Var = this.l;
        zr5Var.o0();
        return zr5Var.o0().A() instanceof tj6;
    }

    @Override // com.aibrowser.runtime.kc1, com.aibrowser.runtime.s43
    public final boolean p0() {
        return false;
    }

    @Override // com.aibrowser.runtime.zr5
    public final String toString() {
        return this.l + " & Any";
    }

    @Override // com.aibrowser.runtime.zr5
    /* JADX INFO: renamed from: v0 */
    public final zr5 s0(boolean z) {
        return z ? this.l.s0(z) : this;
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: w0 */
    public final zr5 u0(ui6 ui6Var) {
        ui6Var.getClass();
        return new dc1(this.l.u0(ui6Var), this.m);
    }

    @Override // com.aibrowser.runtime.kc1
    public final zr5 x0() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.kc1
    public final kc1 z0(zr5 zr5Var) {
        return new dc1(zr5Var, this.m);
    }
}
