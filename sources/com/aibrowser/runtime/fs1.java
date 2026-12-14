package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fs1 extends h11 {
    public it5 k;
    public String l;
    public yu3 m;
    public /* synthetic */ Object n;
    public final /* synthetic */ hs1 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs1(hs1 hs1Var, h11 h11Var) {
        super(h11Var);
        this.o = hs1Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        return this.o.e(null, null, this);
    }
}
