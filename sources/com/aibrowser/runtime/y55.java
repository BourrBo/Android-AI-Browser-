package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y55 extends s10 {
    public y55(g11 g11Var) {
        super(g11Var);
        if (g11Var == null || g11Var.getContext() == iq1.k) {
            return;
        }
        lw.n("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // com.aibrowser.runtime.g11
    public final u21 getContext() {
        return iq1.k;
    }
}
