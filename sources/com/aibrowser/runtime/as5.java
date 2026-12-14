package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class as5 extends zr5 {
    public final zi6 l;
    public final List m;
    public final boolean n;
    public final um3 o;
    public final k82 p;

    public as5(zi6 zi6Var, List list, boolean z, um3 um3Var, k82 k82Var) {
        zi6Var.getClass();
        list.getClass();
        um3Var.getClass();
        this.l = zi6Var;
        this.m = list;
        this.n = z;
        this.o = um3Var;
        this.p = k82Var;
        if (!(um3Var instanceof ru1) || (um3Var instanceof ld6)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + um3Var + '\n' + zi6Var);
    }

    @Override // com.aibrowser.runtime.s43
    public final um3 J() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.s43
    public final List m0() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.s43
    public final ui6 n0() {
        ui6.l.getClass();
        return ui6.m;
    }

    @Override // com.aibrowser.runtime.s43
    public final zi6 o0() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.s43
    public final boolean p0() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.s43
    public final s43 q0(x43 x43Var) {
        zr5 zr5Var = (zr5) this.p.A(x43Var);
        return zr5Var == null ? this : zr5Var;
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: t0 */
    public final pn6 q0(x43 x43Var) {
        zr5 zr5Var = (zr5) this.p.A(x43Var);
        return zr5Var == null ? this : zr5Var;
    }

    @Override // com.aibrowser.runtime.zr5, com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: v0 */
    public final zr5 s0(boolean z) {
        if (z == this.n) {
            return this;
        }
        return z ? new p04(this, (byte) 1) : new p04(this, (byte) 0);
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: w0 */
    public final zr5 u0(ui6 ui6Var) {
        ui6Var.getClass();
        return ui6Var.isEmpty() ? this : new cs5(this, ui6Var);
    }
}
