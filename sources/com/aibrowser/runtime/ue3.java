package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ue3 extends ve3 {
    public final String a;
    public final tb6 b;

    public ue3(String str, tb6 tb6Var) {
        this.a = str;
        this.b = tb6Var;
    }

    public final tb6 a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ue3)) {
            return false;
        }
        ue3 ue3Var = (ue3) obj;
        return this.a.equals(ue3Var.a) && qp2.o(this.b, ue3Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        tb6 tb6Var = this.b;
        return (iHashCode + (tb6Var != null ? tb6Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return ps4.l("LinkAnnotation.Url(url=", this.a, ")");
    }
}
