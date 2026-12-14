package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class py3 extends h11 {
    public uz4 k;
    public uy3 l;
    public uy3 m;
    public fr2 n;
    public /* synthetic */ Object o;
    public final /* synthetic */ qy3 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py3(qy3 qy3Var, h11 h11Var) {
        super(h11Var);
        this.p = qy3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.j(null, null, null, null, this);
    }
}
