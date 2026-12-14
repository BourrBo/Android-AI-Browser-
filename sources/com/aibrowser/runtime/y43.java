package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y43 implements Comparable {
    public final byte k;
    public final byte l;
    public final byte m;
    public final int n;

    static {
        new y43(2, 4, 20);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y43(int i, int i2, int i3) {
        this.k = i;
        this.l = i2;
        this.m = i3;
        if (i >= 0 && i < 256 && i2 >= 0 && i2 < 256 && i3 >= 0 && i3 < 256) {
            this.n = (i << 16) + (i2 << 8) + i3;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + '.' + i2 + '.' + i3).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        y43 y43Var = (y43) obj;
        y43Var.getClass();
        return this.n - y43Var.n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        y43 y43Var = obj instanceof y43 ? (y43) obj : null;
        return y43Var != null && this.n == y43Var.n;
    }

    public final int hashCode() {
        return this.n;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((int) this.k);
        sb.append('.');
        sb.append((int) this.l);
        sb.append('.');
        sb.append((int) this.m);
        return sb.toString();
    }
}
