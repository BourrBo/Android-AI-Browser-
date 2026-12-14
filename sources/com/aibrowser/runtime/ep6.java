package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ep6 implements Comparable, Serializable {
    public static final ep6 m = new ep6(0, 0);
    public final long k;
    public final long l;

    public ep6(long j, long j2) {
        this.k = j;
        this.l = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ep6 ep6Var = (ep6) obj;
        ep6Var.getClass();
        long j = ep6Var.k;
        long j2 = this.k;
        return j2 != j ? Long.compareUnsigned(j2, j) : Long.compareUnsigned(this.l, ep6Var.l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ep6)) {
            return false;
        }
        ep6 ep6Var = (ep6) obj;
        return this.k == ep6Var.k && this.l == ep6Var.l;
    }

    public final int hashCode() {
        return Long.hashCode(this.k ^ this.l);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        va8.a(this.k, bArr, 0, 0, 4);
        bArr[8] = 45;
        va8.a(this.k, bArr, 9, 4, 6);
        bArr[13] = 45;
        va8.a(this.k, bArr, 14, 6, 8);
        bArr[18] = 45;
        va8.a(this.l, bArr, 19, 0, 2);
        bArr[23] = 45;
        va8.a(this.l, bArr, 24, 2, 8);
        return q06.S(bArr);
    }
}
