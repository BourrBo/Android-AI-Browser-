package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class e95 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ y85 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e95(y85 y85Var, g11 g11Var) {
        super(g11Var);
        this.m = y85Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.m.f0(null, this);
    }
}
