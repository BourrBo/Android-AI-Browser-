package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p02 {
    public final float a;
    public final float b;
    public final long c;

    public p02(float f, float f2, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p02)) {
            return false;
        }
        p02 p02Var = (p02) obj;
        return Float.compare(this.a, p02Var.a) == 0 && Float.compare(this.b, p02Var.b) == 0 && this.c == p02Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + l8.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbO = ps4.o("FlingInfo(initialVelocity=", this.a, ", distance=", this.b, ", duration=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }
}
