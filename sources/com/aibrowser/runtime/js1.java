package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class js1 {
    public final String a;
    public final String b;
    public final boolean c;
    public final lv3 d;
    public final d55 e;

    public js1(String str, String str2, boolean z, lv3 lv3Var, d55 d55Var) {
        d55Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = lv3Var;
        this.e = d55Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof js1)) {
            return false;
        }
        js1 js1Var = (js1) obj;
        return qp2.o(this.a, js1Var.a) && qp2.o(this.b, js1Var.b) && this.c == js1Var.c && qp2.o(this.d, js1Var.d) && qp2.o(this.e, js1Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iF = gt2.f((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.c);
        lv3 lv3Var = this.d;
        return this.e.hashCode() + ((iF + (lv3Var != null ? lv3Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("EndpointState(endpoint=", this.a, ", draft=", this.b, ", hasError=");
        sbR.append(this.c);
        sbR.append(", nativeRequest=");
        sbR.append(this.d);
        sbR.append(", research=");
        sbR.append(this.e);
        sbR.append(")");
        return sbR.toString();
    }
}
