package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bj3 extends ko2 {
    public bj3(long j) {
        super(Long.valueOf(j));
    }

    @Override // com.aibrowser.runtime.rz0
    public final s43 a(xq3 xq3Var) {
        xq3Var.getClass();
        y23 y23VarF = xq3Var.f();
        y23VarF.getClass();
        return y23VarF.t(mt4.LONG);
    }

    @Override // com.aibrowser.runtime.rz0
    public final String toString() {
        return ((Number) this.a).longValue() + ".toLong()";
    }
}
