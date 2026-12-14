package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ou6 {
    public final String a;
    public final String b;
    public final int c;

    public ou6(String str, int i, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ou6)) {
            return false;
        }
        ou6 ou6Var = (ou6) obj;
        return this.a.equals(ou6Var.a) && this.b.equals(ou6Var.b) && this.c == ou6Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ps4.c(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return gt2.k(ps4.r("WebOrigin(scheme=", this.a, ", host=", this.b, ", port="), this.c, ")");
    }
}
