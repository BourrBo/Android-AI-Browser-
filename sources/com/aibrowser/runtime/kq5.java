package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kq5 extends h11 {
    public lq5 k;
    public f12 l;
    public mq5 m;
    public bt2 n;
    public /* synthetic */ Object o;
    public final /* synthetic */ lq5 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq5(lq5 lq5Var, g11 g11Var) {
        super(g11Var);
        this.p = lq5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        lq5.j(this.p, null, this);
        return e31.k;
    }
}
