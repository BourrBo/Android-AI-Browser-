package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pd0 extends h11 {
    public /* synthetic */ Object k;
    public final /* synthetic */ rd0 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd0(rd0 rd0Var, h11 h11Var) {
        super(h11Var);
        this.l = rd0Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Integer.MIN_VALUE;
        Object objF = rd0.F(this.l, this);
        return objF == e31.k ? objF : new rn0(objF);
    }
}
