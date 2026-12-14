package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class o74 implements o82 {
    public final /* synthetic */ boolean k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ gt3 m;
    public final /* synthetic */ m76 n;
    public final /* synthetic */ bq5 o;

    public o74(boolean z, boolean z2, gt3 gt3Var, m76 m76Var, bq5 bq5Var) {
        this.k = z;
        this.l = z2;
        this.m = gt3Var;
        this.n = m76Var;
        this.o = bq5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            es3.p.i(this.k, this.l, this.m, null, this.n, this.o, 0.0f, 0.0f, z92Var, 100663296, 200);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
