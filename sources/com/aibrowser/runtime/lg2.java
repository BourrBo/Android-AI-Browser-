package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lg2 implements w53 {
    public final p96 k;
    public final int l;
    public final yf6 m;
    public final z72 n;

    public lg2(p96 p96Var, int i, yf6 yf6Var, z72 z72Var) {
        this.k = p96Var;
        this.l = i;
        this.m = yf6Var;
        this.n = z72Var;
    }

    @Override // com.aibrowser.runtime.w53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        long j2;
        if (vl3Var.w(tz0.g(j)) < tz0.h(j)) {
            j2 = j;
        } else {
            j2 = j;
            j = tz0.a(j2, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        um4 um4VarF = vl3Var.F(j);
        int iMin = Math.min(um4VarF.k, tz0.h(j2));
        return cm3Var.Z(iMin, um4VarF.l, mq1.k, new nd1((byte) 1, iMin, this, cm3Var, um4VarF));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof lg2) {
            lg2 lg2Var = (lg2) obj;
            if (this.k == lg2Var.k && this.l == lg2Var.l && this.m.equals(lg2Var.m) && qp2.o(this.n, lg2Var.n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.n.hashCode() + ((this.m.hashCode() + ps4.b(this.l, this.k.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.k + ", cursorOffset=" + this.l + ", transformedText=" + this.m + ", textLayoutResultProvider=" + this.n + ")";
    }
}
