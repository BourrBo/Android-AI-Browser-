package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/pe5;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/af5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class pe5 extends sq3 {
    public final bf5 k;
    public final c74 l;
    public final boolean m;
    public final boolean n;
    public final gt3 o;

    public pe5(bf5 bf5Var, c74 c74Var, boolean z, boolean z2, gt3 gt3Var) {
        this.k = bf5Var;
        this.l = c74Var;
        this.m = z;
        this.n = z2;
        this.o = gt3Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new af5(null, null, null, this.o, this.l, this.k, this.m, this.n);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        ((af5) kq3Var).A1(null, null, null, this.o, this.l, this.k, this.m, this.n);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pe5)) {
            return false;
        }
        pe5 pe5Var = (pe5) obj;
        return qp2.o(this.k, pe5Var.k) && this.l == pe5Var.l && this.m == pe5Var.m && this.n == pe5Var.n && qp2.o(this.o, pe5Var.o);
    }

    public final int hashCode() {
        int iF = gt2.f(gt2.f((this.l.hashCode() + (this.k.hashCode() * 31)) * 961, 31, this.m), 961, this.n);
        gt3 gt3Var = this.o;
        return (iF + (gt3Var != null ? gt3Var.hashCode() : 0)) * 31;
    }
}
