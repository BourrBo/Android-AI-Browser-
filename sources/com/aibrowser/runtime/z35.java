package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class z35 implements d31, w35 {
    public static final ol0 n = new ol0(0);
    public final u21 k;
    public final z35 l = this;
    public volatile u21 m;

    public z35(u21 u21Var) {
        this.k = u21Var;
    }

    public final void a() {
        synchronized (this.l) {
            try {
                u21 u21Var = this.m;
                if (u21Var == null) {
                    this.m = n;
                } else {
                    et2.k(u21Var, new q52());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.aibrowser.runtime.w35
    public final void c() {
        a();
    }

    @Override // com.aibrowser.runtime.w35
    public final void e() {
        a();
    }

    @Override // com.aibrowser.runtime.d31
    public final u21 w() {
        u21 u21VarT;
        u21 u21Var = this.m;
        if (u21Var == null || u21Var == n) {
            rx0 rx0Var = (rx0) this.k.b0(rx0.l);
            u21 y35Var = rx0Var != null ? new y35(rx0Var, this) : iq1.k;
            synchronized (this.l) {
                try {
                    u21 u21Var2 = this.m;
                    if (u21Var2 == null) {
                        u21 u21Var3 = this.k;
                        u21VarT = u21Var3.T(new dt2((bt2) u21Var3.b0(lr0.G))).T(iq1.k).T(y35Var);
                    } else if (u21Var2 == n) {
                        u21 u21Var4 = this.k;
                        dt2 dt2Var = new dt2((bt2) u21Var4.b0(lr0.G));
                        dt2Var.u(new q52());
                        u21VarT = u21Var4.T(dt2Var).T(iq1.k).T(y35Var);
                    } else {
                        u21VarT = u21Var2;
                    }
                    this.m = u21VarT;
                } catch (Throwable th) {
                    throw th;
                }
            }
            u21Var = u21VarT;
        }
        u21Var.getClass();
        return u21Var;
    }

    @Override // com.aibrowser.runtime.w35
    public final void f() {
    }
}
