package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class jq5 implements gj1 {
    public final lq5 k;
    public final long l;
    public final Object m;
    public final jl0 n;

    public jq5(lq5 lq5Var, long j, Object obj, jl0 jl0Var) {
        this.k = lq5Var;
        this.l = j;
        this.m = obj;
        this.n = jl0Var;
    }

    @Override // com.aibrowser.runtime.gj1
    public final void a() {
        lq5 lq5Var = this.k;
        synchronized (lq5Var) {
            if (this.l >= lq5Var.n()) {
                Object[] objArr = lq5Var.r;
                objArr.getClass();
                long j = this.l;
                if (objArr[((int) j) & (objArr.length - 1)] == this) {
                    y75.L(objArr, j, y75.M);
                    lq5Var.i();
                }
            }
        }
    }
}
