package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nr0 implements AutoCloseable, d31 {
    public final u21 k;

    public nr0(u21 u21Var) {
        u21Var.getClass();
        this.k = u21Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        et2.k(this.k, null);
    }

    @Override // com.aibrowser.runtime.d31
    public final u21 w() {
        return this.k;
    }
}
