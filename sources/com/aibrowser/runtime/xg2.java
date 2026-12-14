package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xg2 implements xs5 {
    public final b62 k;
    public boolean l;
    public final /* synthetic */ bh2 m;

    public xg2(bh2 bh2Var) {
        this.m = bh2Var;
        this.k = new b62(((nz4) bh2Var.c.n).k.e());
    }

    @Override // com.aibrowser.runtime.xs5
    public final void N(id0 id0Var, long j) {
        if (this.l) {
            lw.r("closed");
            return;
        }
        if (j == 0) {
            return;
        }
        nz4 nz4Var = (nz4) this.m.c.n;
        if (nz4Var.m) {
            lw.r("closed");
            return;
        }
        nz4Var.l.n0(j);
        nz4Var.a();
        nz4Var.A("\r\n");
        nz4Var.N(id0Var, j);
        nz4Var.A("\r\n");
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.l) {
            return;
        }
        this.l = true;
        ((nz4) this.m.c.n).A("0\r\n\r\n");
        ((nz4) this.m.c.n).flush();
        b62 b62Var = this.k;
        be6 be6Var = b62Var.e;
        b62Var.e = be6.d;
        be6Var.a();
        be6Var.b();
        this.m.d = (byte) 3;
    }

    @Override // com.aibrowser.runtime.xs5
    public final be6 e() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Flushable
    public final synchronized void flush() {
        if (this.l) {
            return;
        }
        ((nz4) this.m.c.n).flush();
    }
}
