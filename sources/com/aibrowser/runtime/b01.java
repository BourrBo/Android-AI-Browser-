package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b01 {
    public final int a;
    public final long b;
    public final c01 c;
    public final ln3 d;

    public b01(int i, long j, c01 c01Var, ln3 ln3Var) {
        this.a = i;
        this.b = j;
        this.c = c01Var;
        this.d = ln3Var;
    }

    public final int a() {
        return this.a;
    }

    public final ln3 b() {
        return this.d;
    }

    public final c01 c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b01)) {
            return false;
        }
        b01 b01Var = (b01) obj;
        return this.a == b01Var.a && this.b == b01Var.b && this.c == b01Var.c && qp2.o(this.d, b01Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + gt2.g(this.b, Integer.hashCode(this.a) * 31, 31)) * 31;
        ln3 ln3Var = this.d;
        return iHashCode + (ln3Var == null ? 0 : ln3Var.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.a + ", timestamp=" + this.b + ", type=" + this.c + ", structureCompat=" + this.d + ")";
    }
}
