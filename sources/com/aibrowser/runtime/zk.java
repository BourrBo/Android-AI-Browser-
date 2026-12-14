package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zk extends x26 implements k82 {
    public final /* synthetic */ al k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk(al alVar, Object obj, g11 g11Var) {
        super(1, g11Var);
        this.k = alVar;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        zk zkVar = (zk) create((g11) obj);
        nm6 nm6Var = nm6.a;
        zkVar.invokeSuspend(nm6Var);
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new zk(this.k, this.l, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        et2.M(obj);
        al alVar = this.k;
        alVar.c();
        Object objB = alVar.b(this.l);
        alVar.c.l.setValue(objB);
        alVar.e.setValue(objB);
        return nm6.a;
    }
}
