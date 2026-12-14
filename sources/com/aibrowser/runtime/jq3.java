package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface jq3 extends lq3 {
    @Override // com.aibrowser.runtime.lq3
    default boolean c(k82 k82Var) {
        return ((Boolean) k82Var.A(this)).booleanValue();
    }

    @Override // com.aibrowser.runtime.lq3
    default Object g(o82 o82Var, Object obj) {
        return o82Var.invoke(obj, this);
    }
}
