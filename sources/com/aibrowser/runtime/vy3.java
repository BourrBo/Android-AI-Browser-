package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vy3 extends zr5 implements em0 {
    public final tl0 l;
    public final wy3 m;
    public final pn6 n;
    public final ui6 o;
    public final boolean p;
    public final boolean q;

    /* JADX WARN: Illegal instructions before constructor call */
    public vy3(tl0 tl0Var, wy3 wy3Var, pn6 pn6Var, ui6 ui6Var, boolean z, int i) {
        if ((i & 8) != 0) {
            ui6.l.getClass();
            ui6Var = ui6.m;
        }
        this(tl0Var, wy3Var, pn6Var, ui6Var, (i & 16) != 0 ? false : z, false);
    }

    @Override // com.aibrowser.runtime.s43
    public final um3 J() {
        return xu1.a(su1.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // com.aibrowser.runtime.s43
    public final List m0() {
        return lq1.k;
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
        return this.p;
    }

    @Override // com.aibrowser.runtime.zr5, com.aibrowser.runtime.pn6
    public final pn6 s0(boolean z) {
        return new vy3(this.l, this.m, this.n, this.o, z, 32);
    }

    @Override // com.aibrowser.runtime.zr5
    /* JADX INFO: renamed from: v0 */
    public final zr5 s0(boolean z) {
        return new vy3(this.l, this.m, this.n, this.o, z, 32);
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: w0 */
    public final zr5 u0(ui6 ui6Var) {
        ui6Var.getClass();
        return new vy3(this.l, this.m, this.n, ui6Var, this.p, this.q);
    }

    @Override // com.aibrowser.runtime.pn6
    /* JADX INFO: renamed from: x0 */
    public final vy3 q0(x43 x43Var) {
        wy3 wy3Var = this.m;
        zj6 zj6VarD = wy3Var.k.d(x43Var);
        h2 h2Var = wy3Var.l != null ? new h2((byte) 21, wy3Var, x43Var, false) : null;
        wy3 wy3Var2 = wy3Var.m;
        if (wy3Var2 == null) {
            wy3Var2 = wy3Var;
        }
        wy3 wy3Var3 = new wy3(zj6VarD, h2Var, wy3Var2, wy3Var.n);
        pn6 pn6Var = this.n;
        return new vy3(this.l, wy3Var3, pn6Var != null ? pn6Var : null, this.o, this.p, 32);
    }

    public vy3(tl0 tl0Var, wy3 wy3Var, pn6 pn6Var, ui6 ui6Var, boolean z, boolean z2) {
        tl0Var.getClass();
        wy3Var.getClass();
        ui6Var.getClass();
        this.l = tl0Var;
        this.m = wy3Var;
        this.n = pn6Var;
        this.o = ui6Var;
        this.p = z;
        this.q = z2;
    }
}
