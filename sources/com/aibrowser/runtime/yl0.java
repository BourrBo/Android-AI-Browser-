package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yl0 extends zr5 implements em0 {
    public final zj6 l;
    public final bm0 m;
    public final boolean n;
    public final ui6 o;

    public yl0(zj6 zj6Var, bm0 bm0Var, boolean z, ui6 ui6Var) {
        zj6Var.getClass();
        ui6Var.getClass();
        this.l = zj6Var;
        this.m = bm0Var;
        this.n = z;
        this.o = ui6Var;
    }

    @Override // com.aibrowser.runtime.s43
    public final ui6 n0() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.s43
    public final zi6 o0() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.s43
    public final boolean p0() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.s43
    public final s43 q0(x43 x43Var) {
        return new yl0(this.l.d(x43Var), this.m, this.n, this.o);
    }

    @Override // com.aibrowser.runtime.zr5, com.aibrowser.runtime.pn6
    public final pn6 s0(boolean z) {
        if (z == this.n) {
            return this;
        }
        return new yl0(this.l, this.m, z, this.o);
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: t0 */
    public final pn6 q0(x43 x43Var) {
        return new yl0(this.l.d(x43Var), this.m, this.n, this.o);
    }

    @Override // com.aibrowser.runtime.zr5
    public final String toString() {
        StringBuilder sb = new StringBuilder("Captured(");
        sb.append(this.l);
        sb.append(')');
        sb.append(this.n ? "?" : "");
        return sb.toString();
    }

    @Override // com.aibrowser.runtime.zr5
    /* JADX INFO: renamed from: v0 */
    public final zr5 s0(boolean z) {
        if (z == this.n) {
            return this;
        }
        return new yl0(this.l, this.m, z, this.o);
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: w0 */
    public final zr5 u0(ui6 ui6Var) {
        ui6Var.getClass();
        return new yl0(this.l, this.m, this.n, ui6Var);
    }
}
