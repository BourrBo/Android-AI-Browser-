package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yb1 extends w21 {
    public static final /* synthetic */ long o = mx.a.objectFieldOffset(yb1.class.getDeclaredField("n"));
    public final w21 m;
    public volatile /* synthetic */ int n = 1;

    public yb1(w21 w21Var) {
        this.m = w21Var;
    }

    @Override // com.aibrowser.runtime.w21
    public final void c0(u21 u21Var, Runnable runnable) {
        i0().c0(u21Var, runnable);
    }

    @Override // com.aibrowser.runtime.w21
    public final void f0(u21 u21Var, Runnable runnable) {
        i0().f0(u21Var, runnable);
    }

    @Override // com.aibrowser.runtime.w21
    public final boolean g0(u21 u21Var) {
        return i0().g0(u21Var);
    }

    @Override // com.aibrowser.runtime.w21
    public final w21 h0(int i) {
        return i0().h0(i);
    }

    public final w21 i0() {
        return mx.a.getIntVolatile(this, o) == 1 ? ui1.b : this.m;
    }

    @Override // com.aibrowser.runtime.w21
    public final String toString() {
        return "DeferredDispatchCoroutineDispatcher(delegate=" + this.m + ")";
    }
}
