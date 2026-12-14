package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lr6 implements w53 {
    public final p96 k;
    public final int l;
    public final yf6 m;
    public final z72 n;

    public lr6(p96 p96Var, int i, yf6 yf6Var, z72 z72Var) {
        this.k = p96Var;
        this.l = i;
        this.m = yf6Var;
        this.n = z72Var;
    }

    @Override // com.aibrowser.runtime.w53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        um4 um4VarF = vl3Var.F(tz0.a(j, 0, 0, 0, Integer.MAX_VALUE, 7));
        int iMin = Math.min(um4VarF.l, tz0.g(j));
        return cm3Var.Z(um4VarF.k, iMin, mq1.k, new fe5(this, um4VarF, iMin));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof lr6) {
            lr6 lr6Var = (lr6) obj;
            if (this.k == lr6Var.k && this.l == lr6Var.l && this.m.equals(lr6Var.m) && qp2.o(this.n, lr6Var.n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.n.hashCode() + ((this.m.hashCode() + ps4.b(this.l, this.k.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.k + ", cursorOffset=" + this.l + ", transformedText=" + this.m + ", textLayoutResultProvider=" + this.n + ")";
    }
}
