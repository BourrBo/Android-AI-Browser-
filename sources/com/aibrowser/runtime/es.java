package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class es extends x26 implements k82 {
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        ((es) create((g11) obj)).invokeSuspend(nm6.a);
        return nr.k;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new es(1, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        return nr.k;
    }
}
