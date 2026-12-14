package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l14 {
    public static final long[] a;
    public static final int[] b;

    static {
        long[] jArr = new long[19];
        a = jArr;
        jArr[0] = 1;
        int i = 1;
        int i2 = 1;
        while (true) {
            long[] jArr2 = a;
            if (i2 >= jArr2.length) {
                break;
            }
            jArr2[i2] = jArr2[i2 - 1] * 10;
            i2++;
        }
        int[] iArr = new int[10];
        b = iArr;
        iArr[0] = 1;
        while (true) {
            int[] iArr2 = b;
            if (i >= iArr2.length) {
                return;
            }
            iArr2[i] = iArr2[i - 1] * 10;
            i++;
        }
    }

    public static int a(float f, int i, byte[] bArr) {
        int i2;
        int i3;
        if (Float.isNaN(f) || Float.isInfinite(f) || f > 9.223372E18f || f <= -9.223372E18f || i > 5) {
            return -1;
        }
        long j = (long) f;
        int i4 = 0;
        if (f < 0.0f) {
            bArr[0] = 45;
            j = -j;
            i2 = 1;
        } else {
            i2 = 0;
        }
        double dAbs = Math.abs(f) - j;
        long[] jArr = a;
        long j2 = jArr[i];
        long j3 = (long) ((dAbs * j2) + 0.5d);
        if (j3 >= j2) {
            j++;
            j3 -= j2;
        }
        long j4 = j3;
        long j5 = j;
        while (true) {
            if (i4 >= 18) {
                i3 = 18;
                break;
            }
            int i5 = i4 + 1;
            if (j5 < jArr[i5]) {
                i3 = i4;
                break;
            }
            i4 = i5;
        }
        int iB = b(j5, i3, false, bArr, i2);
        if (j4 <= 0 || i <= 0) {
            return iB;
        }
        bArr[iB] = 46;
        return b(j4, i - 1, true, bArr, iB + 1);
    }

    public static int b(long j, int i, boolean z, byte[] bArr, int i2) {
        while (j > 2147483647L && (!z || j > 0)) {
            long j2 = a[i];
            long j3 = j / j2;
            j -= j2 * j3;
            bArr[i2] = (byte) (j3 + 48);
            i--;
            i2++;
        }
        int i3 = (int) j;
        while (i >= 0 && (!z || i3 > 0)) {
            int i4 = b[i];
            int i5 = i3 / i4;
            i3 -= i4 * i5;
            bArr[i2] = (byte) (i5 + 48);
            i--;
            i2++;
        }
        return i2;
    }
}
