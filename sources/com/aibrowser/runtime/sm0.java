package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.net.URL;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sm0 {
    public long a;
    public int b;
    public final Serializable c;

    public sm0() {
        this.b = 0;
        this.c = new ArrayList();
    }

    public int a(InputStream inputStream, int i) throws IOException {
        if (i <= 0) {
            return 0;
        }
        long j = this.a;
        d((((long) i) + j) - 1);
        int i2 = (int) (j >> 9);
        int i3 = (int) (j & 511);
        int i4 = 0;
        while (i > 0) {
            byte[] bArr = (byte[]) ((ArrayList) this.c).get(i2);
            int iMin = Math.min(512 - i3, i);
            i -= iMin;
            i4 += iMin;
            while (iMin > 0) {
                int i5 = inputStream.read(bArr, i3, iMin);
                if (i5 < 0) {
                    this.a -= (long) (i - i4);
                    return i4;
                }
                iMin -= i5;
                i3 += i5;
            }
            i2++;
            i3 = 0;
        }
        return i4;
    }

    public int b(long j) {
        if (j >= this.a) {
            return -1;
        }
        return ((byte[]) ((ArrayList) this.c).get((int) (j >> 9)))[(int) (j & 511)] & 255;
    }

    public int c(long j, byte[] bArr, int i, int i2) {
        if (i2 > bArr.length - i || i2 < 0 || i < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        long j2 = this.a;
        if (j >= j2) {
            return -1;
        }
        if (((long) i2) + j > j2) {
            i2 = (int) (j2 - j);
        }
        byte[] bArr2 = (byte[]) ((ArrayList) this.c).get((int) (j >> 9));
        int i3 = (int) (j & 511);
        int iMin = Math.min(i2, 512 - i3);
        System.arraycopy(bArr2, i3, bArr, i, iMin);
        return iMin;
    }

    public void d(long j) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = (((int) (j >> 9)) - arrayList.size()) + 1;
        for (int i = 0; i < size; i++) {
            arrayList.add(new byte[512]);
        }
        this.a = j + 1;
    }

    public sm0(int i, URL url, long j) {
        this.b = i;
        this.c = url;
        this.a = j;
    }
}
