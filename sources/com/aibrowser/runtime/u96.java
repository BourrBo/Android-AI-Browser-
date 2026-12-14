package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u96 implements i76 {
    public final /* synthetic */ y96 a;
    public final /* synthetic */ boolean b;

    public u96(y96 y96Var, boolean z) {
        this.a = y96Var;
        this.b = z;
    }

    @Override // com.aibrowser.runtime.i76
    public final void b() {
        y96 y96Var = this.a;
        y96Var.q(null);
        y96Var.p(null);
        y96Var.u(true);
    }

    @Override // com.aibrowser.runtime.i76
    public final void c() {
        y96 y96Var = this.a;
        y96Var.q(null);
        y96Var.p(null);
        y96Var.u(true);
    }

    @Override // com.aibrowser.runtime.i76
    public final void d() {
        qb6 qb6VarD;
        boolean z = this.b;
        kd2 kd2Var = z ? kd2.l : kd2.m;
        y96 y96Var = this.a;
        y96Var.q(kd2Var);
        long jA = ll5.a(y96Var.j(z));
        uc3 uc3Var = y96Var.d;
        if (uc3Var == null || (qb6VarD = uc3Var.d()) == null) {
            return;
        }
        long jE = qb6VarD.e(jA);
        y96Var.o = jE;
        y96Var.p(new c34(jE));
        y96Var.q = 0L;
        y96Var.t = -1;
        uc3 uc3Var2 = y96Var.d;
        if (uc3Var2 != null) {
            uc3Var2.q.setValue(Boolean.TRUE);
        }
        y96Var.u(false);
    }

    @Override // com.aibrowser.runtime.i76
    public final void e(long j) {
        y96 y96Var = this.a;
        long jF = c34.f(y96Var.q, j);
        y96Var.q = jF;
        y96Var.p(new c34(c34.f(y96Var.o, jF)));
        bb6 bb6VarL = y96Var.l();
        c34 c34VarG = y96Var.g();
        c34VarG.getClass();
        y96Var.v(bb6VarL, c34VarG.a, false, this.b, lr0.N, true, new xd2(9));
        y96Var.u(false);
    }

    @Override // com.aibrowser.runtime.i76
    public final void onCancel() {
    }

    @Override // com.aibrowser.runtime.i76
    public final void a(long j, rk5 rk5Var) {
    }
}
