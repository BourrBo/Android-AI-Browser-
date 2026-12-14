package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/ra3;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/va3;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ra3 extends sq3 {
    public final z72 k;
    public final oa3 l;
    public final c74 m;
    public final boolean n;

    public ra3(z72 z72Var, oa3 oa3Var, c74 c74Var, boolean z) {
        this.k = z72Var;
        this.l = oa3Var;
        this.m = c74Var;
        this.n = z;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new va3(this.k, this.l, this.m, this.n);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        va3 va3Var = (va3) kq3Var;
        va3Var.y = this.k;
        va3Var.z = this.l;
        c74 c74Var = va3Var.A;
        c74 c74Var2 = this.m;
        if (c74Var != c74Var2) {
            va3Var.A = c74Var2;
            hw2.q(va3Var);
        }
        boolean z = va3Var.B;
        boolean z2 = this.n;
        if (z == z2) {
            return;
        }
        va3Var.B = z2;
        va3Var.e1();
        hw2.q(va3Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra3)) {
            return false;
        }
        ra3 ra3Var = (ra3) obj;
        return this.k == ra3Var.k && qp2.o(this.l, ra3Var.l) && this.m == ra3Var.m && this.n == ra3Var.n;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + gt2.f((this.m.hashCode() + ((this.l.hashCode() + (this.k.hashCode() * 31)) * 31)) * 31, 31, this.n);
    }
}
