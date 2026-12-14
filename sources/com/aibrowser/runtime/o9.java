package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o9 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;

    public o9(String str, String str2, String str3, boolean z) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o9)) {
            return false;
        }
        o9 o9Var = (o9) obj;
        return qp2.o(this.a, o9Var.a) && qp2.o(this.b, o9Var.b) && this.c.equals(o9Var.c) && this.d == o9Var.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.d) + ps4.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, this.c, 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("AiPageContext(title=", this.a, ", sourceUrl=", this.b, ", content=");
        sbR.append(this.c);
        sbR.append(", isPrivate=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
