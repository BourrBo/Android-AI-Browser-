package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class qf4 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ rf4 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf4(rf4 rf4Var, g11 g11Var) {
        super(g11Var);
        this.m = rf4Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.m.d(null, this);
    }
}
