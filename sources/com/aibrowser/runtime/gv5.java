package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gv5 implements o82 {
    public final /* synthetic */ o82 k;
    public final /* synthetic */ mv0 l;
    public final /* synthetic */ o82 m;
    public final /* synthetic */ long n;
    public final /* synthetic */ long o;

    public gv5(o82 o82Var, mv0 mv0Var, o82 o82Var2, long j, long j2) {
        this.k = o82Var;
        this.l = mv0Var;
        this.m = o82Var2;
        this.n = j;
        this.o = j2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            b91.f(mb6.a.a(bl6.a(qt7.h, z92Var)), ds3.e0(969655473, new fv5(this.k, this.l, this.m, bl6.a(qt7.b, z92Var), this.n, this.o), z92Var), z92Var, 56);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
