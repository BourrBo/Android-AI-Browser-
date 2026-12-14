package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r40 implements Cloneable {
    public static final int[] m = new int[0];
    public int l = 0;
    public int[] k = m;

    public final void a(boolean z) {
        d(this.l + 1);
        if (z) {
            int[] iArr = this.k;
            int i = this.l;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.l++;
    }

    public final void c(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            lw.n("Num bits must be between 0 and 32");
            return;
        }
        int i3 = this.l;
        d(i3 + i2);
        for (int i4 = i2 - 1; i4 >= 0; i4--) {
            if (((1 << i4) & i) != 0) {
                int[] iArr = this.k;
                int i5 = i3 / 32;
                iArr[i5] = iArr[i5] | (1 << (i3 & 31));
            }
            i3++;
        }
        this.l = i3;
    }

    public final Object clone() {
        int[] iArr = (int[]) this.k.clone();
        int i = this.l;
        r40 r40Var = new r40();
        r40Var.k = iArr;
        r40Var.l = i;
        return r40Var;
    }

    public final void d(int i) {
        if (i > this.k.length * 32) {
            int[] iArr = new int[(((int) Math.ceil(i / 0.75f)) + 31) / 32];
            int[] iArr2 = this.k;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            this.k = iArr;
        }
    }

    public final boolean e(int i) {
        return (this.k[i / 32] & (1 << (i & 31))) != 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r40)) {
            return false;
        }
        r40 r40Var = (r40) obj;
        return this.l == r40Var.l && Arrays.equals(this.k, r40Var.k);
    }

    public final int f() {
        return (this.l + 7) / 8;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.k) + (this.l * 31);
    }

    public final String toString() {
        int i = this.l;
        StringBuilder sb = new StringBuilder((i / 8) + i + 1);
        for (int i2 = 0; i2 < this.l; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(e(i2) ? 'X' : '.');
        }
        return sb.toString();
    }
}
