package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sy0 extends h11 {
    public boolean k;
    public Object l;
    public Object m;
    public m15 n;
    public u21 o;
    public m15 p;
    public pc2 q;
    public /* synthetic */ Object r;
    public final /* synthetic */ ty0 s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy0(ty0 ty0Var, h11 h11Var) {
        super(h11Var);
        this.s = ty0Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return this.s.r(false, null, this);
    }
}
