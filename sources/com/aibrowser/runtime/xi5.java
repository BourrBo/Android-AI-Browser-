package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xi5 extends x26 implements r82 {
    public /* synthetic */ List k;
    public /* synthetic */ List l;
    public /* synthetic */ hz0 m;
    public /* synthetic */ gh4 n;

    @Override // com.aibrowser.runtime.r82
    public final Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        xi5 xi5Var = new xi5(5, (g11) obj5);
        xi5Var.k = (List) obj;
        xi5Var.l = (List) obj2;
        xi5Var.m = (hz0) obj3;
        xi5Var.n = (gh4) obj4;
        return xi5Var.invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        List list = this.k;
        List list2 = this.l;
        hz0 hz0Var = this.m;
        gh4 gh4Var = this.n;
        et2.M(obj);
        return new gh5(list, list2, hz0Var.a, hz0Var.b, hz0Var.c, hz0Var.d, hz0Var.e, (String) gh4Var.k, (String) gh4Var.l);
    }
}
