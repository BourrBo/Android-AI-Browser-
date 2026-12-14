package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gm1 extends h11 {
    public pl1 k;
    public lm1 l;
    public /* synthetic */ Object m;
    public final /* synthetic */ jm1 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm1(jm1 jm1Var, h11 h11Var) {
        super(h11Var);
        this.n = jm1Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.q1(null, this);
    }
}
