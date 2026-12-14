package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class v96 implements sr3 {
    public boolean a = true;
    public zb6 b;
    public final /* synthetic */ y96 c;

    public v96(y96 y96Var) {
        this.c = y96Var;
    }

    @Override // com.aibrowser.runtime.sr3
    public final boolean a(long j) {
        uc3 uc3Var;
        y96 y96Var = this.c;
        if (!y96Var.i() || y96Var.l().a.l.length() == 0 || (uc3Var = y96Var.d) == null || uc3Var.d() == null) {
            return false;
        }
        f(y96Var.l(), j, false, lr0.J);
        return true;
    }

    @Override // com.aibrowser.runtime.sr3
    public final boolean b(long j, rk5 rk5Var, int i) {
        uc3 uc3Var;
        y96 y96Var = this.c;
        if (!y96Var.i() || y96Var.l().a.l.length() == 0 || (uc3Var = y96Var.d) == null || uc3Var.d() == null) {
            return false;
        }
        o32 o32Var = y96Var.l;
        if (o32Var != null) {
            o32.a(o32Var);
        }
        y96Var.o = j;
        y96Var.t = -1;
        y96Var.e(true);
        long jF = f(y96Var.l(), y96Var.o, true, rk5Var);
        if (i >= 2) {
            this.a = true;
            this.b = new zb6(jF);
        }
        return true;
    }

    @Override // com.aibrowser.runtime.sr3
    public final void c() {
        if (this.a) {
            this.c.n(this.b);
        }
    }

    @Override // com.aibrowser.runtime.sr3
    public final boolean d(long j, rk5 rk5Var) {
        uc3 uc3Var;
        y96 y96Var = this.c;
        if (!y96Var.i() || y96Var.l().a.l.length() == 0 || (uc3Var = y96Var.d) == null || uc3Var.d() == null) {
            return false;
        }
        f(y96Var.l(), j, false, rk5Var);
        return true;
    }

    @Override // com.aibrowser.runtime.sr3
    public final boolean e(long j) {
        y96 y96Var = this.c;
        uc3 uc3Var = y96Var.d;
        if (uc3Var == null || uc3Var.d() == null || !y96Var.i()) {
            return false;
        }
        y96Var.t = -1;
        o32 o32Var = y96Var.l;
        if (o32Var != null) {
            o32.a(o32Var);
        }
        f(y96Var.l(), j, false, lr0.J);
        return true;
    }

    public final long f(bb6 bb6Var, long j, boolean z, rk5 rk5Var) {
        y96 y96Var = this.c;
        long jV = y96Var.v(bb6Var, j, z, false, rk5Var, false, null);
        if (!zb6.b(jV, this.b)) {
            this.a = false;
        }
        y96Var.r(zb6.d(jV) ? md2.m : md2.l);
        return jV;
    }
}
