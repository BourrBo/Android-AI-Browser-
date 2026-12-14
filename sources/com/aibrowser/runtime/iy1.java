package com.aibrowser.runtime;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class iy1 implements ow5 {
    public final lw2 k;
    public long l;
    public boolean m;

    public iy1(lw2 lw2Var, long j) {
        this.k = lw2Var;
        this.l = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        lw2 lw2Var = this.k;
        if (this.m) {
            return;
        }
        this.m = true;
        ReentrantLock reentrantLock = lw2Var.m;
        reentrantLock.lock();
        try {
            int i = lw2Var.l - 1;
            lw2Var.l = i;
            if (i == 0 && lw2Var.k) {
                reentrantLock.unlock();
                synchronized (lw2Var) {
                    lw2Var.n.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return be6.d;
    }

    @Override // com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) {
        long j2;
        long j3;
        int i;
        id0Var.getClass();
        if (this.m) {
            lw.r("closed");
            return 0L;
        }
        lw2 lw2Var = this.k;
        long j4 = this.l;
        if (j < 0) {
            lw.e(gt2.j("byteCount < 0: ", j));
            return 0L;
        }
        long j5 = j + j4;
        long j6 = j4;
        while (true) {
            if (j6 < j5) {
                xj5 xj5VarI0 = id0Var.i0(1);
                byte[] bArr = xj5VarI0.a;
                int i2 = xj5VarI0.c;
                j2 = -1;
                int iMin = (int) Math.min(j5 - j6, 8192 - i2);
                synchronized (lw2Var) {
                    bArr.getClass();
                    lw2Var.n.seek(j6);
                    i = 0;
                    while (true) {
                        if (i < iMin) {
                            int i3 = lw2Var.n.read(bArr, i2, iMin - i);
                            if (i3 != -1) {
                                i += i3;
                            } else if (i == 0) {
                                i = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i == -1) {
                    if (xj5VarI0.b == xj5VarI0.c) {
                        id0Var.k = xj5VarI0.a();
                        ak5.a(xj5VarI0);
                    }
                    if (j4 == j6) {
                        j3 = -1;
                        break;
                    }
                } else {
                    xj5VarI0.c += i;
                    long j7 = i;
                    j6 += j7;
                    id0Var.l += j7;
                }
            } else {
                j2 = -1;
            }
            j3 = j6 - j4;
            break;
        }
        if (j3 != j2) {
            this.l += j3;
        }
        return j3;
    }
}
