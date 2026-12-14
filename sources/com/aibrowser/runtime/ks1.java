package com.aibrowser.runtime;

import java.io.BufferedOutputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ks1 extends BufferedOutputStream {
    public boolean k;
    public boolean l;
    public int m;
    public boolean n;

    @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public final synchronized void flush() {
        try {
            if (this.k && !this.l) {
                write(13);
                this.m++;
            }
            this.k = false;
            this.l = false;
            super.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        int i3;
        try {
            if (this.m == 0 && i2 > 10) {
                this.n = false;
                for (0; i3 < 10; i3 + 1) {
                    byte b = bArr[i3];
                    i3 = (b >= 9 && (b <= 10 || b >= 32 || b == 13)) ? i3 + 1 : 0;
                    this.n = true;
                    break;
                }
            }
            if (this.n) {
                if (this.k) {
                    this.k = false;
                    if (!this.l && i2 == 1 && bArr[i] == 10) {
                        return;
                    } else {
                        write(13);
                    }
                }
                if (this.l) {
                    write(10);
                    this.l = false;
                }
                if (i2 > 0) {
                    byte b2 = bArr[(i + i2) - 1];
                    if (b2 == 13) {
                        this.k = true;
                        i2--;
                    } else if (b2 == 10) {
                        this.l = true;
                        int i4 = i2 - 1;
                        if (i4 <= 0 || bArr[(i + i4) - 1] != 13) {
                            i2 = i4;
                        } else {
                            this.k = true;
                            i2 -= 2;
                        }
                    }
                }
            }
            super.write(bArr, i, i2);
            this.m += i2;
        } catch (Throwable th) {
            throw th;
        }
    }
}
