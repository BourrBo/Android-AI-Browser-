package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pp4 extends h11 {
    public long k;
    public z72 l;
    public m15 m;
    public /* synthetic */ Object n;
    public final /* synthetic */ qp4 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp4(qp4 qp4Var, h11 h11Var) {
        super(h11Var);
        this.o = qp4Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        return this.o.b(0L, null, this);
    }
}
