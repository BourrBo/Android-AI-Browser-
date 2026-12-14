package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class o12 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ sj3 m;
    public f12 n;
    public int o;
    public int p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o12(sj3 sj3Var, g11 g11Var) {
        super(g11Var);
        this.m = sj3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.m.f0(null, this);
    }
}
