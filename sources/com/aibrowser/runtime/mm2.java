package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mm2 implements ow5 {
    public final InputStream k;
    public final be6 l;

    public mm2(InputStream inputStream, be6 be6Var) {
        inputStream.getClass();
        this.k = inputStream;
        this.l = be6Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.k.close();
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) throws IOException {
        id0Var.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            lw.e(gt2.j("byteCount < 0: ", j));
            return 0L;
        }
        try {
            this.l.f();
            xj5 xj5VarI0 = id0Var.i0(1);
            int i = this.k.read(xj5VarI0.a, xj5VarI0.c, (int) Math.min(j, 8192 - xj5VarI0.c));
            if (i != -1) {
                xj5VarI0.c += i;
                long j2 = i;
                id0Var.l += j2;
                return j2;
            }
            if (xj5VarI0.b != xj5VarI0.c) {
                return -1L;
            }
            id0Var.k = xj5VarI0.a();
            ak5.a(xj5VarI0);
            return -1L;
        } catch (AssertionError e) {
            if (jz6.a(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    public final String toString() {
        return "source(" + this.k + ')';
    }
}
