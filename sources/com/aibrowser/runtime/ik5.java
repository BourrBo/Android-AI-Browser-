package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/ik5;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/lk5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ik5 extends sq3 {
    public final boolean k;
    public final gt3 l;
    public final pk2 m;
    public final boolean n;
    public final z72 o;

    public ik5(boolean z, gt3 gt3Var, pk2 pk2Var, boolean z2, z72 z72Var) {
        this.k = z;
        this.l = gt3Var;
        this.m = pk2Var;
        this.n = z2;
        this.o = z72Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        lk5 lk5Var = new lk5(this.l, this.m, false, this.n, null, null, this.o);
        lk5Var.W = this.k;
        return lk5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        lk5 lk5Var = (lk5) kq3Var;
        boolean z = lk5Var.W;
        boolean z2 = this.k;
        if (z != z2) {
            lk5Var.W = z2;
            hw2.q(lk5Var);
        }
        lk5Var.o1(this.l, this.m, false, this.n, null, null, this.o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ik5.class != obj.getClass()) {
            return false;
        }
        ik5 ik5Var = (ik5) obj;
        return this.k == ik5Var.k && qp2.o(this.l, ik5Var.l) && qp2.o(this.m, ik5Var.m) && this.n == ik5Var.n && this.o == ik5Var.o;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.k) * 31;
        gt3 gt3Var = this.l;
        int iHashCode2 = (iHashCode + (gt3Var != null ? gt3Var.hashCode() : 0)) * 31;
        pk2 pk2Var = this.m;
        return this.o.hashCode() + gt2.f(gt2.f((iHashCode2 + (pk2Var != null ? pk2Var.hashCode() : 0)) * 31, 31, false), 961, this.n);
    }
}
