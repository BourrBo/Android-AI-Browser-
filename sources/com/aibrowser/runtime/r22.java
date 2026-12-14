package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class r22 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public final /* synthetic */ c9 m;
    public Object n;
    public f12 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r22(c9 c9Var, g11 g11Var) {
        super(g11Var);
        this.m = c9Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.m.d(null, this);
    }
}
