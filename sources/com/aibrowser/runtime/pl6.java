package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pl6 implements Comparable {
    public final long k;

    public /* synthetic */ pl6(long j) {
        this.k = j;
    }

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return qp2.B(this.k ^ Long.MIN_VALUE, ((pl6) obj).k ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pl6) {
            return this.k == ((pl6) obj).k;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.k);
    }

    public final String toString() {
        long j = this.k;
        if (j >= 0) {
            rl3.u(10);
            String string = Long.toString(j, 10);
            string.getClass();
            return string;
        }
        long j2 = ((j >>> 1) / 10) << 1;
        long j3 = j - (j2 * 10);
        if (j3 >= 10) {
            j3 -= 10;
            j2++;
        }
        rl3.u(10);
        String string2 = Long.toString(j2, 10);
        string2.getClass();
        rl3.u(10);
        String string3 = Long.toString(j3, 10);
        string3.getClass();
        return string2.concat(string3);
    }
}
