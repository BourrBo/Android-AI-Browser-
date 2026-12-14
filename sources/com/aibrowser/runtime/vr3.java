package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vr3 extends h11 {
    public hf5 k;
    public j15 l;
    public float m;
    public /* synthetic */ Object n;
    public final /* synthetic */ yr3 o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr3(yr3 yr3Var, h11 h11Var) {
        super(h11Var);
        this.o = yr3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Integer.MIN_VALUE;
        return this.o.d(null, null, 0.0f, 0.0f, this);
    }
}
