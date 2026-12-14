package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/he6;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/je6;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class he6 extends sq3 {
    public final boolean k;
    public final gt3 l;
    public final boolean m;
    public final boolean n;
    public final l75 o;
    public final k82 p;

    public he6(boolean z, gt3 gt3Var, boolean z2, boolean z3, l75 l75Var, k82 k82Var) {
        this.k = z;
        this.l = gt3Var;
        this.m = z2;
        this.n = z3;
        this.o = l75Var;
        this.p = k82Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new je6(this.k, this.l, this.m, this.n, this.o, this.p);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        je6 je6Var = (je6) kq3Var;
        boolean z = je6Var.W;
        boolean z2 = this.k;
        if (z != z2) {
            je6Var.W = z2;
            hw2.q(je6Var);
        }
        je6Var.X = this.p;
        je6Var.o1(this.l, null, this.m, this.n, null, this.o, je6Var.Y);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || he6.class != obj.getClass()) {
            return false;
        }
        he6 he6Var = (he6) obj;
        return this.k == he6Var.k && qp2.o(this.l, he6Var.l) && this.m == he6Var.m && this.n == he6Var.n && this.o.equals(he6Var.o) && this.p == he6Var.p;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.k) * 31;
        gt3 gt3Var = this.l;
        return this.p.hashCode() + ps4.b(this.o.a, gt2.f(gt2.f((iHashCode + (gt3Var != null ? gt3Var.hashCode() : 0)) * 961, 31, this.m), 31, this.n), 31);
    }
}
