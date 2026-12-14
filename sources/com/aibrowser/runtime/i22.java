package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class i22 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ bs1 m;
    public Object n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i22(bs1 bs1Var, g11 g11Var) {
        super(g11Var);
        this.m = bs1Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.m.d(null, this);
    }
}
