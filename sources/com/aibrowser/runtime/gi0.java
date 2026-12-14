package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gi0 implements Comparable {
    public final long k;
    public final int l;

    public gi0(long j, int i) {
        this.k = j;
        this.l = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        gi0 gi0Var = (gi0) obj;
        long j = this.k;
        long j2 = gi0Var.k;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        int i = gi0Var.l;
        int i2 = this.l;
        if (i2 < i) {
            return -1;
        }
        return i2 > i ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        gi0 gi0Var = obj instanceof gi0 ? (gi0) obj : null;
        return gi0Var != null && gi0Var.k == this.k && gi0Var.l == this.l;
    }

    public final int hashCode() {
        return Long.valueOf((this.k << 4) + ((long) this.l)).hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.k);
        sb.append(" ");
        return gt2.k(sb, this.l, " R");
    }
}
