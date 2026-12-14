package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sp2 extends h11 {
    public byte k;
    public final /* synthetic */ o82 l;
    public final /* synthetic */ g11 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp2(g11 g11Var, u21 u21Var, o82 o82Var, g11 g11Var2) {
        super(g11Var, u21Var);
        this.l = o82Var;
        this.m = g11Var2;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        if (b != 0) {
            if (b != 1) {
                lw.r("This coroutine had already completed");
                return null;
            }
            this.k = (byte) 2;
            et2.M(obj);
            return obj;
        }
        this.k = (byte) 1;
        et2.M(obj);
        o82 o82Var = this.l;
        o82Var.getClass();
        pj6.S(2, o82Var);
        return o82Var.invoke(this.m, this);
    }
}
