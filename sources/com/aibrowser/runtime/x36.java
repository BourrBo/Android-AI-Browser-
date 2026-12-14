package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x36 extends y36 {
    public final ky4 k;

    public x36(ky4 ky4Var) {
        this.k = ky4Var;
    }

    @Override // com.aibrowser.runtime.y36
    public final int J() {
        return this.k.k.readUnsignedShort();
    }

    @Override // com.aibrowser.runtime.y36
    public final long a() {
        return this.k.k.getFilePointer();
    }

    @Override // com.aibrowser.runtime.y36
    public final InputStream b() {
        return this.k.b();
    }

    @Override // com.aibrowser.runtime.y36
    public final long d() {
        return this.k.l.length();
    }

    @Override // com.aibrowser.runtime.y36
    public final int read() {
        return this.k.k.read();
    }

    @Override // com.aibrowser.runtime.y36
    public final void seek(long j) throws IOException {
        this.k.seek(j);
    }

    @Override // com.aibrowser.runtime.y36
    public final long w() {
        return this.k.k.readLong();
    }

    @Override // com.aibrowser.runtime.y36
    public final short x() {
        return this.k.k.readShort();
    }

    @Override // com.aibrowser.runtime.y36
    public final int read(byte[] bArr, int i, int i2) {
        return this.k.k.read(bArr, i, i2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
