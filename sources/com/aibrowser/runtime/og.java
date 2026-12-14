package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class og implements oo4 {
    public lc3 a;
    public vx5 b;
    public vc3 c;
    public lq5 d;

    @Override // com.aibrowser.runtime.oo4
    public final void a(bb6 bb6Var, bb6 bb6Var2) {
        vc3 vc3Var = this.c;
        if (vc3Var != null) {
            vc3Var.c(bb6Var, bb6Var2);
        }
    }

    @Override // com.aibrowser.runtime.oo4
    public final void b() {
        j(null);
    }

    @Override // com.aibrowser.runtime.oo4
    public final void c(bb6 bb6Var, k34 k34Var, pb6 pb6Var, f86 f86Var, c15 c15Var, c15 c15Var2) {
        vc3 vc3Var = this.c;
        if (vc3Var != null) {
            vc3Var.d(bb6Var, k34Var, pb6Var, c15Var, c15Var2);
        }
    }

    @Override // com.aibrowser.runtime.oo4
    public final void d(c15 c15Var) {
        vc3 vc3Var = this.c;
        if (vc3Var != null) {
            vc3Var.b(c15Var);
        }
    }

    @Override // com.aibrowser.runtime.oo4
    public final void e() {
        iw5 iw5Var;
        lc3 lc3Var = this.a;
        if (lc3Var == null || (iw5Var = (iw5) t60.s(lc3Var, ay0.q)) == null) {
            return;
        }
        ((mc1) iw5Var).b();
    }

    @Override // com.aibrowser.runtime.oo4
    public final void f() throws Throwable {
        vx5 vx5Var = this.b;
        if (vx5Var != null) {
            vx5Var.a(null);
        }
        this.b = null;
        hu3 hu3VarI = i();
        if (hu3VarI != null) {
            ((lq5) hu3VarI).x();
        }
    }

    @Override // com.aibrowser.runtime.oo4
    public final void g(bb6 bb6Var, rj2 rj2Var, vq5 vq5Var, x11 x11Var) {
        j(new kg(bb6Var, this, rj2Var, vq5Var, x11Var, (byte) 0));
    }

    @Override // com.aibrowser.runtime.oo4
    public final void h() {
        iw5 iw5Var;
        lc3 lc3Var = this.a;
        if (lc3Var == null || (iw5Var = (iw5) t60.s(lc3Var, ay0.q)) == null) {
            return;
        }
        ((mc1) iw5Var).a();
    }

    public final hu3 i() {
        lq5 lq5Var = this.d;
        if (lq5Var != null) {
            return lq5Var;
        }
        if (!v06.a) {
            return null;
        }
        lq5 lq5VarH = y75.h(2, kd0.m);
        this.d = lq5VarH;
        return lq5VarH;
    }

    public final void j(kg kgVar) {
        lc3 lc3Var = this.a;
        if (lc3Var == null) {
            return;
        }
        vx5 vx5VarU = null;
        j7 j7Var = new j7(kgVar, this, lc3Var, null, (byte) 1);
        if (lc3Var.x) {
            vx5VarU = qp2.U(lc3Var.S0(), null, g31.n, new r12(lc3Var, j7Var, null, (byte) 2), 1);
        }
        this.b = vx5VarU;
    }

    public final void k(lc3 lc3Var) {
        lc3 lc3Var2 = this.a;
        if (lc3Var2 != lc3Var) {
            ul2.c("Expected textInputModifierNode to be " + lc3Var + " but was " + lc3Var2);
        }
        this.a = null;
    }
}
