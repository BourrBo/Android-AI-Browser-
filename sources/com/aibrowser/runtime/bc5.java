package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bc5 implements ld3, AutoCloseable {
    public final String k;
    public final ac5 l;
    public boolean m;

    public bc5(String str, ac5 ac5Var) {
        this.k = str;
        this.l = ac5Var;
    }

    public final void a(gm2 gm2Var, rd3 rd3Var) {
        gm2Var.getClass();
        rd3Var.getClass();
        if (this.m) {
            lw.r("Already attached to lifecycleOwner");
            return;
        }
        this.m = true;
        rd3Var.a(this);
        gm2Var.K(this.k, (su0) this.l.b.e);
    }

    @Override // com.aibrowser.runtime.ld3
    public final void b(od3 od3Var, bd3 bd3Var) {
        if (bd3Var == bd3.ON_DESTROY) {
            this.m = false;
            od3Var.m().f(this);
        }
    }

    public final ac5 d() {
        return this.l;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
