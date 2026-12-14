package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qj5 extends x26 implements k82 {
    public boolean k;
    public final /* synthetic */ wj5 l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ pg6 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj5(wj5 wj5Var, Object obj, pg6 pg6Var, g11 g11Var) {
        super(1, g11Var);
        this.l = wj5Var;
        this.m = obj;
        this.n = pg6Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((qj5) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new qj5(this.l, this.m, this.n, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean z = this.k;
        if (!z) {
            et2.M(obj);
            h51 h51Var = new h51(this.l, this.m, this.n, null);
            this.k = true;
            Object objE = qp2.E(h51Var, this);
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
