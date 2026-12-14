package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class y34 extends ix3 {
    public final z34 f;
    public boolean g;

    public y34(z34 z34Var, a44 a44Var) {
        super(a44Var, z34Var.b);
        this.f = z34Var;
        this.g = true;
    }

    @Override // com.aibrowser.runtime.ix3
    public final void a() {
        this.f.a();
    }

    @Override // com.aibrowser.runtime.ix3
    public final void b() {
        this.f.b();
    }

    @Override // com.aibrowser.runtime.ix3
    public final void c(gx3 gx3Var) {
        this.f.c(new t00(gx3Var));
    }

    @Override // com.aibrowser.runtime.ix3
    public final void d(gx3 gx3Var) {
        gx3Var.getClass();
        this.f.d(new t00(gx3Var));
    }

    public final void g(boolean z) {
        this.g = z;
        f(z && this.f.b);
    }
}
