package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jl4 implements ll4 {
    public final String a;
    public final String b;
    public final String c;

    public jl4(String str, String str2, String str3) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jl4)) {
            return false;
        }
        jl4 jl4Var = (jl4) obj;
        return this.a.equals(jl4Var.a) && qp2.o(this.b, jl4Var.b) && this.c.equals(jl4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ps4.c(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return ps4.n(ps4.r("Local(contentUri=", this.a, ", mimeType=", this.b, ", displayName="), this.c, ")");
    }
}
