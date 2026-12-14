package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class w51 extends x26 implements o82 {
    public /* synthetic */ Object k;
    public final /* synthetic */ sy5 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w51(sy5 sy5Var, g11 g11Var) {
        super(2, g11Var);
        this.l = sy5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        w51 w51Var = new w51(this.l, g11Var);
        w51Var.k = obj;
        return w51Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((w51) create((sy5) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        sy5 sy5Var = (sy5) this.k;
        return Boolean.valueOf((sy5Var instanceof e51) && ((e51) sy5Var).a <= ((e51) this.l).a);
    }
}
