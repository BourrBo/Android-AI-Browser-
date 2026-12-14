package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qw0 extends h11 {
    public Object k;
    public zn2 l;
    public int m;
    public int n;
    public /* synthetic */ Object o;
    public final /* synthetic */ sw0 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw0(sw0 sw0Var, h11 h11Var) {
        super(h11Var);
        this.p = sw0Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.a(null, null, this);
    }
}
