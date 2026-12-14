package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/wq0;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/zq0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class wq0 extends sq3 {
    public final gt3 k;
    public final pk2 l;
    public final boolean m;
    public final boolean n;
    public final String o;
    public final l75 p;
    public final z72 q;

    public wq0(gt3 gt3Var, pk2 pk2Var, boolean z, boolean z2, String str, l75 l75Var, z72 z72Var) {
        this.k = gt3Var;
        this.l = pk2Var;
        this.m = z;
        this.n = z2;
        this.o = str;
        this.p = l75Var;
        this.q = z72Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new zq0(this.k, this.l, this.m, this.n, this.o, this.p, this.q);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ((zq0) kq3Var).o1(this.k, this.l, this.m, this.n, this.o, this.p, this.q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wq0.class != obj.getClass()) {
            return false;
        }
        wq0 wq0Var = (wq0) obj;
        return qp2.o(this.k, wq0Var.k) && qp2.o(this.l, wq0Var.l) && this.m == wq0Var.m && this.n == wq0Var.n && qp2.o(this.o, wq0Var.o) && qp2.o(this.p, wq0Var.p) && this.q == wq0Var.q;
    }

    public final int hashCode() {
        gt3 gt3Var = this.k;
        int iHashCode = (gt3Var != null ? gt3Var.hashCode() : 0) * 31;
        pk2 pk2Var = this.l;
        int iF = gt2.f(gt2.f((iHashCode + (pk2Var != null ? pk2Var.hashCode() : 0)) * 31, 31, this.m), 31, this.n);
        String str = this.o;
        int iHashCode2 = (iF + (str != null ? str.hashCode() : 0)) * 31;
        l75 l75Var = this.p;
        return this.q.hashCode() + ((iHashCode2 + (l75Var != null ? Integer.hashCode(l75Var.a) : 0)) * 31);
    }
}
