package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xf5 {
    public final String a;
    public final String b;
    public final String c;
    public final Set d;
    public final Set e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final long i;
    public final long j;

    public xf5(String str, String str2, String str3, Set set, Set set2, boolean z, boolean z2, long j, long j2, long j3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = set;
        this.e = set2;
        this.f = z;
        this.g = z2;
        this.h = j;
        this.i = j2;
        this.j = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xf5)) {
            return false;
        }
        xf5 xf5Var = (xf5) obj;
        return qp2.o(this.a, xf5Var.a) && qp2.o(this.b, xf5Var.b) && qp2.o(this.c, xf5Var.c) && this.d.equals(xf5Var.d) && this.e.equals(xf5Var.e) && this.f == xf5Var.f && this.g == xf5Var.g && this.h == xf5Var.h && this.i == xf5Var.i && this.j == xf5Var.j;
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + gt2.g(this.i, gt2.g(this.h, gt2.f(gt2.f((this.e.hashCode() + ((this.d.hashCode() + ps4.c(ps4.c(this.a.hashCode() * 31, this.b, 31), this.c, 31)) * 31)) * 31, 31, this.f), 31, this.g), 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("SearchConnectorConfiguration(id=", this.a, ", name=", this.b, ", baseUrl=");
        sbR.append(this.c);
        sbR.append(", categories=");
        sbR.append(this.d);
        sbR.append(", certificatePins=");
        sbR.append(this.e);
        sbR.append(", authenticated=");
        sbR.append(this.f);
        sbR.append(", enabled=");
        sbR.append(this.g);
        sbR.append(", consentedAt=");
        sbR.append(this.h);
        sbR.append(", createdAt=");
        sbR.append(this.i);
        sbR.append(", updatedAt=");
        sbR.append(this.j);
        sbR.append(")");
        return sbR.toString();
    }
}
