package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fv5 implements o82 {
    public final /* synthetic */ o82 k;
    public final /* synthetic */ mv0 l;
    public final /* synthetic */ o82 m;
    public final /* synthetic */ jc6 n;
    public final /* synthetic */ long o;
    public final /* synthetic */ long p;

    public fv5(o82 o82Var, mv0 mv0Var, o82 o82Var2, jc6 jc6Var, long j, long j2) {
        this.k = o82Var;
        this.l = mv0Var;
        this.m = o82Var2;
        this.n = jc6Var;
        this.o = j;
        this.p = j2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            z92Var.W(-168976609);
            hv7.a(this.l, this.k, this.m, this.n, this.o, this.p, z92Var, 0);
            z92Var.p(false);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
