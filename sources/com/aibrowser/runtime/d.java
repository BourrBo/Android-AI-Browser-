package com.aibrowser.runtime;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends FilterInputStream {
    public int k;
    public int l;
    public boolean m;
    public byte[] n;
    public byte[] o;

    public d(InputStream inputStream) {
        super(inputStream);
        this.k = 0;
        this.l = 0;
        this.m = false;
        this.n = new byte[5];
        this.o = new byte[4];
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        return 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.n = null;
        this.m = true;
        this.o = null;
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        byte b;
        if (this.k >= this.l) {
            if (this.m) {
                return -1;
            }
            this.k = 0;
            while (true) {
                byte b2 = (byte) ((FilterInputStream) this).in.read();
                if (b2 == -1) {
                    this.m = true;
                    return -1;
                }
                byte b3 = b2;
                if (b3 != 10 && b3 != 13 && b3 != 32) {
                    if (b3 == 126) {
                        this.m = true;
                        this.o = null;
                        this.n = null;
                        this.l = 0;
                        return -1;
                    }
                    if (b3 == 122) {
                        byte[] bArr = this.o;
                        bArr[3] = 0;
                        bArr[2] = 0;
                        bArr[1] = 0;
                        bArr[0] = 0;
                        this.l = 4;
                    } else {
                        this.n[0] = b3;
                        int i = 1;
                        while (i < 5) {
                            while (true) {
                                byte b4 = (byte) ((FilterInputStream) this).in.read();
                                if (b4 == -1) {
                                    this.m = true;
                                    return -1;
                                }
                                b = b4;
                                if (b == 10 || b == 13 || b == 32) {
                                }
                            }
                            byte[] bArr2 = this.n;
                            bArr2[i] = b;
                            if (b == 126) {
                                bArr2[i] = 117;
                                break;
                            }
                            i++;
                        }
                        int i2 = i - 1;
                        this.l = i2;
                        if (i2 == 0) {
                            this.m = true;
                            this.n = null;
                            this.o = null;
                            return -1;
                        }
                        if (i < 5) {
                            for (int i3 = i + 1; i3 < 5; i3++) {
                                this.n[i3] = 117;
                            }
                            this.m = true;
                        }
                        long j = 0;
                        for (int i4 = 0; i4 < 5; i4++) {
                            byte b5 = (byte) (this.n[i4] - 33);
                            if (b5 < 0 || b5 > 93) {
                                this.l = 0;
                                this.m = true;
                                this.n = null;
                                this.o = null;
                                lw.u("Invalid data in Ascii85 stream");
                                return 0;
                            }
                            j = (j * 85) + ((long) b5);
                        }
                        for (int i5 = 3; i5 >= 0; i5--) {
                            this.o[i5] = (byte) (255 & j);
                            j >>>= 8;
                        }
                    }
                }
            }
        }
        byte[] bArr3 = this.o;
        int i6 = this.k;
        this.k = i6 + 1;
        return bArr3[i6] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        throw new IOException("Reset is not supported");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) {
        return 0L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.m && this.k >= this.l) {
            return -1;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = this.k;
            if (i4 < this.l) {
                byte[] bArr2 = this.o;
                this.k = i4 + 1;
                bArr[i3 + i] = bArr2[i4];
            } else {
                int i5 = read();
                if (i5 == -1) {
                    return i3;
                }
                bArr[i3 + i] = (byte) i5;
            }
        }
        return i2;
    }
}
