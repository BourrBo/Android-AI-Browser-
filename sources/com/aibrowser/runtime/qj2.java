package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qj2 implements k82 {
    public final /* synthetic */ String k;
    public final /* synthetic */ int l;
    public final /* synthetic */ boolean m;

    public /* synthetic */ qj2(String str, int i, boolean z) {
        this.k = str;
        this.l = i;
        this.m = z;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        k76 k76Var = (k76) obj;
        zb6 zb6Var = k76Var.q;
        String str = this.k;
        if (zb6Var != null) {
            long j = zb6Var.a;
            hl8.b(k76Var, (int) (j >> 32), (int) (j & 4294967295L), str);
        } else {
            hl8.b(k76Var, zb6.g(k76Var.p), zb6.f(k76Var.p), str);
        }
        int iG = zb6.g(k76Var.p);
        int i = this.l;
        int length = i > 0 ? (iG + i) - 1 : (iG + i) - str.length();
        k76Var.n = this.m;
        int iO = et2.o(length, 0, k76Var.l.length());
        k76Var.g(fo2.d(iO, iO));
        return nm6.a;
    }
}
