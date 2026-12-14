package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fg4 {
    public final String a;
    public final hj2 b;
    public final boolean c;
    public final z72 d;

    public fg4(String str, hj2 hj2Var, boolean z, z72 z72Var) {
        str.getClass();
        z72Var.getClass();
        this.a = str;
        this.b = hj2Var;
        this.c = z;
        this.d = z72Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fg4)) {
            return false;
        }
        fg4 fg4Var = (fg4) obj;
        return qp2.o(this.a, fg4Var.a) && qp2.o(this.b, fg4Var.b) && this.c == fg4Var.c && qp2.o(this.d, fg4Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + gt2.f((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "PageMenuAction(label=" + this.a + ", icon=" + this.b + ", isEnabled=" + this.c + ", onClick=" + this.d + ")";
    }
}
