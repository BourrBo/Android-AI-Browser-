package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mq5 extends z1 {
    public long a;
    public jl0 b;

    @Override // com.aibrowser.runtime.z1
    public final boolean a(y1 y1Var) {
        lq5 lq5Var = (lq5) y1Var;
        if (this.a >= 0) {
            return false;
        }
        long j = lq5Var.s;
        if (j < lq5Var.t) {
            lq5Var.t = j;
        }
        this.a = j;
        return true;
    }

    @Override // com.aibrowser.runtime.z1
    public final g11[] b(y1 y1Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((lq5) y1Var).t(j);
    }
}
