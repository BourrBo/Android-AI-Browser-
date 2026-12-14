package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vp4 extends h11 {
    public boolean k;
    public az0 l;
    public /* synthetic */ Object m;
    public final /* synthetic */ yp4 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp4(yp4 yp4Var, h11 h11Var) {
        super(h11Var);
        this.n = yp4Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.f(false, this);
    }
}
