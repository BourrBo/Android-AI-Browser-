package com.aibrowser.runtime;

import java.io.FilterOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends FilterOutputStream {
    public int k;
    public int l;
    public byte[] m;
    public byte[] n;
    public byte o;
    public boolean p;
    public char q;

    public final void a() {
        byte[] bArr = this.m;
        long j = ((long) ((bArr[3] & 255) | (((bArr[0] << 8) | (bArr[1] & 255)) << 16) | ((bArr[2] & 255) << 8))) & 4294967295L;
        byte[] bArr2 = this.n;
        if (j == 0) {
            bArr2[0] = 122;
            bArr2[1] = 0;
            return;
        }
        long j2 = j / 52200625;
        bArr2[0] = (byte) (j2 + 33);
        long j3 = j - (j2 * 52200625);
        long j4 = j3 / 614125;
        bArr2[1] = (byte) (j4 + 33);
        long j5 = j3 - (j4 * 614125);
        long j6 = j5 / 7225;
        bArr2[2] = (byte) (j6 + 33);
        long j7 = j5 - (j6 * 7225);
        bArr2[3] = (byte) ((j7 / 85) + 33);
        bArr2[4] = (byte) ((j7 % 85) + 33);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            flush();
            super.close();
        } finally {
            this.n = null;
            this.m = null;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        byte b = this.o;
        if (this.p) {
            return;
        }
        int i = this.l;
        if (i > 0) {
            while (i < 4) {
                this.m[i] = 0;
                i++;
            }
            a();
            if (this.n[0] == 122) {
                for (int i2 = 0; i2 < 5; i2++) {
                    this.n[i2] = 33;
                }
            }
            for (int i3 = 0; i3 < this.l + 1; i3++) {
                ((FilterOutputStream) this).out.write(this.n[i3]);
                int i4 = this.k - 1;
                this.k = i4;
                if (i4 == 0) {
                    ((FilterOutputStream) this).out.write(10);
                    this.k = b;
                }
            }
        }
        int i5 = this.k - 1;
        this.k = i5;
        if (i5 == 0) {
            ((FilterOutputStream) this).out.write(10);
        }
        ((FilterOutputStream) this).out.write(this.q);
        ((FilterOutputStream) this).out.write(62);
        ((FilterOutputStream) this).out.write(10);
        this.l = 0;
        this.k = b;
        this.p = true;
        super.flush();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        byte b;
        this.p = false;
        byte[] bArr = this.m;
        int i2 = this.l;
        int i3 = i2 + 1;
        this.l = i3;
        bArr[i2] = (byte) i;
        if (i3 < 4) {
            return;
        }
        a();
        for (int i4 = 0; i4 < 5 && (b = this.n[i4]) != 0; i4++) {
            ((FilterOutputStream) this).out.write(b);
            int i5 = this.k - 1;
            this.k = i5;
            if (i5 == 0) {
                ((FilterOutputStream) this).out.write(10);
                this.k = this.o;
            }
        }
        this.l = 0;
    }
}
