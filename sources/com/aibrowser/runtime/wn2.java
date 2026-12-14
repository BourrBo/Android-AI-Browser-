package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class wn2 implements Iterable, az2 {
    public final int k;
    public final int l;
    public final int m;

    public wn2(int i, int i2, int i3) {
        if (i3 == 0) {
            lw.n("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            lw.n("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.k = i;
        this.l = vp2.j(i, i2, i3);
        this.m = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof wn2)) {
            return false;
        }
        if (isEmpty() && ((wn2) obj).isEmpty()) {
            return true;
        }
        wn2 wn2Var = (wn2) obj;
        return this.k == wn2Var.k && this.l == wn2Var.l && this.m == wn2Var.m;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.k * 31) + this.l) * 31) + this.m;
    }

    public boolean isEmpty() {
        int i = this.l;
        int i2 = this.m;
        int i3 = this.k;
        if (i2 > 0) {
            return i3 > i;
        }
        return i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new xn2(this.k, this.l, this.m);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.l;
        int i2 = this.m;
        int i3 = this.k;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
