package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o41 extends x26 implements o82 {
    public boolean k;
    public final /* synthetic */ x75 l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ k82 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o41(g11 g11Var, k82 k82Var, x75 x75Var, boolean z, boolean z2) {
        super(2, g11Var);
        this.l = x75Var;
        this.m = z;
        this.n = z2;
        this.o = k82Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new o41(g11Var, this.o, this.l, this.m, this.n);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((o41) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean z = this.k;
        if (z) {
            if (z) {
                et2.M(obj);
                return obj;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj);
        k82 k82Var = this.o;
        x75 x75Var = this.l;
        boolean z2 = this.n;
        boolean z3 = this.m;
        q41 q41Var = new q41(null, k82Var, x75Var, z2, z3);
        this.k = true;
        Object objM = x75Var.m(z3, q41Var, this);
        e31 e31Var = e31.k;
        return objM == e31Var ? e31Var : objM;
    }
}
