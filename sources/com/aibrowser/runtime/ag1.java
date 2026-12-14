package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ag1 extends qp0 implements zf1 {
    public final mv4 O;
    public final ev3 P;
    public final ri1 Q;
    public final cr6 R;
    public final jg1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag1(uq3 uq3Var, xz0 xz0Var, wn wnVar, boolean z, int i, mv4 mv4Var, ev3 ev3Var, ri1 ri1Var, cr6 cr6Var, jg1 jg1Var, qw5 qw5Var) {
        super(uq3Var, xz0Var, wnVar, z, i, qw5Var == null ? qw5.h : qw5Var);
        uq3Var.getClass();
        wnVar.getClass();
        if (i == 0) {
            throw null;
        }
        ev3Var.getClass();
        cr6Var.getClass();
        this.O = mv4Var;
        this.P = ev3Var;
        this.Q = ri1Var;
        this.R = cr6Var;
        this.S = jg1Var;
    }

    @Override // com.aibrowser.runtime.qp0
    /* JADX INFO: renamed from: C0 */
    public final /* bridge */ /* synthetic */ qp0 u0(int i, wn wnVar, f91 f91Var, e92 e92Var, cv3 cv3Var, qw5 qw5Var) {
        return J0(f91Var, e92Var, i, wnVar, qw5Var);
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.e92
    public final boolean F() {
        return false;
    }

    @Override // com.aibrowser.runtime.mg1
    public final ri1 H() {
        return this.Q;
    }

    public final ag1 J0(f91 f91Var, e92 e92Var, int i, wn wnVar, qw5 qw5Var) {
        f91Var.getClass();
        if (i == 0) {
            throw null;
        }
        wnVar.getClass();
        ag1 ag1Var = new ag1((uq3) f91Var, (xz0) e92Var, wnVar, this.N, i, this.O, this.P, this.Q, this.R, this.S, qw5Var);
        ag1Var.F = this.F;
        return ag1Var;
    }

    @Override // com.aibrowser.runtime.mg1
    public final ev3 L() {
        return this.P;
    }

    @Override // com.aibrowser.runtime.mg1
    public final jg1 M() {
        return this.S;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.e92
    public final boolean i() {
        return false;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.e92
    public final boolean j() {
        return false;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.km3
    public final boolean l() {
        return false;
    }

    @Override // com.aibrowser.runtime.qp0, com.aibrowser.runtime.g92
    public final /* bridge */ /* synthetic */ g92 u0(int i, wn wnVar, f91 f91Var, e92 e92Var, cv3 cv3Var, qw5 qw5Var) {
        return J0(f91Var, e92Var, i, wnVar, qw5Var);
    }

    @Override // com.aibrowser.runtime.mg1
    public final d1 y() {
        return this.O;
    }
}
