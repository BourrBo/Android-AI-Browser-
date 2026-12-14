package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vc0 {
    public final List a;
    public final List b;
    public final String c;
    public final List d;

    public vc0(List list, List list2, String str, List list3) {
        list2.getClass();
        list3.getClass();
        this.a = list;
        this.b = list2;
        this.c = str;
        this.d = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vc0)) {
            return false;
        }
        vc0 vc0Var = (vc0) obj;
        return qp2.o(this.a, vc0Var.a) && qp2.o(this.b, vc0Var.b) && qp2.o(this.c, vc0Var.c) && qp2.o(this.d, vc0Var.d);
    }

    public final int hashCode() {
        int iE = gt2.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return this.d.hashCode() + ((iE + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "BrowserSession(tabs=" + this.a + ", groups=" + this.b + ", activeTabId=" + this.c + ", recentlyClosed=" + this.d + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ vc0() {
        lq1 lq1Var = lq1.k;
        this(lq1Var, lq1Var, null, lq1Var);
    }
}
