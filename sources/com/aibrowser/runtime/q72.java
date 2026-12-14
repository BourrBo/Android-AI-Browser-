package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q72 extends RuntimeException {
    public final r72 k;
    public final Throwable l;

    public q72(r72 r72Var, Throwable th) {
        super(th);
        this.k = r72Var;
        this.l = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.l;
    }
}
