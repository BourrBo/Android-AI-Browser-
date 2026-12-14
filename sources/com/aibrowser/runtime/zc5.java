package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zc5 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ o82 l;
    public final /* synthetic */ mv0 m;
    public final /* synthetic */ o82 n;
    public final /* synthetic */ o82 o;
    public final /* synthetic */ pu3 p;
    public final /* synthetic */ o82 q;

    /* JADX WARN: Multi-variable type inference failed */
    public zc5(int i, o82 o82Var, mv0 mv0Var, o82 o82Var2, o82 o82Var3, pu3 pu3Var, o82 o82Var4) {
        this.k = i;
        this.l = o82Var;
        this.m = mv0Var;
        this.n = o82Var2;
        this.o = o82Var3;
        this.p = pu3Var;
        this.q = o82Var4;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            hw2.c(this.k, this.l, this.m, this.n, this.o, this.p, this.q, z92Var, 0);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
