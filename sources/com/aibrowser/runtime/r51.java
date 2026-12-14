package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class r51 extends h11 {
    public Object k;
    public Object l;
    public Object m;
    public m15 n;
    public o61 o;
    public /* synthetic */ Object p;
    public final /* synthetic */ s51 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r51(s51 s51Var, h11 h11Var) {
        super(h11Var);
        this.q = s51Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.a(null, this);
    }
}
