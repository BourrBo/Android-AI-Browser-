package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xa implements o82 {
    public final /* synthetic */ o82 k;
    public final /* synthetic */ o82 l;
    public final /* synthetic */ bq5 m;
    public final /* synthetic */ long n;
    public final /* synthetic */ long o;
    public final /* synthetic */ long p;
    public final /* synthetic */ long q;
    public final /* synthetic */ o82 r;
    public final /* synthetic */ mv0 s;

    public xa(o82 o82Var, o82 o82Var2, bq5 bq5Var, long j, long j2, long j3, long j4, o82 o82Var3, mv0 mv0Var) {
        this.k = o82Var;
        this.l = o82Var2;
        this.m = bq5Var;
        this.n = j;
        this.o = j2;
        this.p = j3;
        this.q = j4;
        this.r = o82Var3;
        this.s = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            ya.a(ds3.e0(1367541877, new wa(this.r, this.s, (byte) 1), z92Var), null, this.k, this.l, this.m, this.n, ws0.e(gm7.a, z92Var), this.o, this.p, this.q, z92Var, 6);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
