package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class th2 implements Closeable {
    public static final Logger p = Logger.getLogger(ch2.class.getName());
    public final nz4 k;
    public final id0 l;
    public int m;
    public boolean n;
    public final ug2 o;

    public th2(nz4 nz4Var) {
        this.k = nz4Var;
        id0 id0Var = new id0();
        this.l = id0Var;
        this.m = 16384;
        this.o = new ug2(id0Var);
    }

    public final void a(lo5 lo5Var) {
        lo5Var.getClass();
        synchronized (this) {
            try {
                if (this.n) {
                    throw new IOException("closed");
                }
                int i = this.m;
                int i2 = lo5Var.a;
                if ((i2 & 32) != 0) {
                    i = lo5Var.b[5];
                }
                this.m = i;
                if (((i2 & 2) != 0 ? lo5Var.b[1] : -1) != -1) {
                    ug2 ug2Var = this.o;
                    int iMin = Math.min((i2 & 2) != 0 ? lo5Var.b[1] : -1, 16384);
                    int i3 = ug2Var.d;
                    if (i3 != iMin) {
                        if (iMin < i3) {
                            ug2Var.b = Math.min(ug2Var.b, iMin);
                        }
                        ug2Var.c = true;
                        ug2Var.d = iMin;
                        int i4 = ug2Var.h;
                        if (iMin < i4) {
                            if (iMin == 0) {
                                ce2[] ce2VarArr = ug2Var.e;
                                ix.E0(0, ce2VarArr.length, null, ce2VarArr);
                                ug2Var.f = ug2Var.e.length - 1;
                                ug2Var.g = 0;
                                ug2Var.h = 0;
                            } else {
                                ug2Var.a(i4 - iMin);
                            }
                        }
                    }
                }
                d(0, 0, 4, 1);
                this.k.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(boolean z, int i, id0 id0Var, int i2) {
        synchronized (this) {
            if (this.n) {
                throw new IOException("closed");
            }
            d(i, i2, 0, z ? 1 : 0);
            if (i2 > 0) {
                nz4 nz4Var = this.k;
                id0Var.getClass();
                nz4Var.N(id0Var, i2);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            this.n = true;
            this.k.close();
        }
    }

    public final void d(int i, int i2, int i3, int i4) {
        if (i3 != 8) {
            Level level = Level.FINE;
            Logger logger = p;
            if (logger.isLoggable(level)) {
                logger.fine(ch2.b(false, i, i2, i3, i4));
            }
        }
        if (i2 > this.m) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.m + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            lw.e(ps4.h(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = kz6.a;
        nz4 nz4Var = this.k;
        nz4Var.writeByte((i2 >>> 16) & 255);
        nz4Var.writeByte((i2 >>> 8) & 255);
        nz4Var.writeByte(i2 & 255);
        nz4Var.writeByte(i3 & 255);
        nz4Var.writeByte(i4 & 255);
        nz4Var.b(i & Integer.MAX_VALUE);
    }

    public final void flush() {
        synchronized (this) {
            if (this.n) {
                throw new IOException("closed");
            }
            this.k.flush();
        }
    }

    public final void j(int i, ju1 ju1Var, byte[] bArr) {
        synchronized (this) {
            if (this.n) {
                throw new IOException("closed");
            }
            if (ju1Var.k == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            d(0, bArr.length + 8, 7, 0);
            this.k.b(i);
            this.k.b(ju1Var.k);
            if (bArr.length != 0) {
                this.k.write(bArr);
            }
            this.k.flush();
        }
    }

    public final void m(boolean z, int i, ArrayList arrayList) {
        synchronized (this) {
            if (this.n) {
                throw new IOException("closed");
            }
            this.o.d(arrayList);
            long j = this.l.l;
            long jMin = Math.min(this.m, j);
            int i2 = j == jMin ? 4 : 0;
            if (z) {
                i2 |= 1;
            }
            d(i, (int) jMin, 1, i2);
            this.k.N(this.l, jMin);
            if (j > jMin) {
                long j2 = j - jMin;
                while (j2 > 0) {
                    long jMin2 = Math.min(this.m, j2);
                    j2 -= jMin2;
                    d(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                    this.k.N(this.l, jMin2);
                }
            }
        }
    }

    public final void t(int i, int i2, boolean z) {
        synchronized (this) {
            if (this.n) {
                throw new IOException("closed");
            }
            d(0, 8, 6, z ? 1 : 0);
            this.k.b(i);
            this.k.b(i2);
            this.k.flush();
        }
    }

    public final void w(int i, ju1 ju1Var) {
        synchronized (this) {
            if (this.n) {
                throw new IOException("closed");
            }
            if (ju1Var.k == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            d(i, 4, 3, 0);
            this.k.b(ju1Var.k);
            this.k.flush();
        }
    }

    public final void x(long j, int i) {
        synchronized (this) {
            try {
                if (this.n) {
                    throw new IOException("closed");
                }
                if (j == 0 || j > 2147483647L) {
                    throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
                }
                Logger logger = p;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(ch2.c(false, i, 4, j));
                }
                d(i, 4, 8, 0);
                this.k.b((int) j);
                this.k.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
