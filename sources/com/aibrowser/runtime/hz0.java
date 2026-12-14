package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hz0 {
    public final String a;
    public final boolean b;
    public final lz0 c;
    public final boolean d;
    public final String e;

    public hz0(String str, boolean z, lz0 lz0Var, boolean z2, String str2) {
        str.getClass();
        lz0Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = z;
        this.c = lz0Var;
        this.d = z2;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hz0)) {
            return false;
        }
        hz0 hz0Var = (hz0) obj;
        return qp2.o(this.a, hz0Var.a) && this.b == hz0Var.b && this.c == hz0Var.c && this.d == hz0Var.d && qp2.o(this.e, hz0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + gt2.f((this.c.hashCode() + gt2.f(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnectorEditorState(endpoint=");
        sb.append(this.a);
        sb.append(", consent=");
        sb.append(this.b);
        sb.append(", setup=");
        sb.append(this.c);
        sb.append(", authenticationEnabled=");
        sb.append(this.d);
        sb.append(", bearerToken=");
        return ps4.n(sb, this.e, ")");
    }
}
