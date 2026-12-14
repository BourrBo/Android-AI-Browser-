package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yl5 implements i76 {
    public long a = 9205357640488583168L;
    public long b = 9205357640488583168L;
    public long c = 0;
    public rk5 d = lr0.J;
    public final /* synthetic */ wl5 e;
    public final /* synthetic */ wl5 f;
    public final /* synthetic */ bm5 g;

    public yl5(wl5 wl5Var, wl5 wl5Var2, bm5 bm5Var) {
        this.e = wl5Var;
        this.f = wl5Var2;
        this.g = bm5Var;
    }

    @Override // com.aibrowser.runtime.i76
    public final void a(long j, rk5 rk5Var) {
        this.d = rk5Var;
        o53 o53Var = (o53) this.f.a();
        bm5 bm5Var = this.g;
        if (o53Var != null) {
            if (!o53Var.s()) {
                return;
            }
            ((cm5) bm5Var).e(o53Var, j, this.d, true);
            this.a = j;
            this.b = o53Var.R(0L);
        }
        if (dm5.a(bm5Var, ((Number) this.e.a()).longValue())) {
            this.c = 0L;
        }
    }

    @Override // com.aibrowser.runtime.i76
    public final void b() {
        long jLongValue = ((Number) this.e.a()).longValue();
        bm5 bm5Var = this.g;
        if (dm5.a(bm5Var, jLongValue)) {
            ((cm5) bm5Var).d();
        }
        this.a = 9205357640488583168L;
        this.b = 9205357640488583168L;
    }

    @Override // com.aibrowser.runtime.i76
    public final void e(long j) {
        o53 o53Var = (o53) this.f.a();
        if (o53Var == null || !o53Var.s()) {
            return;
        }
        long jLongValue = ((Number) this.e.a()).longValue();
        bm5 bm5Var = this.g;
        if (dm5.a(bm5Var, jLongValue)) {
            this.c = c34.f(this.c, j);
            long jE = c34.e(c34.f(this.a, this.c), c34.e(o53Var.R(0L), this.b));
            if (((cm5) bm5Var).c(o53Var, jE, this.a, this.d, true)) {
                this.a = jE;
                this.b = o53Var.R(0L);
                this.c = 0L;
            }
        }
    }

    @Override // com.aibrowser.runtime.i76
    public final void onCancel() {
        long jLongValue = ((Number) this.e.a()).longValue();
        bm5 bm5Var = this.g;
        if (dm5.a(bm5Var, jLongValue)) {
            ((cm5) bm5Var).d();
        }
        this.a = 9205357640488583168L;
        this.b = 9205357640488583168L;
    }

    @Override // com.aibrowser.runtime.i76
    public final void c() {
    }

    @Override // com.aibrowser.runtime.i76
    public final void d() {
    }
}
