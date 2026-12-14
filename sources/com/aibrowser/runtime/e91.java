package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e91 implements Comparable {
    public final int k;
    public final int l;

    public e91(int i, int i2) {
        this.k = i;
        this.l = i2;
        if (i2 >= 0) {
            return;
        }
        lw.e(ps4.h(i2, "Digits must be non-negative, but was "));
        throw null;
    }

    public final int a(int i) {
        int i2 = this.k;
        int i3 = this.l;
        if (i == i3) {
            return i2;
        }
        int[] iArr = ln7.a;
        return i > i3 ? i2 * iArr[i - i3] : i2 / iArr[i3 - i];
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        e91 e91Var = (e91) obj;
        e91Var.getClass();
        int iMax = Math.max(this.l, e91Var.l);
        return qp2.A(a(iMax), e91Var.a(iMax));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e91)) {
            return false;
        }
        e91 e91Var = (e91) obj;
        int iMax = Math.max(this.l, e91Var.l);
        return qp2.A(a(iMax), e91Var.a(iMax)) == 0;
    }

    public final int hashCode() {
        throw new UnsupportedOperationException("DecimalFraction is not supposed to be used as a hash key");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = ln7.a[this.l];
        int i2 = this.k;
        sb.append(i2 / i);
        sb.append('.');
        sb.append(j06.w0("1", String.valueOf((i2 % i) + i)));
        return sb.toString();
    }
}
