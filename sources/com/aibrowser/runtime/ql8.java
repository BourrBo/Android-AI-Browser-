package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ql8 {
    public static final long a(int i, int i2, boolean z, boolean z2) {
        long j = i;
        long j2 = ((long) i2) & 2147483647L;
        long j3 = z ? (j << 32) | Long.MIN_VALUE : (j << 32) & Long.MAX_VALUE;
        if (z2) {
            j2 |= 2147483648L;
        }
        return j2 | j3;
    }

    public static final boolean b(long j) {
        return (j & Long.MIN_VALUE) != 0;
    }

    public static final boolean c(long j) {
        return (j & 2147483648L) != 0;
    }

    public static final int d(long j) {
        return (int) ((j & 9223372032559808512L) >>> 32);
    }
}
