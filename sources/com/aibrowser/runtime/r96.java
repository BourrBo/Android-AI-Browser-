package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class r96 extends x26 implements k82 {
    public final /* synthetic */ y96 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r96(y96 y96Var, g11 g11Var) {
        super(1, g11Var);
        this.k = y96Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        r96 r96Var = (r96) create((g11) obj);
        nm6 nm6Var = nm6.a;
        r96Var.invokeSuspend(nm6Var);
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new r96(this.k, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        this.k.B = false;
        return nm6.a;
    }
}
