package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ij implements mj2 {
    public final /* synthetic */ m40 a;
    public final /* synthetic */ m40 b;
    public final /* synthetic */ bg6 c;
    public final /* synthetic */ eh0 d;
    public final /* synthetic */ k82 e;
    public final /* synthetic */ b41 f;
    public final /* synthetic */ rb6 g;
    public final /* synthetic */ z72 h;
    public final /* synthetic */ as6 i;
    public final /* synthetic */ k82 j;

    public ij(m40 m40Var, bg6 bg6Var, eh0 eh0Var, k82 k82Var, b41 b41Var, rb6 rb6Var, z72 z72Var, as6 as6Var, k82 k82Var2) {
        this.b = m40Var;
        this.c = bg6Var;
        this.d = eh0Var;
        this.e = k82Var;
        this.f = b41Var;
        this.g = rb6Var;
        this.h = z72Var;
        this.i = as6Var;
        this.j = k82Var2;
        this.a = m40Var;
    }

    @Override // com.aibrowser.runtime.mj2
    public final int a() {
        return this.b.a();
    }

    @Override // com.aibrowser.runtime.mj2
    public final long b(long j) {
        return this.a.b(j);
    }

    @Override // com.aibrowser.runtime.mj2
    public final long c(long j) {
        return this.a.c(j);
    }

    public final void d(k82 k82Var) {
        m40 m40Var = this.a;
        m40Var.a++;
        ((nu3) m40Var.d).b(k82Var);
        m40Var.e();
    }
}
