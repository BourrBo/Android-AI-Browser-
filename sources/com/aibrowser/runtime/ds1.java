package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class ds1 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ z51 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds1(z51 z51Var, g11 g11Var) {
        super(g11Var);
        this.m = z51Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.m.d(null, this);
    }
}
