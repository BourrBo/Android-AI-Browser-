package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hd0 extends InputStream {
    public final /* synthetic */ byte k;
    public final /* synthetic */ wd0 l;

    public /* synthetic */ hd0(wd0 wd0Var, byte b) {
        this.k = b;
        this.l = wd0Var;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        byte b = this.k;
        wd0 wd0Var = this.l;
        switch (b) {
            case 0:
                return (int) Math.min(((id0) wd0Var).l, 2147483647L);
            default:
                oz4 oz4Var = (oz4) wd0Var;
                if (!oz4Var.m) {
                    return (int) Math.min(oz4Var.l.l, 2147483647L);
                }
                lw.u("closed");
                return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.k) {
            case 0:
                break;
            default:
                ((oz4) this.l).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte b = this.k;
        wd0 wd0Var = this.l;
        switch (b) {
            case 0:
                id0 id0Var = (id0) wd0Var;
                if (id0Var.l > 0) {
                    return id0Var.H() & 255;
                }
                return -1;
            default:
                oz4 oz4Var = (oz4) wd0Var;
                id0 id0Var2 = oz4Var.l;
                if (oz4Var.m) {
                    lw.u("closed");
                    return 0;
                }
                if (id0Var2.l == 0 && oz4Var.k.l(id0Var2, 8192L) == -1) {
                    return -1;
                }
                return id0Var2.H() & 255;
        }
    }

    public final String toString() {
        byte b = this.k;
        wd0 wd0Var = this.l;
        switch (b) {
            case 0:
                return ((id0) wd0Var) + ".inputStream()";
            default:
                return ((oz4) wd0Var) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public long transferTo(OutputStream outputStream) throws IOException {
        switch (this.k) {
            case 1:
                outputStream.getClass();
                oz4 oz4Var = (oz4) this.l;
                id0 id0Var = oz4Var.l;
                if (oz4Var.m) {
                    lw.u("closed");
                    return 0L;
                }
                long j = 0;
                while (true) {
                    if (id0Var.l == 0 && oz4Var.k.l(id0Var, 8192L) == -1) {
                        return j;
                    }
                    long j2 = id0Var.l;
                    j += j2;
                    hw7.b(j2, 0L, j2);
                    xj5 xj5Var = id0Var.k;
                    while (j2 > 0) {
                        xj5Var.getClass();
                        int iMin = (int) Math.min(j2, xj5Var.c - xj5Var.b);
                        outputStream.write(xj5Var.a, xj5Var.b, iMin);
                        int i = xj5Var.b + iMin;
                        xj5Var.b = i;
                        long j3 = iMin;
                        id0Var.l -= j3;
                        j2 -= j3;
                        if (i == xj5Var.c) {
                            xj5 xj5VarA = xj5Var.a();
                            id0Var.k = xj5VarA;
                            ak5.a(xj5Var);
                            xj5Var = xj5VarA;
                        }
                    }
                }
                break;
            default:
                return super.transferTo(outputStream);
        }
    }

    private final void a() {
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        byte b = this.k;
        wd0 wd0Var = this.l;
        bArr.getClass();
        switch (b) {
            case 0:
                return ((id0) wd0Var).read(bArr, i, i2);
            default:
                oz4 oz4Var = (oz4) wd0Var;
                id0 id0Var = oz4Var.l;
                if (!oz4Var.m) {
                    hw7.b(bArr.length, i, i2);
                    if (id0Var.l == 0 && oz4Var.k.l(id0Var, 8192L) == -1) {
                        return -1;
                    }
                    return id0Var.read(bArr, i, i2);
                }
                lw.u("closed");
                return 0;
        }
    }
}
