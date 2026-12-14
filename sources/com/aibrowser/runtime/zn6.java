package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zn6 {
    public final String a;
    public final String b;
    public final String c;

    public zn6(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zn6)) {
            return false;
        }
        zn6 zn6Var = (zn6) obj;
        return this.a.equals(zn6Var.a) && this.b.equals(zn6Var.b) && this.c.equals(zn6Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ps4.c(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return ps4.n(ps4.r("Valid(scheme=", this.a, ", unicodeHost=", this.b, ", asciiHost="), this.c, ")");
    }
}
