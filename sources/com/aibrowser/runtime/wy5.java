package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wy5 extends h11 {
    public f12 k;
    public yy5 l;
    public bt2 m;
    public Object n;
    public Object o;
    public /* synthetic */ Object p;
    public final /* synthetic */ xy5 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy5(xy5 xy5Var, g11 g11Var) {
        super(g11Var);
        this.q = xy5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        this.q.f0(null, this);
        return e31.k;
    }
}
