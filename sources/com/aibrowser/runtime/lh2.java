package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lh2 implements Closeable {
    public static final lo5 K;
    public final g12 A;
    public final lo5 B;
    public lo5 C;
    public final cv6 D;
    public long E;
    public long F;
    public final oz5 G;
    public final th2 H;
    public final h2 I;
    public final LinkedHashSet J;
    public final jh2 k;
    public final LinkedHashMap l = new LinkedHashMap();
    public final String m;
    public int n;
    public int o;
    public boolean p;
    public final p56 q;
    public final o56 r;
    public final o56 s;
    public final o56 t;
    public final vj8 u;
    public long v;
    public long w;
    public long x;
    public long y;
    public long z;

    static {
        lo5 lo5Var = new lo5();
        lo5Var.b(4, 65535);
        lo5Var.b(5, 16384);
        K = lo5Var;
    }

    public lh2(cp cpVar) {
        this.k = (jh2) cpVar.e;
        String str = (String) cpVar.d;
        if (str == null) {
            qp2.m0("connectionName");
            throw null;
        }
        this.m = str;
        byte b = 3;
        this.o = 3;
        p56 p56Var = (p56) cpVar.b;
        this.q = p56Var;
        o56 o56VarD = p56Var.d();
        this.r = o56VarD;
        this.s = p56Var.d();
        this.t = p56Var.d();
        this.u = vj8.v;
        this.A = (g12) cpVar.f;
        lo5 lo5Var = new lo5();
        lo5Var.b(4, 16777216);
        this.B = lo5Var;
        lo5 lo5Var2 = K;
        this.C = lo5Var2;
        this.D = new cv6(0);
        this.F = lo5Var2.a();
        oz5 oz5Var = (oz5) cpVar.c;
        if (oz5Var == null) {
            qp2.m0("socket");
            throw null;
        }
        this.G = oz5Var;
        this.H = new th2((nz4) oz5Var.n);
        this.I = new h2((Object) this, (Object) new oh2((oz4) oz5Var.m), (byte) 11);
        this.J = new LinkedHashSet();
        int i = cpVar.a;
        if (i != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            o56VarD.g(new ii1(str.concat(" ping"), new eh2(this, nanos), b), nanos);
        }
    }

    public final void a(ju1 ju1Var, ju1 ju1Var2, IOException iOException) {
        int i;
        Object[] array;
        TimeZone timeZone = mz6.a;
        try {
            j(ju1Var);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.l.isEmpty()) {
                array = null;
            } else {
                array = this.l.values().toArray(new sh2[0]);
                this.l.clear();
            }
        }
        sh2[] sh2VarArr = (sh2[]) array;
        if (sh2VarArr != null) {
            for (sh2 sh2Var : sh2VarArr) {
                try {
                    sh2Var.c(ju1Var2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.H.close();
        } catch (IOException unused3) {
        }
        try {
            ((Socket) ((o) this.G.l).l).close();
        } catch (IOException unused4) {
        }
        this.r.l();
        this.s.l();
        this.t.l();
    }

    public final sh2 b(int i) {
        sh2 sh2Var;
        synchronized (this) {
            sh2Var = (sh2) this.l.get(Integer.valueOf(i));
        }
        return sh2Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(ju1.NO_ERROR, ju1.CANCEL, null);
    }

    public final sh2 d(int i) {
        sh2 sh2Var;
        synchronized (this) {
            sh2Var = (sh2) this.l.remove(Integer.valueOf(i));
            notifyAll();
        }
        return sh2Var;
    }

    public final void j(ju1 ju1Var) {
        synchronized (this.H) {
            synchronized (this) {
                if (this.p) {
                    return;
                }
                this.p = true;
                this.H.j(this.n, ju1Var, kz6.a);
            }
        }
    }

    public final void m(long j) {
        synchronized (this) {
            try {
                cv6.b(this.D, j, 0L, 2);
                long jA = this.D.a();
                if (jA >= this.B.a() / 2) {
                    x(jA, 0);
                    cv6.b(this.D, 0L, jA, 1);
                }
                g12 g12Var = this.A;
                cv6 cv6Var = this.D;
                g12Var.getClass();
                cv6Var.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t(int i, boolean z, id0 id0Var, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.H.b(z, i, id0Var, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j2 = this.E;
                            j3 = this.F;
                            if (j2 >= j3) {
                                if (!this.l.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.H.m);
                j4 = iMin;
                this.E += j4;
            }
            j -= j4;
            this.H.b(z && j == 0, i, id0Var, iMin);
        }
    }

    public final void w(final int i, final ju1 ju1Var) {
        o56.b(this.r, this.m + '[' + i + "] writeSynReset", new z72() { // from class: com.aibrowser.runtime.gh2
            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                lh2 lh2Var = this.k;
                try {
                    lh2Var.H.w(i, ju1Var);
                } catch (IOException e) {
                    ju1 ju1Var2 = ju1.PROTOCOL_ERROR;
                    lh2Var.a(ju1Var2, ju1Var2, e);
                }
                return nm6.a;
            }
        });
    }

    public final void x(final long j, final int i) {
        o56.b(this.r, this.m + '[' + i + "] windowUpdate", new z72() { // from class: com.aibrowser.runtime.fh2
            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                lh2 lh2Var = this.k;
                int i2 = i;
                try {
                    lh2Var.H.x(j, i2);
                } catch (IOException e) {
                    ju1 ju1Var = ju1.PROTOCOL_ERROR;
                    lh2Var.a(ju1Var, ju1Var, e);
                }
                return nm6.a;
            }
        });
    }
}
