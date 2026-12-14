package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zd6 implements Comparable {
    public final long k;

    public static long a(long j) {
        return (1 | (j - 1)) == Long.MAX_VALUE ? un1.j(fq8.a(j)) : fq8.b(cr3.a(), j);
    }

    public static final long b(long j, long j2) {
        int i = cr3.b;
        if (((j2 - 1) | 1) != Long.MAX_VALUE) {
            return (1 | (j - 1)) == Long.MAX_VALUE ? fq8.a(j) : fq8.b(j, j2);
        }
        if (j != j2) {
            return un1.j(fq8.a(j2));
        }
        zs8 zs8Var = un1.l;
        return 0L;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        zd6 zd6Var = (zd6) obj;
        zd6Var.getClass();
        return un1.c(b(this.k, zd6Var.k), 0L);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zd6) {
            return this.k == ((zd6) obj).k;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.k);
    }

    public final String toString() {
        return "ValueTimeMark(reading=" + this.k + ')';
    }
}
