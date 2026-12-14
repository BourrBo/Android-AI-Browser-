package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class g61 extends h11 {
    public boolean k;
    public sy5 l;
    public /* synthetic */ Object m;
    public final /* synthetic */ o61 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g61(o61 o61Var, g11 g11Var) {
        super(g11Var);
        this.n = o61Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.g(false, this);
    }
}
