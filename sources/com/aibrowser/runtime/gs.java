package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gs extends x26 implements k82 {
    public final /* synthetic */ qs k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs(qs qsVar, long j, g11 g11Var) {
        super(1, g11Var);
        this.k = qsVar;
        this.l = j;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        ((gs) create((g11) obj)).invokeSuspend(nm6.a);
        return nr.k;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new gs(this.k, this.l, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        qs qsVar = this.k;
        qsVar.k();
        qsVar.q(new Long(this.l));
        return nr.k;
    }
}
