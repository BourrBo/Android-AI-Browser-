package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ug1 extends ur5 implements zf1 {
    public final zv4 N;
    public final ev3 O;
    public final ri1 P;
    public final cr6 Q;
    public final jg1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug1(f91 f91Var, ur5 ur5Var, wn wnVar, cv3 cv3Var, int i, zv4 zv4Var, ev3 ev3Var, ri1 ri1Var, cr6 cr6Var, jg1 jg1Var, qw5 qw5Var) {
        super(f91Var, ur5Var, wnVar, cv3Var, i, qw5Var == null ? qw5.h : qw5Var);
        f91Var.getClass();
        wnVar.getClass();
        if (i == 0) {
            throw null;
        }
        ev3Var.getClass();
        cr6Var.getClass();
        this.N = zv4Var;
        this.O = ev3Var;
        this.P = ri1Var;
        this.Q = cr6Var;
        this.R = jg1Var;
    }

    @Override // com.aibrowser.runtime.mg1
    public final ri1 H() {
        return this.P;
    }

    @Override // com.aibrowser.runtime.mg1
    public final ev3 L() {
        return this.O;
    }

    @Override // com.aibrowser.runtime.mg1
    public final jg1 M() {
        return this.R;
    }

    @Override // com.aibrowser.runtime.ur5, com.aibrowser.runtime.g92
    public final g92 u0(int i, wn wnVar, f91 f91Var, e92 e92Var, cv3 cv3Var, qw5 qw5Var) {
        cv3 cv3Var2;
        f91Var.getClass();
        if (i == 0) {
            throw null;
        }
        wnVar.getClass();
        ur5 ur5Var = (ur5) e92Var;
        if (cv3Var == null) {
            cv3 name = getName();
            name.getClass();
            cv3Var2 = name;
        } else {
            cv3Var2 = cv3Var;
        }
        ug1 ug1Var = new ug1(f91Var, ur5Var, wnVar, cv3Var2, i, this.N, this.O, this.P, this.Q, this.R, qw5Var);
        ug1Var.F = this.F;
        return ug1Var;
    }

    @Override // com.aibrowser.runtime.mg1
    public final d1 y() {
        return this.N;
    }
}
