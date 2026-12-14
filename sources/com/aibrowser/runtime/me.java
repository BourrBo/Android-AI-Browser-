package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class me extends h11 {
    public md0 k;
    public /* synthetic */ Object l;
    public final /* synthetic */ ne m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me(ne neVar, h11 h11Var) {
        super(h11Var);
        this.m = neVar;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Integer.MIN_VALUE;
        return this.m.a(this);
    }
}
