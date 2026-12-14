package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class w12 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ x12 m;
    public f12 n;
    public bb5 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w12(x12 x12Var, g11 g11Var) {
        super(g11Var);
        this.m = x12Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.m.f0(null, this);
    }
}
