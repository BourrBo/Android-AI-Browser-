package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qh2 implements ow5 {
    public final long k;
    public boolean l;
    public final id0 m = new id0();
    public final id0 n = new id0();
    public boolean o;
    public final /* synthetic */ sh2 p;

    public qh2(sh2 sh2Var, long j, boolean z) {
        this.p = sh2Var;
        this.k = j;
        this.l = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        sh2 sh2Var = this.p;
        synchronized (sh2Var) {
            this.o = true;
            id0 id0Var = this.n;
            j = id0Var.l;
            id0Var.a();
            sh2Var.notifyAll();
        }
        if (j > 0) {
            sh2 sh2Var2 = this.p;
            TimeZone timeZone = mz6.a;
            sh2Var2.l.m(j);
        }
        this.p.a();
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return this.p.t;
    }

    @Override // com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) throws Throwable {
        boolean z;
        Throwable tz5Var;
        long j2;
        long jL;
        id0Var.getClass();
        long j3 = 0;
        if (j < 0) {
            lw.e(gt2.j("byteCount < 0: ", j));
            return 0L;
        }
        while (true) {
            sh2 sh2Var = this.p;
            synchronized (sh2Var) {
                sh2Var.l.getClass();
                ph2 ph2Var = sh2Var.s;
                z = true;
                boolean z2 = ph2Var.m || ph2Var.k;
                if (z2) {
                    sh2Var.t.h();
                }
                try {
                    if (sh2Var.g() == null || this.l) {
                        tz5Var = null;
                    } else {
                        tz5Var = sh2Var.w;
                        if (tz5Var == null) {
                            ju1 ju1VarG = sh2Var.g();
                            ju1VarG.getClass();
                            tz5Var = new tz5(ju1VarG);
                        }
                    }
                    if (this.o) {
                        throw new IOException("stream closed");
                    }
                    id0 id0Var2 = this.n;
                    long j4 = id0Var2.l;
                    if (j4 > j3) {
                        jL = id0Var2.l(id0Var, Math.min(j, j4));
                        cv6.b(sh2Var.m, jL, 0L, 2);
                        long jA = sh2Var.m.a();
                        if (tz5Var == null) {
                            j2 = j3;
                            if (jA >= sh2Var.l.B.a() / 2) {
                                sh2Var.l.x(jA, sh2Var.k);
                                cv6.b(sh2Var.m, 0L, jA, 1);
                            }
                        } else {
                            j2 = j3;
                        }
                        z = false;
                    } else {
                        j2 = j3;
                        if (this.l || tz5Var != null) {
                            z = false;
                        } else {
                            try {
                                sh2Var.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        }
                        jL = -1;
                    }
                    if (z2) {
                        sh2Var.t.k();
                    }
                } catch (Throwable th) {
                    if (z2) {
                        sh2Var.t.k();
                    }
                    throw th;
                }
            }
            this.p.l.A.getClass();
            if (!z) {
                if (jL != -1) {
                    return jL;
                }
                if (tz5Var == null) {
                    return -1L;
                }
                throw tz5Var;
            }
            j3 = j2;
        }
    }
}
