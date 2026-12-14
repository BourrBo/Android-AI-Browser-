package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class x00 {
    public final u51 a;
    public final f44 b;

    public x00(u51 u51Var, f44 f44Var) {
        this.a = u51Var;
        this.b = f44Var;
        if ((u51Var == null ? f44Var : u51Var) != null) {
            return;
        }
        lw.n("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        throw null;
    }
}
