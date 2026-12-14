package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vl6 implements Comparable {
    public final short k;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return qp2.A(this.k & 65535, ((vl6) obj).k & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vl6) {
            return this.k == ((vl6) obj).k;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.k);
    }

    public final String toString() {
        return String.valueOf(this.k & 65535);
    }
}
