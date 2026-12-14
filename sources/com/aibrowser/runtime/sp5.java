package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sp5 extends x26 implements q82 {
    public /* synthetic */ kj5 k;
    public /* synthetic */ lp5 l;
    public /* synthetic */ rt4 m;

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        sp5 sp5Var = new sp5(4, (g11) obj4);
        sp5Var.k = (kj5) obj;
        sp5Var.l = (lp5) obj2;
        sp5Var.m = (rt4) obj3;
        return sp5Var.invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        kj5 kj5Var = this.k;
        lp5 lp5Var = this.l;
        rt4 rt4Var = this.m;
        et2.M(obj);
        return new mp5(kj5Var, lp5Var.a, rt4Var, lp5Var.b, lp5Var.c, lp5Var.d);
    }
}
