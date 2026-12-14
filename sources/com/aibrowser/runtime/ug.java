package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ug implements o82 {
    public final /* synthetic */ lq3 k;
    public final /* synthetic */ lu3 l;
    public final /* synthetic */ ku3 m;
    public final /* synthetic */ le5 n;
    public final /* synthetic */ bq5 o;
    public final /* synthetic */ long p;
    public final /* synthetic */ float q;
    public final /* synthetic */ mv0 r;

    public ug(lq3 lq3Var, lu3 lu3Var, ku3 ku3Var, le5 le5Var, bq5 bq5Var, long j, float f, mv0 mv0Var) {
        this.k = lq3Var;
        this.l = lu3Var;
        this.m = ku3Var;
        this.n = le5Var;
        this.o = bq5Var;
        this.p = j;
        this.q = f;
        this.r = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            nn7.a(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, z92Var, 384);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
