package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ss1 extends h11 {
    public gv0 k;
    public yi2 l;
    public Object m;
    public a74 n;
    public pc2 o;
    public int p;
    public /* synthetic */ Object q;
    public final /* synthetic */ us1 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss1(us1 us1Var, h11 h11Var) {
        super(h11Var);
        this.r = us1Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.c(null, null, null, null, null, this);
    }
}
