package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class id1 {
    public final int a;
    public final long b;
    public final boolean c;
    public final long d;

    public id1(int i, long j, boolean z, long j2) {
        this.a = i;
        this.b = j;
        this.c = z;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id1)) {
            return false;
        }
        id1 id1Var = (id1) obj;
        return this.a == id1Var.a && this.b == id1Var.b && this.c == id1Var.c && this.d == id1Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + gt2.f(gt2.g(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('/');
        sb.append(this.b);
        return sb.toString();
    }
}
