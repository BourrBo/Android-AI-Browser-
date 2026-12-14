package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u22 extends h11 {
    public /* synthetic */ Object k;
    public int l;
    public f12 m;
    public final /* synthetic */ rb n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u22(rb rbVar, g11 g11Var) {
        super(g11Var);
        this.n = rbVar;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.l |= Integer.MIN_VALUE;
        return this.n.d(null, this);
    }
}
