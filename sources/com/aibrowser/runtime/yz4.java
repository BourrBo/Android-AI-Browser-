package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yz4 extends h11 {
    public z45 k;
    public yi2 l;
    public pc2 m;
    public ni2 n;
    public int o;
    public /* synthetic */ Object p;
    public final /* synthetic */ zz4 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz4(zz4 zz4Var, h11 h11Var) {
        super(h11Var);
        this.q = zz4Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.a(null, 0, this);
    }
}
