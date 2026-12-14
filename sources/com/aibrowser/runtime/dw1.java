package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dw1 extends InputStream {
    public final InputStream k;
    public int l = 1073741824;

    public dw1(InputStream inputStream) {
        this.k = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.l;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.k.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.k.read();
        if (i == -1) {
            this.l = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.k.skip(j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i = this.k.read(bArr);
        if (i == -1) {
            this.l = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.k.read(bArr, i, i2);
        if (i3 == -1) {
            this.l = 0;
        }
        return i3;
    }
}
