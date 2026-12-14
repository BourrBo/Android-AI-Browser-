package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/md6;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/pd6;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class md6 extends sq3 {
    public final gt3 k;
    public final boolean l;
    public final qx5 m;

    public md6(gt3 gt3Var, boolean z, qx5 qx5Var) {
        this.k = gt3Var;
        this.l = z;
        this.m = qx5Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        pd6 pd6Var = new pd6();
        pd6Var.y = this.k;
        pd6Var.z = this.l;
        pd6Var.A = this.m;
        pd6Var.E = Float.NaN;
        pd6Var.F = Float.NaN;
        return pd6Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        pd6 pd6Var = (pd6) kq3Var;
        pd6Var.y = this.k;
        boolean z = pd6Var.z;
        boolean z2 = this.l;
        if (z != z2) {
            ip2.y(pd6Var);
        }
        pd6Var.z = z2;
        pd6Var.A = this.m;
        if (pd6Var.D == null && !Float.isNaN(pd6Var.F)) {
            pd6Var.D = t60.c(pd6Var.F);
        }
        if (pd6Var.C != null || Float.isNaN(pd6Var.E)) {
            return;
        }
        pd6Var.C = t60.c(pd6Var.E);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md6)) {
            return false;
        }
        md6 md6Var = (md6) obj;
        return qp2.o(this.k, md6Var.k) && this.l == md6Var.l && this.m.equals(md6Var.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + gt2.f(this.k.hashCode() * 31, 31, this.l);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.k + ", checked=" + this.l + ", animationSpec=" + this.m + ')';
    }
}
