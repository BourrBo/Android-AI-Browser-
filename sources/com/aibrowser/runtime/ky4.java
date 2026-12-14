package com.aibrowser.runtime;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ky4 extends y36 {
    public ud0 k;
    public final File l;

    public ky4(File file) {
        this.k = null;
        this.l = null;
        this.k = new ud0(file);
        this.l = file;
    }

    @Override // com.aibrowser.runtime.y36
    public final int J() {
        return this.k.readUnsignedShort();
    }

    @Override // com.aibrowser.runtime.y36
    public final long a() {
        return this.k.getFilePointer();
    }

    @Override // com.aibrowser.runtime.y36
    public final InputStream b() {
        return new FileInputStream(this.l);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ud0 ud0Var = this.k;
        if (ud0Var != null) {
            ud0Var.close();
            this.k = null;
        }
    }

    @Override // com.aibrowser.runtime.y36
    public final long d() {
        return this.l.length();
    }

    @Override // com.aibrowser.runtime.y36
    public final int read() {
        return this.k.read();
    }

    @Override // com.aibrowser.runtime.y36
    public final void seek(long j) throws IOException {
        this.k.seek(j);
    }

    @Override // com.aibrowser.runtime.y36
    public final long w() {
        return this.k.readLong();
    }

    @Override // com.aibrowser.runtime.y36
    public final short x() {
        return this.k.readShort();
    }

    @Override // com.aibrowser.runtime.y36
    public final int read(byte[] bArr, int i, int i2) {
        return this.k.read(bArr, i, i2);
    }
}
