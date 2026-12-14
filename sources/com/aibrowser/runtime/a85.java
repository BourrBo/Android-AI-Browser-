package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class a85 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ d14 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a85(d14 d14Var, g11 g11Var) {
        super(g11Var);
        this.m = d14Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.m.f0(null, this);
    }
}
