package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tk6 {
    public final h42 a;
    public final k52 b;
    public final int c;
    public final int d;
    public final Object e;

    public tk6(h42 h42Var, k52 k52Var, int i, int i2, Object obj) {
        this.a = h42Var;
        this.b = k52Var;
        this.c = i;
        this.d = i2;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tk6)) {
            return false;
        }
        tk6 tk6Var = (tk6) obj;
        return qp2.o(this.a, tk6Var.a) && qp2.o(this.b, tk6Var.b) && this.c == tk6Var.c && this.d == tk6Var.d && qp2.o(this.e, tk6Var.e);
    }

    public final int hashCode() {
        h42 h42Var = this.a;
        int iB = ps4.b(this.d, ps4.b(this.c, (((h42Var == null ? 0 : h42Var.hashCode()) * 31) + this.b.k) * 31, 31), 31);
        Object obj = this.e;
        return iB + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        String str2 = "Invalid";
        int i = this.c;
        if (i == 0) {
            str = sb4.z0;
        } else {
            str = i == 1 ? "Italic" : "Invalid";
        }
        int i2 = this.d;
        if (i2 == 0) {
            str2 = "None";
        } else if (i2 == 1) {
            str2 = "Weight";
        } else if (i2 == 2) {
            str2 = "Style";
        } else if (i2 == 65535) {
            str2 = "All";
        }
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.a);
        sb.append(", fontWeight=");
        sb.append(this.b);
        sb.append(", fontStyle=");
        l8.o(sb, str, ", fontSynthesis=", str2, ", resourceLoaderCacheKey=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
