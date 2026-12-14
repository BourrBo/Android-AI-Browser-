package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ty3 {
    public final String a;
    public final String b;
    public final sy3 c;
    public final cx1 d;

    public ty3(String str, String str2, sy3 sy3Var, cx1 cx1Var) {
        this.a = str;
        this.b = str2;
        this.c = sy3Var;
        this.d = cx1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ty3)) {
            return false;
        }
        ty3 ty3Var = (ty3) obj;
        return qp2.o(this.a, ty3Var.a) && qp2.o(this.b, ty3Var.b) && qp2.o(this.c, ty3Var.c) && qp2.o(this.d, ty3Var.d);
    }

    public final int hashCode() {
        return this.d.a.hashCode() + ((this.c.a.hashCode() + ps4.c(this.a.hashCode() * 31, this.b, 31)) * 961);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("NetworkRequest(url=", this.a, ", method=", this.b, ", headers=");
        sbR.append(this.c);
        sbR.append(", body=null, extras=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
