package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c54 {
    public final String a;
    public final String b;
    public final String c;

    public c54(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c54)) {
            return false;
        }
        c54 c54Var = (c54) obj;
        return qp2.o(this.a, c54Var.a) && qp2.o(this.b, c54Var.b) && qp2.o(this.c, c54Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ps4.c(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return ps4.n(ps4.r("OpenTabSearchMatch(id=", this.a, ", title=", this.b, ", url="), this.c, ")");
    }
}
