package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ae5 extends x26 implements o82 {
    public /* synthetic */ Object k;
    public final /* synthetic */ j15 l;
    public final /* synthetic */ float m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae5(j15 j15Var, float f, g11 g11Var) {
        super(2, g11Var);
        this.l = j15Var;
        this.m = f;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        ae5 ae5Var = new ae5(this.l, this.m, g11Var);
        ae5Var.k = obj;
        return ae5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        ae5 ae5Var = (ae5) create((je5) obj, (g11) obj2);
        nm6 nm6Var = nm6.a;
        ae5Var.invokeSuspend(nm6Var);
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        this.l.k = ((je5) this.k).a(this.m);
        return nm6.a;
    }
}
