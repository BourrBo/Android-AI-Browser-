package com.aibrowser.runtime;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ud0 extends RandomAccessFile {
    public final byte[] k;
    public int l;
    public int m;
    public long n;

    public ud0(File file) {
        super(file, "r");
        this.l = 0;
        this.m = 0;
        this.n = 0L;
        this.k = new byte[16384];
    }

    @Override // java.io.RandomAccessFile
    public final long getFilePointer() {
        return (this.n - ((long) this.l)) + ((long) this.m);
    }

    @Override // java.io.RandomAccessFile
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (true) {
            int i4 = this.l;
            int i5 = this.m;
            int i6 = i4 - i5;
            byte[] bArr2 = this.k;
            if (i2 <= i6) {
                System.arraycopy(bArr2, i5, bArr, i, i2);
                this.m += i2;
                return i3 + i2;
            }
            System.arraycopy(bArr2, i5, bArr, i, i6);
            i3 += i6;
            this.m += i6;
            int i7 = read(bArr2);
            if (i7 >= 0) {
                this.n += (long) i7;
                this.l = i7;
                this.m = 0;
            }
            if (i7 <= 0) {
                if (i3 == 0) {
                    return -1;
                }
                return i3;
            }
            i += i6;
            i2 -= i6;
        }
    }

    @Override // java.io.RandomAccessFile
    public final void seek(long j) throws IOException {
        int i;
        int i2 = (int) (this.n - j);
        if (i2 >= 0 && i2 <= (i = this.l)) {
            this.m = i - i2;
            return;
        }
        super.seek(j);
        this.l = 0;
        this.m = 0;
        this.n = super.getFilePointer();
    }

    @Override // java.io.RandomAccessFile
    public final int read() throws IOException {
        int i = this.m;
        int i2 = this.l;
        byte[] bArr = this.k;
        if (i >= i2) {
            int i3 = read(bArr);
            if (i3 >= 0) {
                this.n += (long) i3;
                this.l = i3;
                this.m = 0;
            }
            if (i3 < 0) {
                return -1;
            }
        }
        if (this.l == 0) {
            return -1;
        }
        int i4 = this.m;
        this.m = i4 + 1;
        return (bArr[i4] + 256) & 255;
    }
}
