package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nf5 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public nf5(int i, String str, String str2, String str3) {
        str3.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nf5)) {
            return false;
        }
        nf5 nf5Var = (nf5) obj;
        return this.a == nf5Var.a && this.b.equals(nf5Var.b) && this.c.equals(nf5Var.c) && qp2.o(this.d, nf5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ps4.c(ps4.c(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        return "SearchCitation(number=" + this.a + ", title=" + this.b + ", url=" + this.c + ", excerpt=" + this.d + ")";
    }
}
