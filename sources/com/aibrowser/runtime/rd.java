package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rd extends h11 {
    public /* synthetic */ Object k;
    public final /* synthetic */ sd l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd(sd sdVar, h11 h11Var) {
        super(h11Var);
        this.l = sdVar;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Integer.MIN_VALUE;
        this.l.I(null, this);
        return e31.k;
    }
}
