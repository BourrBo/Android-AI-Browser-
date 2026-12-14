package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ah2 extends wg2 {
    public boolean o;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.m) {
            return;
        }
        if (!this.o) {
            a(bh2.f);
        }
        this.m = true;
    }

    @Override // com.aibrowser.runtime.wg2, com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) throws IOException {
        id0Var.getClass();
        if (j < 0) {
            lw.e(gt2.j("byteCount < 0: ", j));
            return 0L;
        }
        if (this.m) {
            lw.r("closed");
            return 0L;
        }
        if (this.o) {
            return -1L;
        }
        long jL = super.l(id0Var, j);
        if (jL != -1) {
            return jL;
        }
        this.o = true;
        a(he2.l);
        return -1L;
    }
}
