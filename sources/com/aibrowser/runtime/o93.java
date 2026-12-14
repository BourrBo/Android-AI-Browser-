package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/o93;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/r93;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class o93 extends sq3 {
    public final s93 k;
    public final q70 l;
    public final c74 m;

    public o93(s93 s93Var, q70 q70Var, c74 c74Var) {
        this.k = s93Var;
        this.l = q70Var;
        this.m = c74Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        r93 r93Var = new r93();
        r93Var.y = this.k;
        r93Var.z = this.l;
        r93Var.A = this.m;
        return r93Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        r93 r93Var = (r93) kq3Var;
        r93Var.y = this.k;
        r93Var.z = this.l;
        r93Var.A = this.m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o93)) {
            return false;
        }
        o93 o93Var = (o93) obj;
        return qp2.o(this.k, o93Var.k) && qp2.o(this.l, o93Var.l) && this.m == o93Var.m;
    }

    public final int hashCode() {
        return this.m.hashCode() + gt2.f((this.l.hashCode() + (this.k.hashCode() * 31)) * 31, 31, false);
    }
}
