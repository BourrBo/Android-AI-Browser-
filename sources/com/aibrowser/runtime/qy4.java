package com.aibrowser.runtime;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qy4 extends InputStream implements ty4 {
    public final RandomAccessFile s;
    public final long t;
    public final int k = 4096;
    public final long l = -4096;
    public final short m = 1000;
    public byte[] n = null;
    public final py4 o = new py4(this);
    public long p = -1;
    public byte[] q = new byte[4096];
    public int r = 0;
    public long u = 0;

    public qy4(File file) throws IOException {
        this.s = new RandomAccessFile(file, "r");
        this.t = file.length();
        seek(0L);
    }

    @Override // java.io.InputStream
    public final int available() {
        return (int) Math.min(this.t - this.u, 2147483647L);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.s.close();
        this.o.clear();
    }

    @Override // com.aibrowser.runtime.ty4
    public final long getPosition() {
        return this.u;
    }

    @Override // com.aibrowser.runtime.ty4
    public final byte[] h(int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        do {
            int i3 = read(bArr, i2, i - i2);
            if (i3 < 0) {
                bv1.b();
                return null;
            }
            i2 += i3;
        } while (i2 < i);
        return bArr;
    }

    @Override // com.aibrowser.runtime.ty4
    public final boolean i() {
        return peek() == -1;
    }

    @Override // com.aibrowser.runtime.ty4
    public final long length() {
        return this.t;
    }

    @Override // com.aibrowser.runtime.ty4
    public final int peek() throws IOException {
        int i = read();
        if (i != -1) {
            y(1);
        }
        return i;
    }

    @Override // java.io.InputStream, com.aibrowser.runtime.ty4
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        long j = this.u;
        long j2 = this.t;
        if (j >= j2) {
            return -1;
        }
        int i3 = this.r;
        int i4 = this.k;
        if (i3 == i4) {
            seek(j);
        }
        int iMin = Math.min(i4 - this.r, i2);
        long j3 = this.u;
        if (j2 - j3 < i4) {
            iMin = Math.min(iMin, (int) (j2 - j3));
        }
        System.arraycopy(this.q, this.r, bArr, i, iMin);
        this.r += iMin;
        this.u += (long) iMin;
        return iMin;
    }

    @Override // com.aibrowser.runtime.ty4
    public final void seek(long j) throws IOException {
        long j2 = this.l & j;
        long j3 = this.p;
        if (j2 != j3) {
            Long lValueOf = Long.valueOf(j2);
            py4 py4Var = this.o;
            byte[] bArr = (byte[]) py4Var.get(lValueOf);
            if (bArr == null) {
                RandomAccessFile randomAccessFile = this.s;
                randomAccessFile.seek(j2);
                byte[] bArr2 = this.n;
                int i = this.k;
                if (bArr2 != null) {
                    this.n = null;
                } else {
                    bArr2 = new byte[i];
                }
                int i2 = 0;
                while (i2 < i) {
                    int i3 = randomAccessFile.read(bArr2, i2, i - i2);
                    if (i3 < 0) {
                        break;
                    } else {
                        i2 += i3;
                    }
                }
                py4Var.put(Long.valueOf(j2), bArr2);
                bArr = bArr2;
            }
            this.p = j2;
            this.q = bArr;
        } else {
            j2 = j3;
        }
        this.r = (int) (j - j2);
        this.u = j;
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        long j2 = this.u;
        long j3 = this.t;
        if (j3 - j2 < j) {
            j = j3 - j2;
        }
        int i = this.k;
        if (j < i) {
            int i2 = this.r;
            if (((long) i2) + j <= i) {
                this.r = (int) (((long) i2) + j);
                this.u = j2 + j;
                return j;
            }
        }
        seek(j2 + j);
        return j;
    }

    @Override // com.aibrowser.runtime.ty4
    public final void y(int i) throws IOException {
        seek(this.u - ((long) i));
    }

    @Override // java.io.InputStream, com.aibrowser.runtime.ty4
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream, com.aibrowser.runtime.ty4
    public final int read() throws IOException {
        long j = this.u;
        if (j >= this.t) {
            return -1;
        }
        if (this.r == this.k) {
            seek(j);
        }
        this.u++;
        byte[] bArr = this.q;
        int i = this.r;
        this.r = i + 1;
        return bArr[i] & 255;
    }
}
