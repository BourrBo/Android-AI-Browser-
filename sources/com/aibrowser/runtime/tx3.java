package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tx3 extends jv5 {
    public final k82 e;
    public final jv5 f;

    public tx3(long j, pv5 pv5Var, k82 k82Var, jv5 jv5Var) {
        super(j, pv5Var);
        this.e = k82Var;
        this.f = jv5Var;
        jv5Var.k();
    }

    @Override // com.aibrowser.runtime.jv5
    public final void c() {
        jv5 jv5Var = this.f;
        if (this.c) {
            return;
        }
        if (this.b != jv5Var.g()) {
            a();
        }
        jv5Var.l();
        this.c = true;
        synchronized (sv5.c) {
            o();
        }
    }

    @Override // com.aibrowser.runtime.jv5
    public final k82 e() {
        return this.e;
    }

    @Override // com.aibrowser.runtime.jv5
    public final boolean f() {
        return true;
    }

    @Override // com.aibrowser.runtime.jv5
    public final jv5 u(k82 k82Var) {
        return new tx3(this.b, this.a, sv5.i(k82Var, this.e, true), this.f);
    }
}
