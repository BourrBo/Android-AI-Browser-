package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class y12 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ v12 m;
    public f12 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y12(v12 v12Var, g11 g11Var) {
        super(g11Var);
        this.m = v12Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.m.f0(null, this);
    }
}
