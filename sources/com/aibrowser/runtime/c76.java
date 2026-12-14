package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class c76 extends ic1 implements ux0, n66 {
    public ve6 A;
    public k82 B;
    public k82 C;
    public k82 D;
    public vx5 E;
    public final pd1 F = zv5.b(new ne5(this, 6));
    public c15 G = c15.e;

    public c76(ve6 ve6Var, k82 k82Var, k82 k82Var2, k82 k82Var3) {
        this.A = ve6Var;
        this.B = k82Var;
        this.C = k82Var2;
        this.D = k82Var3;
    }

    @Override // com.aibrowser.runtime.n66
    public final c15 H(o53 o53Var) {
        if (!this.x) {
            return this.G;
        }
        c15 c15Var = (c15) this.D.A(o53Var);
        if (c15Var == null) {
            return this.G;
        }
        this.G = c15Var;
        return c15Var;
    }

    @Override // com.aibrowser.runtime.n66
    public final m66 T() {
        return (m66) this.F.getValue();
    }

    @Override // com.aibrowser.runtime.n66
    public final long U(o53 o53Var) {
        return H(o53Var).f();
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        ve6 ve6Var = this.A;
        ve6Var.b = se6.m;
        ve6Var.a = this;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        ve6 ve6Var = this.A;
        ve6Var.b = se6.l;
        ve6Var.a = null;
    }
}
