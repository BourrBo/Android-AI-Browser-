package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class on0 extends jn0 {
    public final p82 o;

    public on0(p82 p82Var, e12 e12Var, u21 u21Var, int i, kd0 kd0Var) {
        super(i, kd0Var, u21Var, e12Var);
        this.o = p82Var;
    }

    @Override // com.aibrowser.runtime.hn0
    public final hn0 c(u21 u21Var, int i, kd0 kd0Var) {
        return new on0(this.o, this.n, u21Var, i, kd0Var);
    }

    @Override // com.aibrowser.runtime.jn0
    public final Object g(f12 f12Var, g11 g11Var) {
        Object objE = qp2.E(new ln0(this, f12Var, null), g11Var);
        return objE == e31.k ? objE : nm6.a;
    }
}
