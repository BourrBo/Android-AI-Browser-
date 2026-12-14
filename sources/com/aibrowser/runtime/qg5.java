package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qg5 {
    public final long a;
    public final pg5 b;
    public final boolean c;
    public final long d;
    public final int e;
    public final int f;
    public final long g;

    public qg5(long j, pg5 pg5Var, boolean z, long j2, int i, int i2, long j3) {
        pg5Var.getClass();
        this.a = j;
        this.b = pg5Var;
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
        if (!(obj instanceof qg5)) {
            return false;
        }
        qg5 qg5Var = (qg5) obj;
        return this.a == qg5Var.a && this.b == qg5Var.b && this.c == qg5Var.c && this.d == qg5Var.d && this.e == qg5Var.e && this.f == qg5Var.f && this.g == qg5Var.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + ps4.b(this.f, ps4.b(this.e, gt2.g(this.d, gt2.f((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31, this.c), 31), 31), 31);
    }

    public final String toString() {
        return "SearchHealthSample(id=" + this.a + ", operation=" + this.b + ", successful=" + this.c + ", latencyMillis=" + this.d + ", resultCount=" + this.e + ", unavailableEngineCount=" + this.f + ", recordedAt=" + this.g + ")";
    }
}
