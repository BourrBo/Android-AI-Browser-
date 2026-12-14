package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ci1 extends ek6 {
    public final ek6 b;
    public final ek6 c;

    public ci1(ek6 ek6Var, ek6 ek6Var2) {
        this.b = ek6Var;
        this.c = ek6Var2;
    }

    @Override // com.aibrowser.runtime.ek6
    public final boolean a() {
        return this.b.a() || this.c.a();
    }

    @Override // com.aibrowser.runtime.ek6
    public final boolean b() {
        return this.b.b() || this.c.b();
    }

    @Override // com.aibrowser.runtime.ek6
    public final wn c(wn wnVar) {
        wnVar.getClass();
        return this.c.c(this.b.c(wnVar));
    }

    @Override // com.aibrowser.runtime.ek6
    public final zj6 d(s43 s43Var) {
        zj6 zj6VarD = this.b.d(s43Var);
        return zj6VarD == null ? this.c.d(s43Var) : zj6VarD;
    }

    @Override // com.aibrowser.runtime.ek6
    public final s43 f(s43 s43Var, yp6 yp6Var) {
        s43Var.getClass();
        yp6Var.getClass();
        return this.c.f(this.b.f(s43Var, yp6Var), yp6Var);
    }
}
