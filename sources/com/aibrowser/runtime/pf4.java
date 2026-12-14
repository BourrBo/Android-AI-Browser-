package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pf4 extends x26 implements p82 {
    public /* synthetic */ ta2 k;
    public /* synthetic */ ta2 l;
    public final /* synthetic */ ng3 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf4(ng3 ng3Var, g11 g11Var) {
        super(3, g11Var);
        this.m = ng3Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        pf4 pf4Var = new pf4(this.m, (g11) obj3);
        pf4Var.k = (ta2) obj;
        pf4Var.l = (ta2) obj2;
        return pf4Var.invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean zA;
        et2.M(obj);
        ta2 ta2Var = this.k;
        ta2 ta2Var2 = this.l;
        ta2Var2.getClass();
        ta2Var.getClass();
        int i = ta2Var2.a;
        int i2 = ta2Var.a;
        if (i > i2) {
            zA = true;
        } else {
            zA = i < i2 ? false : qk8.a(ta2Var2.b, ta2Var.b, this.m);
        }
        return zA ? ta2Var2 : ta2Var;
    }
}
