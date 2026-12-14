package com.aibrowser.runtime;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sx1 implements xs5 {
    public final /* synthetic */ byte k = 1;
    public boolean l;
    public final Object m;
    public final Object n;

    public sx1(bh2 bh2Var) {
        this.n = bh2Var;
        this.m = new b62(((nz4) bh2Var.c.n).k.e());
    }

    @Override // com.aibrowser.runtime.xs5
    public final void N(id0 id0Var, long j) throws EOFException {
        byte b = this.k;
        Object obj = this.n;
        switch (b) {
            case 0:
                if (this.l) {
                    id0Var.g0(j);
                } else {
                    try {
                        ((xs5) this.m).N(id0Var, j);
                    } catch (IOException e) {
                        this.l = true;
                        ((f0) obj).A(e);
                        return;
                    }
                }
                break;
            default:
                if (!this.l) {
                    kz6.b(id0Var.l, 0L, j);
                    ((nz4) ((bh2) obj).c.n).N(id0Var, j);
                } else {
                    lw.r("closed");
                }
                break;
        }
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte b = this.k;
        Object obj = this.m;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                try {
                    ((xs5) obj).close();
                } catch (IOException e) {
                    this.l = true;
                    ((f0) obj2).A(e);
                    return;
                }
                break;
            default:
                bh2 bh2Var = (bh2) obj2;
                if (!this.l) {
                    this.l = true;
                    ((nz4) bh2Var.c.n).flush();
                    b62 b62Var = (b62) obj;
                    be6 be6Var = b62Var.e;
                    b62Var.e = be6.d;
                    be6Var.a();
                    be6Var.b();
                    bh2Var.d = (byte) 3;
                    break;
                }
                break;
        }
    }

    @Override // com.aibrowser.runtime.xs5
    public final be6 e() {
        byte b = this.k;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((xs5) obj).e();
            default:
                return (b62) obj;
        }
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Flushable
    public final void flush() {
        byte b = this.k;
        Object obj = this.n;
        switch (b) {
            case 0:
                try {
                    ((xs5) this.m).flush();
                } catch (IOException e) {
                    this.l = true;
                    ((f0) obj).A(e);
                    return;
                }
                break;
            default:
                if (!this.l) {
                    ((nz4) ((bh2) obj).c.n).flush();
                    break;
                }
                break;
        }
    }

    public sx1(xs5 xs5Var, f0 f0Var) {
        this.m = xs5Var;
        this.n = f0Var;
    }
}
