package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class sg4 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public f12 m;
    public final /* synthetic */ c9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg4(c9 c9Var, g11 g11Var) {
        super(g11Var);
        this.n = c9Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.n.d(null, this);
    }
}
