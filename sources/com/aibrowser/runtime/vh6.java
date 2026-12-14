package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vh6 extends h11 {
    public rp4 k;
    public String l;
    public String[] m;
    public int n;
    public int o;
    public /* synthetic */ Object p;
    public final /* synthetic */ yh6 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh6(yh6 yh6Var, h11 h11Var) {
        super(h11Var);
        this.q = yh6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.f(null, 0, this);
    }
}
