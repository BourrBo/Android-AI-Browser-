package com.aibrowser.runtime;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jl2 implements ow5 {
    public final oz4 k;
    public final Inflater l;
    public int m;
    public boolean n;

    public jl2(oz4 oz4Var, Inflater inflater) {
        this.k = oz4Var;
        this.l = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.n) {
            return;
        }
        this.l.end();
        this.n = true;
        this.k.close();
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return this.k.k.e();
    }

    @Override // com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) throws IOException {
        long j2;
        id0Var.getClass();
        while (j >= 0) {
            if (this.n) {
                lw.r("closed");
                return 0L;
            }
            oz4 oz4Var = this.k;
            Inflater inflater = this.l;
            if (j == 0) {
                j2 = 0;
            } else {
                try {
                    xj5 xj5VarI0 = id0Var.i0(1);
                    int iMin = (int) Math.min(j, 8192 - xj5VarI0.c);
                    if (inflater.needsInput() && !oz4Var.a()) {
                        xj5 xj5Var = oz4Var.l.k;
                        xj5Var.getClass();
                        int i = xj5Var.c;
                        int i2 = xj5Var.b;
                        int i3 = i - i2;
                        this.m = i3;
                        inflater.setInput(xj5Var.a, i2, i3);
                    }
                    int iInflate = inflater.inflate(xj5VarI0.a, xj5VarI0.c, iMin);
                    int i4 = this.m;
                    if (i4 != 0) {
                        int remaining = i4 - inflater.getRemaining();
                        this.m -= remaining;
                        oz4Var.L(remaining);
                    }
                    if (iInflate > 0) {
                        xj5VarI0.c += iInflate;
                        j2 = iInflate;
                        id0Var.l += j2;
                    } else {
                        if (xj5VarI0.b == xj5VarI0.c) {
                            id0Var.k = xj5VarI0.a();
                            ak5.a(xj5VarI0);
                        }
                        j2 = 0;
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            }
            if (j2 > 0) {
                return j2;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
            if (oz4Var.a()) {
                throw new EOFException("source exhausted prematurely");
            }
        }
        lw.e(gt2.j("byteCount < 0: ", j));
        return 0L;
    }
}
