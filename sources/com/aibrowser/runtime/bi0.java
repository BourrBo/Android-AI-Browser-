package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bi0 extends ei0 {
    public static final bi0[] m = new bi0[357];
    public static final bi0 n = j0(0);
    public static final bi0 o = j0(1);
    public static final bi0 p;
    public static final bi0 q;
    public static final bi0 r;
    public final long k;
    public final boolean l;

    static {
        j0(2L);
        p = j0(3L);
        q = new bi0(Long.MAX_VALUE, false);
        r = new bi0(Long.MIN_VALUE, false);
    }

    public bi0(long j, boolean z) {
        this.k = j;
        this.l = z;
    }

    public static bi0 j0(long j) {
        if (-100 > j || j > 256) {
            return new bi0(j, true);
        }
        int i = ((int) j) + 100;
        bi0[] bi0VarArr = m;
        if (bi0VarArr[i] == null) {
            bi0VarArr[i] = new bi0(j, true);
        }
        return bi0VarArr[i];
    }

    public final boolean equals(Object obj) {
        return (obj instanceof bi0) && ((int) ((bi0) obj).k) == ((int) this.k);
    }

    @Override // com.aibrowser.runtime.ei0
    public final float f0() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.ei0
    public final int h0() {
        return (int) this.k;
    }

    public final int hashCode() {
        long j = this.k;
        return (int) (j ^ (j >> 32));
    }

    @Override // com.aibrowser.runtime.ei0
    public final long i0() {
        return this.k;
    }

    public final String toString() {
        return "COSInt{" + this.k + "}";
    }
}
