package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tm1 extends jm1 {
    public eh0 T;
    public boolean U;
    public p82 V;
    public p82 W;

    @Override // com.aibrowser.runtime.jm1
    public final Object i1(j7 j7Var, im1 im1Var) {
        c74 c74Var = this.A;
        nm6 nm6Var = nm6.a;
        if (c74Var != null) {
            eh0 eh0Var = this.T;
            j7 j7Var2 = new j7(j7Var, this, c74Var, null, (byte) 5);
            Object objA = ((ac) eh0Var.m).a(qu3.l, new yb(eh0Var, j7Var2, null), im1Var);
            e31 e31Var = e31.k;
            if (objA != e31Var) {
                objA = nm6Var;
            }
            if (objA == e31Var) {
                return objA;
            }
        }
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.jm1
    public final void n1(long j) {
        if (!this.x || qp2.o(this.V, sm1.a)) {
            return;
        }
        qp2.U(S0(), null, g31.n, new hs(this, j, null), 1);
    }

    @Override // com.aibrowser.runtime.jm1
    public final void o1(ql1 ql1Var) {
        c74 c74Var;
        if (!this.x || qp2.o(this.W, sm1.b) || (c74Var = this.A) == null) {
            return;
        }
        qp2.U(S0(), null, g31.n, new j7(this, ql1Var, c74Var, null, (byte) 6), 1);
    }

    @Override // com.aibrowser.runtime.jm1
    public final boolean w1() {
        return this.U;
    }
}
