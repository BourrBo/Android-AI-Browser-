package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r74 implements p82 {
    public final /* synthetic */ bb6 k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ st6 n;
    public final /* synthetic */ gt3 o;
    public final /* synthetic */ o82 p;
    public final /* synthetic */ o82 q;
    public final /* synthetic */ o82 r;
    public final /* synthetic */ m76 s;
    public final /* synthetic */ bq5 t;

    public r74(bb6 bb6Var, boolean z, boolean z2, st6 st6Var, gt3 gt3Var, o82 o82Var, o82 o82Var2, o82 o82Var3, m76 m76Var, bq5 bq5Var) {
        this.k = bb6Var;
        this.l = z;
        this.m = z2;
        this.n = st6Var;
        this.o = gt3Var;
        this.p = o82Var;
        this.q = o82Var2;
        this.r = o82Var3;
        this.s = m76Var;
        this.t = bq5Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        o82 o82Var = (o82) obj;
        z92 z92Var = (z92) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= z92Var.h(o82Var) ? 4 : 2;
        }
        if (z92Var.N(iIntValue & 1, (iIntValue & 19) != 18)) {
            es3 es3Var = es3.p;
            String str = this.k.a.l;
            bq5 bq5Var = this.t;
            int i = iIntValue;
            boolean z = this.l;
            gt3 gt3Var = this.o;
            m76 m76Var = this.s;
            es3Var.l(str, o82Var, z, this.m, this.n, gt3Var, false, null, this.p, this.q, this.r, null, m76Var, null, ds3.e0(1409265477, new un3(z, gt3Var, m76Var, bq5Var), z92Var), z92Var, (i << 3) & 112);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
