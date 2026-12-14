package com.aibrowser.runtime;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nf0 implements ow5 {
    public final ByteBuffer k;
    public final int l;

    public nf0(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        this.k = byteBufferSlice;
        this.l = byteBufferSlice.capacity();
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return be6.d;
    }

    @Override // com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) {
        ByteBuffer byteBuffer = this.k;
        int iPosition = byteBuffer.position();
        int i = this.l;
        if (iPosition == i) {
            return -1L;
        }
        int iPosition2 = (int) (((long) byteBuffer.position()) + j);
        if (iPosition2 <= i) {
            i = iPosition2;
        }
        byteBuffer.limit(i);
        return id0Var.write(byteBuffer);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
