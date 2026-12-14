package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fl2 extends x26 implements o82 {
    public /* synthetic */ float k;

    public fl2() {
        super(2, null);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        fl2 fl2Var = new fl2(2, g11Var);
        fl2Var.k = ((Number) obj).floatValue();
        return fl2Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((fl2) create(Float.valueOf(((Number) obj).floatValue()), (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        return Boolean.valueOf(this.k > 0.0f);
    }
}
