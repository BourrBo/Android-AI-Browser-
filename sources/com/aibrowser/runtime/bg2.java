package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bg2 extends x26 implements s82 {
    public /* synthetic */ String k;
    public /* synthetic */ boolean l;
    public /* synthetic */ kg5 m;
    public /* synthetic */ String n;
    public /* synthetic */ kj5 o;

    public bg2(g11 g11Var) {
        super(6, g11Var);
    }

    @Override // com.aibrowser.runtime.s82
    public final Object O(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        bg2 bg2Var = new bg2((g11) serializable);
        bg2Var.k = (String) obj;
        bg2Var.l = zBooleanValue;
        bg2Var.m = (kg5) obj3;
        bg2Var.n = (String) obj4;
        bg2Var.o = (kj5) obj5;
        return bg2Var.invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        String str = this.k;
        boolean z = this.l;
        kg5 kg5Var = this.m;
        String str2 = this.n;
        kj5 kj5Var = this.o;
        et2.M(obj);
        nj5 nj5Var = kj5Var.a;
        return new zf2(str, z, kg5Var, str2, nj5Var.e, nj5Var.f, nj5Var.g);
    }
}
