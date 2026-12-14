package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ip0 implements o82 {
    public final /* synthetic */ mv0 k;
    public final /* synthetic */ jc6 l;
    public final /* synthetic */ long m;
    public final /* synthetic */ ap0 n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ float p;
    public final /* synthetic */ se4 q;

    public ip0(mv0 mv0Var, jc6 jc6Var, long j, ap0 ap0Var, boolean z, float f, se4 se4Var) {
        this.k = mv0Var;
        this.l = jc6Var;
        this.m = j;
        this.n = ap0Var;
        this.o = z;
        this.p = f;
        this.q = se4Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            ap0 ap0Var = this.n;
            boolean z = this.o;
            lp0.c(this.k, this.l, this.m, z ? ap0Var.c : ap0Var.g, z ? ap0Var.d : ap0Var.h, this.p, this.q, z92Var, 24576);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
