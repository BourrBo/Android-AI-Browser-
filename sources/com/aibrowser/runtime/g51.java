package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g51 extends x26 implements k82 {
    public boolean k;

    public g51() {
        super(1, null);
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        g51 g51Var = (g51) create((g11) obj);
        nm6 nm6Var = nm6.a;
        g51Var.invokeSuspend(nm6Var);
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new g51(1, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean z = this.k;
        if (!z) {
            et2.M(obj);
            this.k = true;
            throw null;
        }
        if (z) {
            et2.M(obj);
            return nm6.a;
        }
        lw.r("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
