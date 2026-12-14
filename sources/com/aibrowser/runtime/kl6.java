package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kl6 implements Comparable {
    public final int k;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return qp2.A(this.k ^ Integer.MIN_VALUE, ((kl6) obj).k ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kl6) {
            return this.k == ((kl6) obj).k;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.k);
    }

    public final String toString() {
        return String.valueOf(((long) this.k) & 4294967295L);
    }
}
