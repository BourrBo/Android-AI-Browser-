package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class cs1 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ d45 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs1(d45 d45Var, g11 g11Var) {
        super(g11Var);
        this.m = d45Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.m.f0(null, this);
    }
}
