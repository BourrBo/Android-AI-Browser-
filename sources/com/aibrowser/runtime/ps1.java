package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ps1 extends h11 {
    public rw5 k;
    public gv0 l;
    public yi2 m;
    public Object n;
    public a74 o;
    public pc2 p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ us1 s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps1(us1 us1Var, h11 h11Var) {
        super(h11Var);
        this.s = us1Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return this.s.a(null, null, null, null, null, null, this);
    }
}
