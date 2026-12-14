package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class c71 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ b71 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c71(b71 b71Var, g11 g11Var) {
        super(g11Var);
        this.m = b71Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.m.f0(null, this);
    }
}
