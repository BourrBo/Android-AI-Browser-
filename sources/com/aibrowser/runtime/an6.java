package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class an6 extends v55 implements ow5 {
    public final im3 l;
    public final long m;

    public an6(im3 im3Var, long j) {
        this.l = im3Var;
        this.m = j;
    }

    @Override // com.aibrowser.runtime.v55
    public final wd0 W() {
        return new oz4(this);
    }

    @Override // com.aibrowser.runtime.v55
    public final long a() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.v55
    public final im3 b() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return be6.d;
    }

    @Override // com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) {
        id0Var.getClass();
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }

    @Override // com.aibrowser.runtime.v55, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
