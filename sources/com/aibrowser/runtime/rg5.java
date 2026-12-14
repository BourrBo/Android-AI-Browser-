package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rg5 {
    public final pg5 a;
    public final boolean b;
    public final long c;
    public final int d;
    public final int e;

    public rg5(pg5 pg5Var, boolean z, long j, int i, int i2) {
        this.a = pg5Var;
        this.b = z;
        this.c = j;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rg5)) {
            return false;
        }
        rg5 rg5Var = (rg5) obj;
        return this.a == rg5Var.a && this.b == rg5Var.b && this.c == rg5Var.c && this.d == rg5Var.d && this.e == rg5Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ps4.b(this.d, gt2.g(this.c, gt2.f(this.a.hashCode() * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        return "SearchHealthSampleDraft(operation=" + this.a + ", successful=" + this.b + ", latencyMillis=" + this.c + ", resultCount=" + this.d + ", unavailableEngineCount=" + this.e + ")";
    }
}
