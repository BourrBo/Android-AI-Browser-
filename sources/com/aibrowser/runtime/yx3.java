package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/yx3;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/by3;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class yx3 extends sq3 {
    public final ux3 k;
    public final xx3 l;

    public yx3(ux3 ux3Var, xx3 xx3Var) {
        this.k = ux3Var;
        this.l = xx3Var;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        return new by3(this.k, this.l);
    }

    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        by3 by3Var = (by3) kq3Var;
        by3Var.y = this.k;
        xx3 xx3Var = by3Var.z;
        if (xx3Var.a == by3Var) {
            xx3Var.a = null;
            xx3Var.d = null;
            xx3Var.c = t60.G;
        }
        xx3 xx3Var2 = this.l;
        if (xx3Var2 == null) {
            xx3Var = new xx3();
            by3Var.z = xx3Var;
        } else if (xx3Var2 != xx3Var) {
            by3Var.z = xx3Var2;
            xx3Var = xx3Var2;
        }
        if (by3Var.x) {
            xx3Var.a = by3Var;
            xx3Var.b = null;
            by3Var.A = null;
            xx3Var.c = new ai(by3Var, (byte) 20);
            xx3Var.d = by3Var.S0();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yx3)) {
            return false;
        }
        yx3 yx3Var = (yx3) obj;
        return qp2.o(yx3Var.k, this.k) && qp2.o(yx3Var.l, this.l);
    }

    public final int hashCode() {
        int iHashCode = this.k.hashCode() * 31;
        xx3 xx3Var = this.l;
        return iHashCode + (xx3Var != null ? xx3Var.hashCode() : 0);
    }
}
