package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lz4 extends jv5 {
    public final k82 e;
    public int f;

    public lz4(long j, pv5 pv5Var, k82 k82Var) {
        super(j, pv5Var);
        this.e = k82Var;
        this.f = 1;
    }

    @Override // com.aibrowser.runtime.jv5
    public final void c() {
        if (this.c) {
            return;
        }
        l();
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
    public final k82 i() {
        return null;
    }

    @Override // com.aibrowser.runtime.jv5
    public final void k() {
        this.f++;
    }

    @Override // com.aibrowser.runtime.jv5
    public final void l() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            a();
        }
    }

    @Override // com.aibrowser.runtime.jv5
    public final void n(bz5 bz5Var) {
        so5 so5Var = sv5.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // com.aibrowser.runtime.jv5
    public final jv5 u(k82 k82Var) {
        sv5.v(this);
        return new tx3(this.b, this.a, sv5.i(k82Var, this.e, true), this);
    }

    @Override // com.aibrowser.runtime.jv5
    public final void m() {
    }
}
