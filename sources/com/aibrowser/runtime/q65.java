package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q65 implements ha5 {
    public final tz4 a;

    public q65(tz4 tz4Var) {
        tz4Var.getClass();
        this.a = tz4Var;
    }

    @Override // com.aibrowser.runtime.ha5
    public final ha5 a() {
        throw new IllegalStateException("unexpected retry");
    }

    @Override // com.aibrowser.runtime.ha5
    public final tz4 b() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.ha5
    public final boolean c() {
        return true;
    }

    @Override // com.aibrowser.runtime.ha5
    public final void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // com.aibrowser.runtime.ha5
    public final ga5 e() {
        throw new IllegalStateException("already connected");
    }

    @Override // com.aibrowser.runtime.ha5
    public final ga5 g() {
        throw new IllegalStateException("already connected");
    }
}
