package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yq0 implements p82 {
    public final /* synthetic */ pk2 k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ l75 m;
    public final /* synthetic */ z72 n;

    public yq0(pk2 pk2Var, boolean z, l75 l75Var, z72 z72Var) {
        this.k = pk2Var;
        this.l = z;
        this.m = l75Var;
        this.n = z72Var;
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
        lq3 lq3VarY0 = lk2.a(iq3.k, gt3Var, this.k).y0(new wq0(gt3Var, null, false, this.l, null, this.m, this.n));
        z92Var.p(false);
        return lq3VarY0;
    }
}
