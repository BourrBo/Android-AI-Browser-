package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ze5 extends x26 implements o82 {
    public /* synthetic */ Object k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze5(long j, g11 g11Var) {
        super(2, g11Var);
        this.l = j;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        ze5 ze5Var = new ze5(this.l, g11Var);
        ze5Var.k = obj;
        return ze5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        ze5 ze5Var = (ze5) create((ff5) obj, (g11) obj2);
        nm6 nm6Var = nm6.a;
        ze5Var.invokeSuspend(nm6Var);
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        hf5 hf5Var = ((ff5) this.k).a;
        hf5Var.d(hf5Var.k, this.l, 1);
        return nm6.a;
    }
}
