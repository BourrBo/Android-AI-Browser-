package com.aibrowser.runtime;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jv1 extends z52 {
    public final long l;
    public final boolean m;
    public boolean n;
    public long o;
    public boolean p;
    public boolean q;
    public final /* synthetic */ ld1 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv1(ld1 ld1Var, xs5 xs5Var, long j, boolean z) {
        super(xs5Var);
        xs5Var.getClass();
        this.r = ld1Var;
        this.l = j;
        this.m = z;
        this.p = z;
    }

    @Override // com.aibrowser.runtime.z52, com.aibrowser.runtime.xs5
    public final void N(id0 id0Var, long j) throws IOException {
        if (this.q) {
            lw.r("closed");
            return;
        }
        long j2 = this.l;
        if (j2 != -1 && this.o + j > j2) {
            throw new ProtocolException("expected " + this.l + " bytes but received " + (this.o + j));
        }
        try {
            if (this.p) {
                this.p = false;
                ((sz4) this.r.c).n.getClass();
            }
            this.k.N(id0Var, j);
            this.o += j;
        } catch (IOException e) {
            IOException iOExceptionA = a(e);
            iOExceptionA.getClass();
            throw iOExceptionA;
        }
    }

    public final IOException a(IOException iOException) {
        if (this.n) {
            return iOException;
        }
        this.n = true;
        return ld1.d(this.r, this.m, iOException, 4);
    }

    @Override // com.aibrowser.runtime.z52, com.aibrowser.runtime.xs5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.q) {
            return;
        }
        this.q = true;
        long j = this.l;
        if (j != -1 && this.o != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            a(null);
        } catch (IOException e) {
            IOException iOExceptionA = a(e);
            iOExceptionA.getClass();
            throw iOExceptionA;
        }
    }

    @Override // com.aibrowser.runtime.z52, com.aibrowser.runtime.xs5, java.io.Flushable
    public final void flush() throws IOException {
        try {
            super.flush();
        } catch (IOException e) {
            IOException iOExceptionA = a(e);
            iOExceptionA.getClass();
            throw iOExceptionA;
        }
    }
}
