package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zl5 implements sr3 {
    public long a = 0;
    public final /* synthetic */ z72 b;
    public final /* synthetic */ bm5 c;
    public final /* synthetic */ z72 d;

    public zl5(wl5 wl5Var, bm5 bm5Var, z72 z72Var) {
        this.b = wl5Var;
        this.c = bm5Var;
        this.d = z72Var;
    }

    @Override // com.aibrowser.runtime.sr3
    public final boolean a(long j) {
        o53 o53Var = (o53) this.d.a();
        if (o53Var == null) {
            return true;
        }
        if (!o53Var.s() || !f()) {
            return false;
        }
        if (!((cm5) this.c).c(o53Var, j, this.a, lr0.J, false)) {
            return true;
        }
        this.a = j;
        return true;
    }

    @Override // com.aibrowser.runtime.sr3
    public final boolean b(long j, rk5 rk5Var, int i) {
        o53 o53Var = (o53) this.d.a();
        if (o53Var == null || !o53Var.s()) {
            return false;
        }
        ((cm5) this.c).e(o53Var, j, rk5Var, false);
        this.a = j;
        return f();
    }

    @Override // com.aibrowser.runtime.sr3
    public final void c() {
        ((cm5) this.c).d();
    }

    @Override // com.aibrowser.runtime.sr3
    public final boolean d(long j, rk5 rk5Var) {
        o53 o53Var = (o53) this.d.a();
        if (o53Var == null) {
            return true;
        }
        if (!o53Var.s() || !f()) {
            return false;
        }
        if (!((cm5) this.c).c(o53Var, j, this.a, rk5Var, false)) {
            return true;
        }
        this.a = j;
        return true;
    }

    @Override // com.aibrowser.runtime.sr3
    public final boolean e(long j) {
        o53 o53Var = (o53) this.d.a();
        if (o53Var == null || !o53Var.s()) {
            return false;
        }
        if (((cm5) this.c).c(o53Var, j, this.a, lr0.J, false)) {
            this.a = j;
        }
        return f();
    }

    public final boolean f() {
        z72 z72Var = this.b;
        if (z72Var == null) {
            return true;
        }
        return dm5.a(this.c, ((Number) z72Var.a()).longValue());
    }
}
