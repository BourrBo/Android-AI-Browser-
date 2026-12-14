package com.aibrowser.runtime;

import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v74 implements xs5 {
    public final FileOutputStream k;
    public final be6 l;

    public v74(FileOutputStream fileOutputStream, be6 be6Var) {
        this.k = fileOutputStream;
        this.l = be6Var;
    }

    @Override // com.aibrowser.runtime.xs5
    public final void N(id0 id0Var, long j) throws IOException {
        hw7.b(id0Var.l, 0L, j);
        while (j > 0) {
            this.l.f();
            xj5 xj5Var = id0Var.k;
            xj5Var.getClass();
            int iMin = (int) Math.min(j, xj5Var.c - xj5Var.b);
            this.k.write(xj5Var.a, xj5Var.b, iMin);
            int i = xj5Var.b + iMin;
            xj5Var.b = i;
            long j2 = iMin;
            j -= j2;
            id0Var.l -= j2;
            if (i == xj5Var.c) {
                id0Var.k = xj5Var.a();
                ak5.a(xj5Var);
            }
        }
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.k.close();
    }

    @Override // com.aibrowser.runtime.xs5
    public final be6 e() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Flushable
    public final void flush() throws IOException {
        this.k.flush();
    }

    public final String toString() {
        return "sink(" + this.k + ')';
    }
}
