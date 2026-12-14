package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fm6 extends w21 {
    public static final fm6 m = new fm6();

    @Override // com.aibrowser.runtime.w21
    public final void c0(u21 u21Var, Runnable runnable) {
        zy6 zy6Var = (zy6) u21Var.b0(zy6.m);
        if (zy6Var != null) {
            zy6Var.l = true;
        } else {
            lw.w("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // com.aibrowser.runtime.w21
    public final w21 h0(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // com.aibrowser.runtime.w21
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
