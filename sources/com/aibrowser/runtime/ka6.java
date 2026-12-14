package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ka6 extends h11 {
    public l15 k;
    public l15 l;
    public kd2 m;
    public /* synthetic */ Object n;
    public final /* synthetic */ ra6 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka6(ra6 ra6Var, h11 h11Var) {
        super(h11Var);
        this.o = ra6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        return this.o.g(null, false, this);
    }
}
