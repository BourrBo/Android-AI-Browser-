package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ie6 implements p82 {
    public final /* synthetic */ pk2 k;
    public final /* synthetic */ ke6 l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ l75 n;
    public final /* synthetic */ z72 o;

    public ie6(pk2 pk2Var, ke6 ke6Var, boolean z, l75 l75Var, z72 z72Var) {
        this.k = pk2Var;
        this.l = ke6Var;
        this.m = z;
        this.n = l75Var;
        this.o = z72Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        z92 z92Var = (z92) obj2;
        ((Number) obj3).intValue();
        z92Var.W(-1525724089);
        Object objK = z92Var.K();
        if (objK == dx0.a) {
            objK = new gt3();
            z92Var.g0(objK);
        }
        gt3 gt3Var = (gt3) objK;
        lq3 lq3VarY0 = lk2.a(iq3.k, gt3Var, this.k).y0(new gh6(this.l, gt3Var, null, this.m, this.n, this.o));
        z92Var.p(false);
        return lq3VarY0;
    }
}
