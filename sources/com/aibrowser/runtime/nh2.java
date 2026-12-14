package com.aibrowser.runtime;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nh2 implements ow5 {
    public final oz4 k;
    public int l;
    public int m;
    public int n;
    public int o;

    public nh2(oz4 oz4Var) {
        this.k = oz4Var;
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return this.k.k.e();
    }

    @Override // com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) throws IOException {
        int i;
        int iM;
        id0Var.getClass();
        do {
            int i2 = this.n;
            oz4 oz4Var = this.k;
            if (i2 == 0) {
                oz4Var.L(this.o);
                this.o = 0;
                if ((this.l & 4) == 0) {
                    i = this.m;
                    int iO = kz6.o(oz4Var);
                    this.n = iO;
                    int iD = oz4Var.d() & 255;
                    this.l = oz4Var.d() & 255;
                    Logger logger = oh2.n;
                    if (logger.isLoggable(Level.FINE)) {
                        xf0 xf0Var = ch2.a;
                        logger.fine(ch2.b(true, this.m, iO, iD, this.l));
                    }
                    iM = oz4Var.m() & Integer.MAX_VALUE;
                    this.m = iM;
                    if (iD != 9) {
                        throw new IOException(iD + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long jL = oz4Var.l(id0Var, Math.min(j, i2));
                if (jL != -1) {
                    this.n -= (int) jL;
                    return jL;
                }
            }
            return -1L;
        } while (iM == i);
        lw.u("TYPE_CONTINUATION streamId changed");
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
