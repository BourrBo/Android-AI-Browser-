package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pc0 extends x26 implements o82 {
    public boolean k;
    public final /* synthetic */ uk l;
    public final /* synthetic */ wc0 m;
    public final /* synthetic */ cp n;
    public final /* synthetic */ r46 o;
    public final /* synthetic */ String p;
    public final /* synthetic */ String q;
    public final /* synthetic */ String r;
    public final /* synthetic */ String s;
    public final /* synthetic */ ms1 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc0(uk ukVar, wc0 wc0Var, cp cpVar, r46 r46Var, String str, String str2, String str3, String str4, ms1 ms1Var, g11 g11Var) {
        super(2, g11Var);
        this.l = ukVar;
        this.m = wc0Var;
        this.n = cpVar;
        this.o = r46Var;
        this.p = str;
        this.q = str2;
        this.r = str3;
        this.s = str4;
        this.t = ms1Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new pc0(this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((pc0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        wc0 wc0Var;
        boolean z = this.k;
        if (z) {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
            bv1.t();
            return null;
        }
        et2.M(obj);
        uk ukVar = this.l;
        if (ukVar == null || (wc0Var = this.m) == null) {
            return nm6.a;
        }
        ms1 ms1Var = this.t;
        ns1 ns1Var = new ns1(ukVar, wc0Var, this.n, this.o, this.p, this.q, this.r, this.s, ms1Var.a, ms1Var.b, ms1Var.c, ms1Var.d, ms1Var.e);
        kz4 kz4Var = ukVar.A;
        lg lgVar = new lg(ns1Var, (byte) 4);
        this.k = true;
        kz4Var.k.f0(lgVar, this);
        return e31.k;
    }
}
