package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class e11 implements d31 {
    public final u21 k;

    public e11(u21 u21Var) {
        this.k = u21Var;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.k + ')';
    }

    @Override // com.aibrowser.runtime.d31
    public final u21 w() {
        return this.k;
    }
}
