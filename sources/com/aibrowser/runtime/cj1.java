package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cj1 implements w35 {
    public final k82 k;
    public dj1 l;

    public cj1(k82 k82Var) {
        this.k = k82Var;
    }

    @Override // com.aibrowser.runtime.w35
    public final void e() {
        dj1 dj1Var = this.l;
        if (dj1Var != null) {
            dj1Var.a();
        }
        this.l = null;
    }

    @Override // com.aibrowser.runtime.w35
    public final void f() {
        this.l = (dj1) this.k.A(rl3.e);
    }

    @Override // com.aibrowser.runtime.w35
    public final void c() {
    }
}
