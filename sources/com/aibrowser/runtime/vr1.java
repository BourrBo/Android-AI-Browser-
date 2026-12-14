package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vr1 extends h11 {
    public String k;
    public String l;
    public gs4 m;
    public yu3 n;
    public /* synthetic */ Object o;
    public final /* synthetic */ wr1 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr1(wr1 wr1Var, h11 h11Var) {
        super(h11Var);
        this.p = wr1Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.d(null, null, this);
    }
}
