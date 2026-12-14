package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ev1 extends gv1 {
    public final jl0 m;
    public final /* synthetic */ iv1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev1(iv1 iv1Var, long j, jl0 jl0Var) {
        super(j);
        this.n = iv1Var;
        this.m = jl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.m.C(this.n);
    }

    @Override // com.aibrowser.runtime.gv1
    public final String toString() {
        return super.toString() + this.m;
    }
}
