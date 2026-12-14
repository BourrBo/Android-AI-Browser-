package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ux1 {
    public final String a;
    public final String b;
    public final mf5 c;
    public final ji5 d;
    public final String e;
    public final List f;
    public final ob5 g;

    public ux1(String str, String str2, mf5 mf5Var, ji5 ji5Var, String str3, List list, ob5 ob5Var) {
        str.getClass();
        str2.getClass();
        mf5Var.getClass();
        ji5Var.getClass();
        list.getClass();
        ob5Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = mf5Var;
        this.d = ji5Var;
        this.e = str3;
        this.f = list;
        this.g = ob5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ux1)) {
            return false;
        }
        ux1 ux1Var = (ux1) obj;
        return qp2.o(this.a, ux1Var.a) && qp2.o(this.b, ux1Var.b) && this.c == ux1Var.c && this.d == ux1Var.d && this.e.equals(ux1Var.e) && qp2.o(this.f, ux1Var.f) && this.g == ux1Var.g;
    }

    public final int hashCode() {
        return this.g.hashCode() + gt2.e(ps4.c((this.d.hashCode() + ((this.c.hashCode() + ps4.c(this.a.hashCode() * 31, this.b, 31)) * 31)) * 31, this.e, 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("FederatedSearchRequest(endpoint=", this.a, ", query=", this.b, ", category=");
        sbR.append(this.c);
        sbR.append(", timeRange=");
        sbR.append(this.d);
        sbR.append(", language=");
        sbR.append(this.e);
        sbR.append(", connectors=");
        sbR.append(this.f);
        sbR.append(", safeSearch=");
        sbR.append(this.g);
        sbR.append(")");
        return sbR.toString();
    }
}
