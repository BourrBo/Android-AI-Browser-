package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pj2 implements k82 {
    public final /* synthetic */ String k;
    public final /* synthetic */ List l;
    public final /* synthetic */ int m;
    public final /* synthetic */ boolean n;

    public /* synthetic */ pj2(String str, List list, int i, boolean z) {
        this.k = str;
        this.l = list;
        this.m = i;
        this.n = z;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        k76 k76Var = (k76) obj;
        zb6 zb6Var = k76Var.q;
        String str = this.k;
        List list = this.l;
        if (zb6Var != null) {
            long j = zb6Var.a;
            int i = (int) (j >> 32);
            hl8.b(k76Var, i, (int) (j & 4294967295L), str);
            if (str.length() > 0) {
                k76Var.e(i, str.length() + i, list);
            }
        } else {
            int iG = zb6.g(k76Var.p);
            hl8.b(k76Var, iG, zb6.f(k76Var.p), str);
            if (str.length() > 0) {
                k76Var.e(iG, str.length() + iG, list);
            }
        }
        int iG2 = zb6.g(k76Var.p);
        int i2 = this.m;
        int length = i2 > 0 ? (iG2 + i2) - 1 : (iG2 + i2) - str.length();
        k76Var.n = this.n;
        int iO = et2.o(length, 0, k76Var.l.length());
        k76Var.g(fo2.d(iO, iO));
        return nm6.a;
    }
}
