package com.aibrowser.runtime;

import java.io.InterruptedIOException;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ph2 implements xs5 {
    public final boolean k;
    public final id0 l = new id0();
    public boolean m;
    public final /* synthetic */ sh2 n;

    public ph2(sh2 sh2Var, boolean z) {
        this.n = sh2Var;
        this.k = z;
    }

    @Override // com.aibrowser.runtime.xs5
    public final void N(id0 id0Var, long j) {
        TimeZone timeZone = mz6.a;
        id0 id0Var2 = this.l;
        id0Var2.N(id0Var, j);
        while (id0Var2.l >= 16384) {
            a(false);
        }
    }

    public final void a(boolean z) {
        long jMin;
        boolean z2;
        sh2 sh2Var = this.n;
        synchronized (sh2Var) {
            sh2Var.u.h();
            while (sh2Var.n >= sh2Var.o && !this.k && !this.m && sh2Var.g() == null) {
                try {
                    try {
                        sh2Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    sh2Var.u.k();
                    throw th;
                }
            }
            sh2Var.u.k();
            sh2Var.b();
            jMin = Math.min(sh2Var.o - sh2Var.n, this.l.l);
            sh2Var.n += jMin;
            z2 = z && jMin == this.l.l;
        }
        this.n.u.h();
        try {
            sh2 sh2Var2 = this.n;
            sh2Var2.l.t(sh2Var2.k, z2, this.l, jMin);
        } finally {
            this.n.u.k();
        }
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        sh2 sh2Var = this.n;
        TimeZone timeZone = mz6.a;
        synchronized (sh2Var) {
            if (this.m) {
                return;
            }
            boolean z = sh2Var.g() == null;
            sh2 sh2Var2 = this.n;
            if (!sh2Var2.s.k) {
                if (this.l.l > 0) {
                    while (this.l.l > 0) {
                        a(true);
                    }
                } else if (z) {
                    sh2Var2.l.t(sh2Var2.k, true, null, 0L);
                }
            }
            sh2 sh2Var3 = this.n;
            synchronized (sh2Var3) {
                this.m = true;
                sh2Var3.notifyAll();
            }
            this.n.l.H.flush();
            this.n.a();
        }
    }

    @Override // com.aibrowser.runtime.xs5
    public final be6 e() {
        return this.n.u;
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Flushable
    public final void flush() {
        sh2 sh2Var = this.n;
        TimeZone timeZone = mz6.a;
        synchronized (sh2Var) {
            sh2Var.b();
        }
        while (this.l.l > 0) {
            a(false);
            this.n.l.H.flush();
        }
    }
}
