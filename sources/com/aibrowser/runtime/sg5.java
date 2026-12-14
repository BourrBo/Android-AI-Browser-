package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sg5 {
    public final long a;
    public final String b;
    public final boolean c;
    public final long d;
    public final int e;
    public final int f;
    public final long g;

    public sg5(long j, String str, boolean z, long j2, int i, int i2, long j3) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = z;
        this.d = j2;
        this.e = i;
        this.f = i2;
        this.g = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sg5)) {
            return false;
        }
        sg5 sg5Var = (sg5) obj;
        return this.a == sg5Var.a && qp2.o(this.b, sg5Var.b) && this.c == sg5Var.c && this.d == sg5Var.d && this.e == sg5Var.e && this.f == sg5Var.f && this.g == sg5Var.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + ps4.b(this.f, ps4.b(this.e, gt2.g(this.d, gt2.f(ps4.c(Long.hashCode(this.a) * 31, this.b, 31), 31, this.c), 31), 31), 31);
    }

    public final String toString() {
        return "SearchHealthSampleEntity(id=" + this.a + ", operation=" + this.b + ", successful=" + this.c + ", latencyMillis=" + this.d + ", resultCount=" + this.e + ", unavailableEngineCount=" + this.f + ", recordedAt=" + this.g + ")";
    }
}
