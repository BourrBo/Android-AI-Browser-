package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ha6 implements sr3 {
    public final m73 a;
    public int b = -1;
    public long c = 9205357640488583168L;
    public boolean d = true;
    public final /* synthetic */ ra6 e;

    public ha6(ra6 ra6Var, m73 m73Var) {
        this.e = ra6Var;
        this.a = m73Var;
    }

    @Override // com.aibrowser.runtime.sr3
    public final boolean a(long j) {
        return true;
    }

    @Override // com.aibrowser.runtime.sr3
    public final boolean b(long j, rk5 rk5Var, int i) {
        ra6 ra6Var = this.e;
        pb6 pb6VarC = ra6Var.b.c();
        if (!ra6Var.j || pb6VarC == null || ra6Var.a.d().m.length() == 0) {
            return false;
        }
        this.d = i >= 2;
        ra6Var.r.setValue(ga6.m);
        this.a.a();
        ra6Var.w = -1;
        this.b = -1;
        this.c = j;
        this.b = (int) (f(j, rk5Var, pb6VarC, true) >> 32);
        return true;
    }

    @Override // com.aibrowser.runtime.sr3
    public final void c() {
        ga6 ga6Var = ga6.k;
        ra6 ra6Var = this.e;
        ra6Var.r.setValue(ga6Var);
        if (this.d) {
            ra6Var.t();
        }
    }

    @Override // com.aibrowser.runtime.sr3
    public final boolean d(long j, rk5 rk5Var) {
        ra6 ra6Var = this.e;
        rb6 rb6Var = ra6Var.b;
        bg6 bg6Var = ra6Var.a;
        pb6 pb6VarC = rb6Var.c();
        if (!ra6Var.j || pb6VarC == null || bg6Var.d().m.length() == 0) {
            return false;
        }
        if (zb6.c(bg6Var.d().n, f(j, rk5Var, pb6VarC, false))) {
            return true;
        }
        this.d = false;
        return true;
    }

    @Override // com.aibrowser.runtime.sr3
    public final boolean e(long j) {
        ra6 ra6Var = this.e;
        pb6 pb6VarC = ra6Var.b.c();
        if (!ra6Var.j || pb6VarC == null || ra6Var.a.d().m.length() == 0) {
            return false;
        }
        this.d = false;
        this.a.a();
        f(j, lr0.J, pb6VarC, false);
        return true;
    }

    public final long f(long j, rk5 rk5Var, pb6 pb6Var, boolean z) {
        int length = pb6Var.a.a.l.length();
        int iD = this.b;
        ra6 ra6Var = this.e;
        if (iD < 0 || iD > length) {
            iD = ra6Var.b.d(this.c, false);
        }
        int i = iD;
        long jD = ra6Var.D(ra6Var.a.d(), i, ra6Var.b.d(j, false), false, rk5Var, false, z, null);
        if (this.b == -1 && !zb6.d(jD)) {
            this.b = (int) (jD >> 32);
        }
        if (zb6.h(jD)) {
            jD = fo2.d((int) (4294967295L & jD), (int) (jD >> 32));
        }
        ra6Var.a.j(jD);
        ra6Var.z(nc6.m);
        return jD;
    }
}
