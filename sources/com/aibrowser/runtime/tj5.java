package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tj5 extends x26 implements k82 {
    public boolean k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ wj5 n;
    public final /* synthetic */ pg6 o;
    public final /* synthetic */ float p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj5(Object obj, Object obj2, wj5 wj5Var, pg6 pg6Var, float f, g11 g11Var) {
        super(1, g11Var);
        this.l = obj;
        this.m = obj2;
        this.n = wj5Var;
        this.o = pg6Var;
        this.p = f;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((tj5) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new tj5(this.l, this.m, this.n, this.o, this.p, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean z = this.k;
        if (!z) {
            et2.M(obj);
            sj5 sj5Var = new sj5(this.l, this.m, this.n, this.o, this.p, null);
            this.k = true;
            Object objE = qp2.E(sj5Var, this);
            e31 e31Var = e31.k;
            if (objE == e31Var) {
                return e31Var;
            }
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }
}
