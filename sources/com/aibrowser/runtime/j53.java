package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class j53 implements w35, x21 {
    public final u21 k;
    public final o82 l;
    public final e11 m;
    public vx5 n;

    public j53(u21 u21Var, o82 o82Var) {
        this.k = u21Var;
        this.l = o82Var;
        this.m = qp2.j(u21Var.T(this));
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 J(t21 t21Var) {
        return t60.H(this, t21Var);
    }

    @Override // com.aibrowser.runtime.u21
    public final Object S(o82 o82Var, Object obj) {
        return o82Var.invoke(obj, this);
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 T(u21 u21Var) {
        return t60.L(this, u21Var);
    }

    @Override // com.aibrowser.runtime.u21
    public final s21 b0(t21 t21Var) {
        return t60.z(this, t21Var);
    }

    @Override // com.aibrowser.runtime.w35
    public final void c() {
        vx5 vx5Var = this.n;
        if (vx5Var != null) {
            vx5Var.u(new jc3());
        }
        this.n = null;
    }

    @Override // com.aibrowser.runtime.x21
    public final void d(u21 u21Var, Throwable th) throws Throwable {
        rx0 rx0Var = (rx0) u21Var.b0(rx0.l);
        if (rx0Var != null) {
            jd8.b(th, new f8(rx0Var, this, (byte) 20));
        }
        x21 x21Var = (x21) this.k.b0(es3.m);
        if (x21Var == null) {
            throw th;
        }
        x21Var.d(u21Var, th);
    }

    @Override // com.aibrowser.runtime.w35
    public final void e() {
        vx5 vx5Var = this.n;
        if (vx5Var != null) {
            vx5Var.u(new jc3());
        }
        this.n = null;
    }

    @Override // com.aibrowser.runtime.w35
    public final void f() {
        vx5 vx5Var = this.n;
        if (vx5Var != null) {
            vx5Var.a(lh8.a("Old job was still running!", null));
        }
        this.n = qp2.U(this.m, null, null, this.l, 3);
    }

    @Override // com.aibrowser.runtime.s21
    public final t21 getKey() {
        return es3.m;
    }
}
