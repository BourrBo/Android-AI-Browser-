package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface lq3 {
    boolean c(k82 k82Var);

    Object g(o82 o82Var, Object obj);

    default lq3 y0(lq3 lq3Var) {
        return lq3Var == iq3.k ? this : new ot0(this, lq3Var);
    }
}
