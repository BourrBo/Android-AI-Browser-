package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o22 extends x26 implements o82 {
    public /* synthetic */ int k;

    public o22() {
        super(2, null);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        o22 o22Var = new o22(2, g11Var);
        o22Var.k = ((Number) obj).intValue();
        return o22Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((o22) create(Integer.valueOf(((Number) obj).intValue()), (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        int i = this.k;
        et2.M(obj);
        return Boolean.valueOf(i > 0);
    }
}
