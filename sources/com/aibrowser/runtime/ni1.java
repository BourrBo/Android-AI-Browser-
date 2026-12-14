package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ni1 extends Exception {
    public final Throwable k;

    public ni1(Throwable th, w21 w21Var, u21 u21Var) {
        super("Coroutine dispatcher " + w21Var + " threw an exception, context = " + u21Var, th);
        this.k = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.k;
    }
}
