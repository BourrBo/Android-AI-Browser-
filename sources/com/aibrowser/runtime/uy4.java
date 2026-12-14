package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uy4 implements mn5 {
    public final ty4 k;

    public uy4(ty4 ty4Var) {
        this.k = ty4Var;
    }

    @Override // com.aibrowser.runtime.mn5
    public final void K(int i) {
        this.k.y(1);
    }

    @Override // com.aibrowser.runtime.mn5
    public final void V(byte[] bArr) {
        this.k.y(bArr.length);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.k.close();
    }

    @Override // com.aibrowser.runtime.mn5
    public final long getPosition() {
        return this.k.getPosition();
    }

    @Override // com.aibrowser.runtime.mn5
    public final byte[] h(int i) {
        return this.k.h(i);
    }

    @Override // com.aibrowser.runtime.mn5
    public final boolean i() {
        return this.k.i();
    }

    @Override // com.aibrowser.runtime.mn5
    public final void o(int i, byte[] bArr) {
        this.k.y(i);
    }

    @Override // com.aibrowser.runtime.mn5
    public final int peek() {
        return this.k.peek();
    }

    @Override // com.aibrowser.runtime.mn5
    public final int read(byte[] bArr, int i, int i2) {
        return this.k.read(bArr, 0, 10);
    }

    @Override // com.aibrowser.runtime.mn5
    public final int read(byte[] bArr) {
        return this.k.read(bArr);
    }

    @Override // com.aibrowser.runtime.mn5
    public final int read() {
        return this.k.read();
    }
}
