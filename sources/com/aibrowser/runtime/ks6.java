package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface ks6 {
    default gs6 a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default gs6 b(gy2 gy2Var, bt3 bt3Var) {
        gy2Var.getClass();
        return c(hw2.m(gy2Var), bt3Var);
    }

    default gs6 c(Class cls, bt3 bt3Var) {
        return a(cls);
    }
}
