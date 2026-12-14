package com.aibrowser.runtime;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kv1 extends a62 {
    public final long l;
    public final boolean m;
    public long n;
    public boolean o;
    public boolean p;
    public boolean q;
    public final /* synthetic */ ld1 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv1(ld1 ld1Var, ow5 ow5Var, long j, boolean z) {
        super(ow5Var);
        ow5Var.getClass();
        this.r = ld1Var;
        this.l = j;
        this.m = z;
        this.o = true;
        if (j == 0) {
            a(null);
        }
    }

    public final IOException a(IOException iOException) {
        if (this.p) {
            return iOException;
        }
        this.p = true;
        if (iOException == null && this.o) {
            this.o = false;
            ((sz4) this.r.c).n.getClass();
        }
        return ld1.d(this.r, this.m, iOException, 8);
    }

    @Override // com.aibrowser.runtime.a62, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.q) {
            return;
        }
        this.q = true;
        try {
            super.close();
            a(null);
        } catch (IOException e) {
            IOException iOExceptionA = a(e);
            iOExceptionA.getClass();
            throw iOExceptionA;
        }
    }

    @Override // com.aibrowser.runtime.a62, com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) throws IOException {
        id0Var.getClass();
        if (this.q) {
            lw.r("closed");
            return 0L;
        }
        try {
            long jL = this.k.l(id0Var, j);
            if (this.o) {
                this.o = false;
                ((sz4) this.r.c).n.getClass();
            }
            if (jL == -1) {
                a(null);
                return -1L;
            }
            long j2 = this.n + jL;
            long j3 = this.l;
            if (j3 != -1 && j2 > j3) {
                throw new ProtocolException("expected " + this.l + " bytes but received " + j2);
            }
            this.n = j2;
            if (((mv1) this.r.e).b()) {
                a(null);
            }
            return jL;
        } catch (IOException e) {
            IOException iOExceptionA = a(e);
            iOExceptionA.getClass();
            throw iOExceptionA;
        }
    }
}
