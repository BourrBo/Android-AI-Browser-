package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ch4 {
    public final List a;
    public final Integer b;
    public final kg4 c;
    public final int d;

    public ch4(List list, Integer num, kg4 kg4Var, int i) {
        this.a = list;
        this.b = num;
        this.c = kg4Var;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ch4)) {
            return false;
        }
        ch4 ch4Var = (ch4) obj;
        return this.a.equals(ch4Var.a) && qp2.o(this.b, ch4Var.b) && this.c == ch4Var.c && this.d == ch4Var.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        Integer num = this.b;
        return Integer.hashCode(this.d) + this.c.hashCode() + iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "PagingState(pages=" + this.a + ", anchorPosition=" + this.b + ", config=" + this.c + ", leadingPlaceholderCount=" + this.d + ')';
    }
}
