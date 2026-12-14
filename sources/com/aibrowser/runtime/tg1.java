package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tg1 extends uu4 implements zf1 {
    public final gw4 K;
    public final ev3 L;
    public final ri1 M;
    public final cr6 N;
    public final jg1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg1(f91 f91Var, su4 su4Var, wn wnVar, fq3 fq3Var, uf1 uf1Var, boolean z, cv3 cv3Var, int i, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, gw4 gw4Var, ev3 ev3Var, ri1 ri1Var, cr6 cr6Var, jg1 jg1Var) {
        super(f91Var, su4Var, wnVar, fq3Var, uf1Var, z, cv3Var, i, qw5.h, z2, z3, z6, z4, z5);
        f91Var.getClass();
        wnVar.getClass();
        fq3Var.getClass();
        uf1Var.getClass();
        cv3Var.getClass();
        if (i == 0) {
            throw null;
        }
        ev3Var.getClass();
        cr6Var.getClass();
        this.K = gw4Var;
        this.L = ev3Var;
        this.M = ri1Var;
        this.N = cr6Var;
        this.O = jg1Var;
    }

    @Override // com.aibrowser.runtime.mg1
    public final ri1 H() {
        return this.M;
    }

    @Override // com.aibrowser.runtime.mg1
    public final ev3 L() {
        return this.L;
    }

    @Override // com.aibrowser.runtime.mg1
    public final jg1 M() {
        return this.O;
    }

    @Override // com.aibrowser.runtime.uu4, com.aibrowser.runtime.km3
    public final boolean l() {
        return d02.G.d(this.K.n).booleanValue();
    }

    @Override // com.aibrowser.runtime.uu4
    public final uu4 v0(f91 f91Var, fq3 fq3Var, uf1 uf1Var, su4 su4Var, int i, cv3 cv3Var) {
        f91Var.getClass();
        fq3Var.getClass();
        uf1Var.getClass();
        if (i == 0) {
            throw null;
        }
        cv3Var.getClass();
        return new tg1(f91Var, su4Var, getAnnotations(), fq3Var, uf1Var, this.p, cv3Var, i, this.x, this.y, l(), this.B, this.z, this.K, this.L, this.M, this.N, this.O);
    }

    @Override // com.aibrowser.runtime.mg1
    public final d1 y() {
        return this.K;
    }
}
