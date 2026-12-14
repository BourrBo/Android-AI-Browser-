package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sm6 extends w21 {
    public static final sm6 m = new sm6();

    @Override // com.aibrowser.runtime.w21
    public final void c0(u21 u21Var, Runnable runnable) {
        za1.n.m.b(runnable, true, false);
    }

    @Override // com.aibrowser.runtime.w21
    public final void f0(u21 u21Var, Runnable runnable) {
        za1.n.m.b(runnable, true, true);
    }

    @Override // com.aibrowser.runtime.w21
    public final w21 h0(int i) {
        ip2.k(i);
        return i >= r56.d ? this : super.h0(i);
    }

    @Override // com.aibrowser.runtime.w21
    public final String toString() {
        return "Dispatchers.IO";
    }
}
