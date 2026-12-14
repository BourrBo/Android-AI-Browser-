package com.aibrowser.runtime;

import java.io.IOException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zi0 implements ow5 {
    public boolean k;
    public final /* synthetic */ wd0 l;
    public final /* synthetic */ ti m;
    public final /* synthetic */ nz4 n;

    public zi0(wd0 wd0Var, ti tiVar, nz4 nz4Var) {
        this.l = wd0Var;
        this.m = tiVar;
        this.n = nz4Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        boolean zH;
        if (!this.k) {
            TimeZone timeZone = mz6.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zH = mz6.h(this, 100);
            } catch (IOException unused) {
                zH = false;
            }
            if (!zH) {
                this.k = true;
                this.m.a();
            }
        }
        this.l.close();
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return this.l.e();
    }

    @Override // com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) throws Throwable {
        id0Var.getClass();
        try {
            long jL = this.l.l(id0Var, j);
            nz4 nz4Var = this.n;
            if (jL != -1) {
                id0Var.t(nz4Var.l, id0Var.l - jL, jL);
                nz4Var.a();
                return jL;
            }
            if (!this.k) {
                this.k = true;
                nz4Var.close();
            }
            return -1L;
        } catch (IOException e) {
            if (this.k) {
                throw e;
            }
            this.k = true;
            this.m.a();
            throw e;
        }
    }
}
