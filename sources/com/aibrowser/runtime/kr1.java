package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kr1 extends h11 {
    public int k;
    public long l;
    public yu3 m;
    public qr n;
    public /* synthetic */ Object o;
    public final /* synthetic */ lr1 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr1(lr1 lr1Var, h11 h11Var) {
        super(h11Var);
        this.p = lr1Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.g(0, 0L, this);
    }
}
