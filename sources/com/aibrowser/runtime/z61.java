package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class z61 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ a71 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z61(a71 a71Var, g11 g11Var) {
        super(g11Var);
        this.m = a71Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.m.d(null, this);
    }
}
