package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class w96 implements i76 {
    public zb6 b;
    public final /* synthetic */ y96 d;
    public boolean a = true;
    public rk5 c = lr0.J;

    public w96(y96 y96Var) {
        this.d = y96Var;
    }

    @Override // com.aibrowser.runtime.i76
    public final void a(long j, rk5 rk5Var) {
        long j2;
        qb6 qb6VarD;
        qb6 qb6VarD2;
        y96 y96Var = this.d;
        if (y96Var.i() && ((kd2) y96Var.r.getValue()) == null) {
            y96Var.q(kd2.m);
            y96Var.t = -1;
            this.a = true;
            this.c = rk5Var;
            y96Var.m();
            uc3 uc3Var = y96Var.d;
            if (uc3Var == null || (qb6VarD2 = uc3Var.d()) == null || !qb6VarD2.c(j)) {
                j2 = j;
                uc3 uc3Var2 = y96Var.d;
                if (uc3Var2 != null && (qb6VarD = uc3Var2.d()) != null) {
                    int iE = y96Var.b.e(qb6VarD.b(j2, true));
                    bb6 bb6VarB = y96.b(y96Var.l().a, fo2.d(iE, iE));
                    y96Var.e(false);
                    wd2 wd2Var = y96Var.k;
                    if (wd2Var != null) {
                        ((tn4) wd2Var).a(0);
                    }
                    y96Var.c.A(bb6VarB);
                    y96Var.w = new zb6(bb6VarB.b);
                }
                this.a = false;
            } else {
                if (y96Var.l().a.l.length() == 0) {
                    return;
                }
                y96Var.e(false);
                long jV = y96Var.v(bb6.a(y96Var.l(), null, zb6.b, 5), j, true, false, this.c, true, xd2.a(0));
                j2 = j;
                y96Var.p = new zb6(jV);
                this.b = new zb6(jV);
            }
            y96Var.r(md2.k);
            y96Var.o = j2;
            y96Var.p(new c34(j2));
            y96Var.q = 0L;
        }
    }

    @Override // com.aibrowser.runtime.i76
    public final void b() {
        f();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:24:0x009e  */
    @Override // com.aibrowser.runtime.i76
    public final void e(long j) {
        qb6 qb6VarD;
        zb6 zb6Var;
        int iB;
        long jV;
        y96 y96Var = this.d;
        if (!y96Var.i() || y96Var.l().a.l.length() == 0) {
            return;
        }
        y96Var.q = c34.f(y96Var.q, j);
        uc3 uc3Var = y96Var.d;
        if (uc3Var != null && (qb6VarD = uc3Var.d()) != null) {
            y96Var.p(new c34(c34.f(y96Var.o, y96Var.q)));
            if (y96Var.p == null) {
                c34 c34VarG = y96Var.g();
                c34VarG.getClass();
                if (qb6VarD.c(c34VarG.a)) {
                    zb6Var = y96Var.p;
                    if (zb6Var != null) {
                        iB = (int) (zb6Var.a >> 32);
                    } else {
                        iB = qb6VarD.b(y96Var.o, false);
                    }
                    c34 c34VarG2 = y96Var.g();
                    c34VarG2.getClass();
                    int iB2 = qb6VarD.b(c34VarG2.a, false);
                    if (y96Var.p != null && iB == iB2) {
                        return;
                    }
                    bb6 bb6VarL = y96Var.l();
                    c34 c34VarG3 = y96Var.g();
                    c34VarG3.getClass();
                    jV = y96Var.v(bb6VarL, c34VarG3.a, false, false, this.c, true, xd2.a(9));
                } else {
                    int iE = y96Var.b.e(qb6VarD.b(y96Var.o, true));
                    k34 k34Var = y96Var.b;
                    c34 c34VarG4 = y96Var.g();
                    c34VarG4.getClass();
                    rk5 rk5Var = iE == k34Var.e(qb6VarD.b(c34VarG4.a, true)) ? lr0.J : lr0.L;
                    bb6 bb6VarL2 = y96Var.l();
                    c34 c34VarG5 = y96Var.g();
                    c34VarG5.getClass();
                    jV = y96Var.v(bb6VarL2, c34VarG5.a, false, false, rk5Var, true, xd2.a(9));
                }
            } else {
                zb6Var = y96Var.p;
                if (zb6Var != null) {
                    iB = (int) (zb6Var.a >> 32);
                } else {
                    iB = qb6VarD.b(y96Var.o, false);
                }
                c34 c34VarG6 = y96Var.g();
                c34VarG6.getClass();
                int iB3 = qb6VarD.b(c34VarG6.a, false);
                if (y96Var.p != null) {
                }
                bb6 bb6VarL3 = y96Var.l();
                c34 c34VarG7 = y96Var.g();
                c34VarG7.getClass();
                jV = y96Var.v(bb6VarL3, c34VarG7.a, false, false, this.c, true, xd2.a(9));
            }
            this.b = new zb6(jV);
            if (!zb6.b(jV, y96Var.p)) {
                this.a = false;
            }
        }
        y96Var.u(false);
    }

    public final void f() {
        y96 y96Var = this.d;
        y96Var.q(null);
        y96Var.p(null);
        this.c = lr0.J;
        y96Var.u(true);
        zb6 zb6Var = this.b;
        boolean zD = zb6.d(zb6Var != null ? zb6Var.a : y96Var.l().b);
        y96Var.r(zD ? md2.m : md2.l);
        uc3 uc3Var = y96Var.d;
        if (uc3Var != null) {
            uc3Var.m.setValue(Boolean.valueOf(!zD && t68.d(y96Var, true)));
        }
        uc3 uc3Var2 = y96Var.d;
        if (uc3Var2 != null) {
            uc3Var2.n.setValue(Boolean.valueOf(!zD && t68.d(y96Var, false)));
        }
        uc3 uc3Var3 = y96Var.d;
        if (uc3Var3 != null) {
            uc3Var3.o.setValue(Boolean.valueOf(zD && t68.d(y96Var, true)));
        }
        if (this.a) {
            y96Var.n(y96Var.p);
        }
        y96Var.p = null;
    }

    @Override // com.aibrowser.runtime.i76
    public final void onCancel() {
        f();
    }

    @Override // com.aibrowser.runtime.i76
    public final void c() {
    }

    @Override // com.aibrowser.runtime.i76
    public final void d() {
    }
}
