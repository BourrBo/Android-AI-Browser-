package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y36 implements Closeable {
    public final String D(int i, Charset charset) {
        return new String(j(i), charset);
    }

    public final int G() throws EOFException {
        int i = read();
        if (i != -1) {
            return i;
        }
        throw new EOFException("premature EOF");
    }

    public final long H() throws EOFException {
        long j = read();
        long j2 = read();
        long j3 = read();
        long j4 = read();
        if (j4 >= 0) {
            return (j << 24) + (j2 << 16) + (j3 << 8) + j4;
        }
        bv1.b();
        return 0L;
    }

    public abstract int J();

    public final int[] L(int i) {
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = J();
        }
        return iArr;
    }

    public abstract long a();

    public abstract InputStream b();

    public abstract long d();

    public final byte[] j(int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = read(bArr, i2, i - i2);
            if (i3 == -1) {
                break;
            }
            i2 += i3;
        }
        if (i2 == i) {
            return bArr;
        }
        lw.u("Unexpected end of TTF stream reached");
        return null;
    }

    public final float m() {
        return (J() / 65536.0f) + x();
    }

    public abstract int read();

    public abstract int read(byte[] bArr, int i, int i2);

    public abstract void seek(long j);

    public final void t() {
        long jW = w();
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.set(1904, 0, 1, 0, 0, 0);
        calendar.set(14, 0);
        calendar.setTimeInMillis((jW * 1000) + calendar.getTimeInMillis());
    }

    public abstract long w();

    public abstract short x();
}
