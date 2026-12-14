package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y30 {
    public final int[] a;
    public final int b;
    public final int c;
    public final int d;
    public final List e;

    public y30(int... iArr) {
        List listJ1;
        this.a = iArr;
        Integer numN0 = ix.N0(iArr, 0);
        this.b = numN0 != null ? numN0.intValue() : -1;
        Integer numN1 = ix.N0(iArr, 1);
        this.c = numN1 != null ? numN1.intValue() : -1;
        Integer numN2 = ix.N0(iArr, 2);
        this.d = numN2 != null ? numN2.intValue() : -1;
        if (iArr.length <= 3) {
            listJ1 = lq1.k;
        } else {
            if (iArr.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + iArr.length + '.');
            }
            listJ1 = is0.j1(new z0(new jx(iArr), 3, iArr.length));
        }
        this.e = listJ1;
    }

    public final boolean a(int i, int i2, int i3) {
        int i4 = this.b;
        if (i4 > i) {
            return true;
        }
        if (i4 < i) {
            return false;
        }
        int i5 = this.c;
        if (i5 > i2) {
            return true;
        }
        return i5 >= i2 && this.d >= i3;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        y30 y30Var = (y30) obj;
        return this.b == y30Var.b && this.c == y30Var.c && this.d == y30Var.d && this.e.equals(y30Var.e);
    }

    public final int hashCode() {
        int i = this.b;
        int i2 = (i * 31) + this.c + i;
        int i3 = (i2 * 31) + this.d + i2;
        return this.e.hashCode() + (i3 * 31) + i3;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i : this.a) {
            if (i == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList.isEmpty() ? "unknown" : is0.L0(arrayList, ".", null, null, null, 62);
    }
}
