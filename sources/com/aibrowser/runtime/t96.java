package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t96 implements i76 {
    public final /* synthetic */ y96 a;

    public t96(y96 y96Var) {
        this.a = y96Var;
    }

    @Override // com.aibrowser.runtime.i76
    public final void a(long j, rk5 rk5Var) {
        qb6 qb6VarD;
        y96 y96Var = this.a;
        long jA = ll5.a(y96Var.j(true));
        uc3 uc3Var = y96Var.d;
        if (uc3Var == null || (qb6VarD = uc3Var.d()) == null) {
            return;
        }
        long jE = qb6VarD.e(jA);
        y96Var.o = jE;
        y96Var.p(new c34(jE));
        y96Var.q = 0L;
        y96Var.q(kd2.k);
        y96Var.u(false);
    }

    @Override // com.aibrowser.runtime.i76
    public final void b() {
        y96 y96Var = this.a;
        y96Var.q(null);
        y96Var.p(null);
    }

    @Override // com.aibrowser.runtime.i76
    public final void c() {
        y96 y96Var = this.a;
        y96Var.q(null);
        y96Var.p(null);
    }

    @Override // com.aibrowser.runtime.i76
    public final void e(long j) {
        qb6 qb6VarD;
        wd2 wd2Var;
        y96 y96Var = this.a;
        y96Var.q = c34.f(y96Var.q, j);
        uc3 uc3Var = y96Var.d;
        if (uc3Var == null || (qb6VarD = uc3Var.d()) == null) {
            return;
        }
        y96Var.p(new c34(c34.f(y96Var.o, y96Var.q)));
        k34 k34Var = y96Var.b;
        c34 c34VarG = y96Var.g();
        c34VarG.getClass();
        int iE = k34Var.e(qb6VarD.b(c34VarG.a, true));
        long jD = fo2.d(iE, iE);
        if (zb6.c(jD, y96Var.l().b)) {
            return;
        }
        uc3 uc3Var2 = y96Var.d;
        if ((uc3Var2 == null || ((Boolean) uc3Var2.q.getValue()).booleanValue()) && (wd2Var = y96Var.k) != null) {
            ((tn4) wd2Var).a(9);
        }
        y96Var.c.A(y96.b(y96Var.l().a, jD));
        y96Var.w = new zb6(jD);
    }

    @Override // com.aibrowser.runtime.i76
    public final void d() {
    }

    @Override // com.aibrowser.runtime.i76
    public final void onCancel() {
    }
}
