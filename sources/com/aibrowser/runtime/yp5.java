package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class yp5 {
    public static final yp5 d = new yp5(0.0f, rl3.d(4278190080L), 0);
    public final long a;
    public final long b;
    public final float c;

    public yp5(float f, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yp5)) {
            return false;
        }
        yp5 yp5Var = (yp5) obj;
        long j = yp5Var.a;
        int i = ps0.h;
        return pl6.a(this.a, j) && c34.b(this.b, yp5Var.b) && this.c == yp5Var.c;
    }

    public final int hashCode() {
        int i = ps0.h;
        return Float.hashCode(this.c) + gt2.g(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("Shadow(color=", ps0.h(this.a), ", offset=", c34.h(this.b), ", blurRadius=");
        sbR.append(this.c);
        sbR.append(")");
        return sbR.toString();
    }
}
