package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nm2 implements mn5 {
    public final PushbackInputStream k;
    public int l = 0;

    public nm2(InputStream inputStream) {
        this.k = new PushbackInputStream(inputStream, 32767);
    }

    @Override // com.aibrowser.runtime.mn5
    public final void K(int i) throws IOException {
        this.k.unread(i);
        this.l--;
    }

    @Override // com.aibrowser.runtime.mn5
    public final void V(byte[] bArr) throws IOException {
        this.k.unread(bArr);
        this.l -= bArr.length;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.k.close();
    }

    @Override // com.aibrowser.runtime.mn5
    public final long getPosition() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.mn5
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

    @Override // com.aibrowser.runtime.mn5
    public final boolean i() {
        return peek() == -1;
    }

    @Override // com.aibrowser.runtime.mn5
    public final void o(int i, byte[] bArr) throws IOException {
        this.k.unread(bArr, 0, i);
        this.l -= i;
    }

    @Override // com.aibrowser.runtime.mn5
    public final int peek() throws IOException {
        PushbackInputStream pushbackInputStream = this.k;
        int i = pushbackInputStream.read();
        if (i != -1) {
            pushbackInputStream.unread(i);
        }
        return i;
    }

    @Override // com.aibrowser.runtime.mn5
    public final int read(byte[] bArr) throws IOException {
        int i = this.k.read(bArr);
        if (i <= 0) {
            return -1;
        }
        this.l += i;
        return i;
    }

    @Override // com.aibrowser.runtime.mn5
    public final int read() throws IOException {
        int i = this.k.read();
        this.l++;
        return i;
    }

    @Override // com.aibrowser.runtime.mn5
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.k.read(bArr, i, i2);
        if (i3 <= 0) {
            return -1;
        }
        this.l += i3;
        return i3;
    }
}
