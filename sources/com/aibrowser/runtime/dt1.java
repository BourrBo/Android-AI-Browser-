package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class dt1 extends a53 implements k82 {
    public final /* synthetic */ nq5 l;
    public final /* synthetic */ uy5 m;
    public final /* synthetic */ uy5 n;
    public final /* synthetic */ uy5 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt1(nq5 nq5Var, hg6 hg6Var, hg6 hg6Var2, hg6 hg6Var3) {
        super(1);
        this.l = nq5Var;
        this.m = hg6Var;
        this.n = hg6Var2;
        this.o = hg6Var3;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        p65 p65Var = (p65) obj;
        uy5 uy5Var = this.m;
        float fFloatValue = uy5Var != null ? ((Number) uy5Var.getValue()).floatValue() : 1.0f;
        nq5 nq5Var = this.l;
        p65Var.c(nq5Var.a(fFloatValue));
        uy5 uy5Var2 = this.n;
        float fB = nq5Var.b(uy5Var2 != null ? ((Number) uy5Var2.getValue()).floatValue() : 1.0f);
        p65Var.f(fB);
        p65Var.g(fB);
        uy5 uy5Var3 = this.o;
        p65Var.p(nq5Var.d(uy5Var3 != null ? ((wf6) uy5Var3.getValue()).a : wf6.b));
        return nm6.a;
    }
}
