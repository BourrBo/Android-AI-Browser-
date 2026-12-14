package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class b63 extends qz3 {
    public static final zg n0;
    public z53 l0;
    public a63 m0;

    static {
        zg zgVarK = pj6.K();
        int i = ps0.h;
        zgVarK.g(ps0.e);
        zgVarK.m(1.0f);
        zgVarK.n(1);
        n0 = zgVarK;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b63(i63 i63Var, z53 z53Var) {
        super(i63Var);
        this.l0 = z53Var;
        this.m0 = i63Var.r != null ? new a63(this) : null;
        if ((((kq3) z53Var).k.m & 512) == 0) {
            return;
        }
        zu3.c();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B1(z53 z53Var) {
        if (z53Var.equals(this.l0) || (((kq3) z53Var).k.m & 512) == 0) {
            this.l0 = z53Var;
        } else {
            zu3.c();
        }
    }

    @Override // com.aibrowser.runtime.vl3
    public final um4 F(long j) {
        k0(j);
        z53 z53Var = this.l0;
        qz3 qz3Var = this.F;
        qz3Var.getClass();
        s1(z53Var.e(this, qz3Var, j));
        j1();
        return this;
    }

    @Override // com.aibrowser.runtime.qz3
    public final void T0() {
        if (this.m0 == null) {
            this.m0 = new a63(this);
        }
    }

    @Override // com.aibrowser.runtime.vl3
    public final int V(int i) {
        z53 z53Var = this.l0;
        qz3 qz3Var = this.F;
        qz3Var.getClass();
        return z53Var.p(this, qz3Var, i);
    }

    @Override // com.aibrowser.runtime.qz3
    public final ij3 W0() {
        return this.m0;
    }

    @Override // com.aibrowser.runtime.qz3
    public final kq3 Y0() {
        return ((kq3) this.l0).k;
    }

    @Override // com.aibrowser.runtime.vl3
    public final int b(int i) {
        z53 z53Var = this.l0;
        qz3 qz3Var = this.F;
        qz3Var.getClass();
        return z53Var.I0(this, qz3Var, i);
    }

    @Override // com.aibrowser.runtime.um4
    public final void h0(long j, float f, k82 k82Var) {
        p1(j, f, k82Var);
        if (this.x) {
            return;
        }
        k1();
        qz3 qz3Var = this.F;
        qz3Var.getClass();
        boolean z = qz3Var.y;
        qz3Var.y = this.y;
        A0().d();
        qz3Var.y = z;
    }

    @Override // com.aibrowser.runtime.qz3
    public final void o1(pl0 pl0Var, sc2 sc2Var) {
        qz3 qz3Var;
        qz3 qz3Var2 = this.F;
        qz3Var2.getClass();
        qz3Var2.R0(pl0Var, sc2Var);
        if (!((sd) l63.a(this.E)).getShowLayoutBounds() || (qz3Var = this.F) == null) {
            return;
        }
        if (eo2.a(this.m, qz3Var.m) && vn2.a(qz3Var.P, 0L)) {
            return;
        }
        long j = this.m;
        pl0Var.i(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, n0);
    }

    @Override // com.aibrowser.runtime.gj3
    public final int p0(cb cbVar) {
        a63 a63Var = this.m0;
        return a63Var != null ? a63Var.N0(cbVar) : fp8.b(this, cbVar);
    }

    @Override // com.aibrowser.runtime.vl3
    public final int q(int i) {
        z53 z53Var = this.l0;
        qz3 qz3Var = this.F;
        qz3Var.getClass();
        return z53Var.F0(this, qz3Var, i);
    }

    @Override // com.aibrowser.runtime.vl3
    public final int w(int i) {
        z53 z53Var = this.l0;
        qz3 qz3Var = this.F;
        qz3Var.getClass();
        return z53Var.M0(this, qz3Var, i);
    }
}
