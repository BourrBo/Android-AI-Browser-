package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lf3 implements o82 {
    public final /* synthetic */ o82 k;
    public final /* synthetic */ o82 l;
    public final /* synthetic */ mv0 m;
    public final /* synthetic */ o82 n;
    public final /* synthetic */ o82 o;

    public lf3(mv0 mv0Var, mv0 mv0Var2, mv0 mv0Var3, mv0 mv0Var4, mv0 mv0Var5) {
        this.k = mv0Var;
        this.l = mv0Var2;
        this.m = mv0Var3;
        this.n = mv0Var4;
        this.o = mv0Var5;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            vp8.b(this.k, this.l, this.m, this.n, this.o, z92Var, 384);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
