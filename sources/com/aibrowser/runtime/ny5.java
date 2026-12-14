package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class ny5 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ ln3 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny5(ln3 ln3Var, g11 g11Var) {
        super(g11Var);
        this.m = ln3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        this.m.f0(null, this);
        return e31.k;
    }
}
