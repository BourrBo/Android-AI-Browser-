package com.aibrowser.runtime;

import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bn3 extends y36 {
    public byte[] k;
    public int l;

    @Override // com.aibrowser.runtime.y36
    public final int J() throws EOFException {
        int i = read();
        int i2 = read();
        if ((i | i2) >= 0) {
            return (i << 8) + i2;
        }
        bv1.b();
        return 0;
    }

    public final int P() throws EOFException {
        int i = read();
        int i2 = read();
        int i3 = read();
        int i4 = read();
        if ((i | i2 | i3 | i4) >= 0) {
            return (i << 24) + (i2 << 16) + (i3 << 8) + i4;
        }
        bv1.b();
        return 0;
    }

    @Override // com.aibrowser.runtime.y36
    public final long a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.y36
    public final InputStream b() {
        return new ByteArrayInputStream(this.k);
    }

    @Override // com.aibrowser.runtime.y36
    public final long d() {
        return this.k.length;
    }

    @Override // com.aibrowser.runtime.y36
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.l;
        byte[] bArr2 = this.k;
        if (i3 >= bArr2.length) {
            return -1;
        }
        int iMin = Math.min(i2, bArr2.length - i3);
        System.arraycopy(bArr2, this.l, bArr, i, iMin);
        this.l += iMin;
        return iMin;
    }

    @Override // com.aibrowser.runtime.y36
    public final void seek(long j) throws IOException {
        if (j < 0 || j > 2147483647L) {
            lw.u(gt2.j("Illegal seek position: ", j));
        } else {
            this.l = (int) j;
        }
    }

    @Override // com.aibrowser.runtime.y36
    public final long w() {
        return (((long) P()) << 32) + (((long) P()) & 4294967295L);
    }

    @Override // com.aibrowser.runtime.y36
    public final short x() throws EOFException {
        int i = read();
        int i2 = read();
        if ((i | i2) >= 0) {
            return (short) ((i << 8) + i2);
        }
        bv1.b();
        return (short) 0;
    }

    @Override // com.aibrowser.runtime.y36
    public final int read() {
        int i = this.l;
        byte[] bArr = this.k;
        if (i >= bArr.length) {
            return -1;
        }
        byte b = bArr[i];
        this.l = i + 1;
        return (b + 256) % 256;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
