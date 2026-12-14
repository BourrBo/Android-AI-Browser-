package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/gh6;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/hh6;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class gh6 extends sq3 {
    public final ke6 k;
    public final gt3 l;
    public final pk2 m;
    public final boolean n;
    public final l75 o;
    public final z72 p;

    public gh6(ke6 ke6Var, gt3 gt3Var, pk2 pk2Var, boolean z, l75 l75Var, z72 z72Var) {
        this.k = ke6Var;
        this.l = gt3Var;
        this.m = pk2Var;
        this.n = z;
        this.o = l75Var;
        this.p = z72Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        hh6 hh6Var = new hh6(this.l, this.m, false, this.n, null, this.o, this.p);
        hh6Var.W = this.k;
        return hh6Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        hh6 hh6Var = (hh6) kq3Var;
        ke6 ke6Var = hh6Var.W;
        ke6 ke6Var2 = this.k;
        if (ke6Var != ke6Var2) {
            hh6Var.W = ke6Var2;
            hw2.q(hh6Var);
        }
        hh6Var.o1(this.l, this.m, false, this.n, null, this.o, this.p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gh6.class != obj.getClass()) {
            return false;
        }
        gh6 gh6Var = (gh6) obj;
        return this.k == gh6Var.k && qp2.o(this.l, gh6Var.l) && qp2.o(this.m, gh6Var.m) && this.n == gh6Var.n && this.o.equals(gh6Var.o) && this.p == gh6Var.p;
    }

    public final int hashCode() {
        int iHashCode = this.k.hashCode() * 31;
        gt3 gt3Var = this.l;
        int iHashCode2 = (iHashCode + (gt3Var != null ? gt3Var.hashCode() : 0)) * 31;
        pk2 pk2Var = this.m;
        return this.p.hashCode() + ps4.b(this.o.a, gt2.f(gt2.f((iHashCode2 + (pk2Var != null ? pk2Var.hashCode() : 0)) * 31, 31, false), 31, this.n), 31);
    }
}
