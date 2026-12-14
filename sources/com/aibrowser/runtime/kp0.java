package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kp0 implements o82 {
    public final /* synthetic */ gk5 k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ mv0 n;
    public final /* synthetic */ jc6 o;
    public final /* synthetic */ float p;
    public final /* synthetic */ se4 q;

    public kp0(gk5 gk5Var, boolean z, boolean z2, mv0 mv0Var, jc6 jc6Var, float f, se4 se4Var) {
        this.k = gk5Var;
        this.l = z;
        this.m = z2;
        this.n = mv0Var;
        this.o = jc6Var;
        this.p = f;
        this.q = se4Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        long j;
        long j2;
        long j3;
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            gk5 gk5Var = this.k;
            boolean z = this.l;
            boolean z2 = this.m;
            if (z) {
                j = !z2 ? gk5Var.b : gk5Var.k;
            } else {
                j = gk5Var.f;
            }
            long j4 = j;
            if (z) {
                j2 = !z2 ? gk5Var.c : gk5Var.l;
            } else {
                j2 = gk5Var.g;
            }
            if (z) {
                j3 = !z2 ? gk5Var.d : gk5Var.m;
            } else {
                j3 = gk5Var.h;
            }
            lp0.a(this.n, this.o, j4, j2, j3, this.p, this.q, z92Var, 0);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
