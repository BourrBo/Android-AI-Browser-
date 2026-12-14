package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class qq4 {
    public static final pq4 Companion = new pq4();
    public static final b73[] h;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;
    public final List g;

    static {
        nq4 nq4Var = new nq4((byte) 0);
        fc3 fc3Var = fc3.k;
        h = new b73[]{hw2.t(fc3Var, nq4Var), hw2.t(fc3Var, new nq4((byte) 1)), hw2.t(fc3Var, new nq4((byte) 2)), hw2.t(fc3Var, new nq4((byte) 3)), hw2.t(fc3Var, new nq4((byte) 4)), hw2.t(fc3Var, new nq4((byte) 5)), hw2.t(fc3Var, new nq4((byte) 6))};
    }

    public /* synthetic */ qq4(int i, List list, List list2, List list3, List list4, List list5, List list6, List list7) {
        int i2 = i & 1;
        lq1 lq1Var = lq1.k;
        if (i2 == 0) {
            this.a = lq1Var;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = lq1Var;
        } else {
            this.b = list2;
        }
        if ((i & 4) == 0) {
            this.c = lq1Var;
        } else {
            this.c = list3;
        }
        if ((i & 8) == 0) {
            this.d = lq1Var;
        } else {
            this.d = list4;
        }
        if ((i & 16) == 0) {
            this.e = lq1Var;
        } else {
            this.e = list5;
        }
        if ((i & 32) == 0) {
            this.f = lq1Var;
        } else {
            this.f = list6;
        }
        if ((i & 64) == 0) {
            this.g = lq1Var;
        } else {
            this.g = list7;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qq4)) {
            return false;
        }
        qq4 qq4Var = (qq4) obj;
        return qp2.o(this.a, qq4Var.a) && qp2.o(this.b, qq4Var.b) && qp2.o(this.c, qq4Var.c) && qp2.o(this.d, qq4Var.d) && qp2.o(this.e, qq4Var.e) && qp2.o(this.f, qq4Var.f) && qp2.o(this.g, qq4Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + gt2.e(gt2.e(gt2.e(gt2.e(gt2.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        return "PortableBrowserData(bookmarks=" + this.a + ", history=" + this.b + ", tabGroups=" + this.c + ", tabs=" + this.d + ", searchHistory=" + this.e + ", searchWorkspaces=" + this.f + ", webApps=" + this.g + ")";
    }

    public qq4(List list, List list2, List list3, List list4, List list5, List list6, ArrayList arrayList) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        list6.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        this.f = list6;
        this.g = arrayList;
    }
}
