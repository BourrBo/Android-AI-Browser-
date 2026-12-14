package com.aibrowser.runtime;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zg2 extends wg2 {
    public long o;
    public final /* synthetic */ bh2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg2(bh2 bh2Var, zh2 zh2Var, long j) {
        super(bh2Var, zh2Var);
        zh2Var.getClass();
        this.p = bh2Var;
        this.o = j;
        if (j == 0) {
            a(he2.l);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zH;
        if (this.m) {
            return;
        }
        if (this.o != 0) {
            TimeZone timeZone = mz6.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zH = mz6.h(this, 100);
            } catch (IOException unused) {
                zH = false;
            }
            if (!zH) {
                this.p.b.f();
                a(bh2.f);
            }
        }
        this.m = true;
    }

    @Override // com.aibrowser.runtime.wg2, com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) throws IOException {
        id0Var.getClass();
        if (j < 0) {
            lw.e(gt2.j("byteCount < 0: ", j));
            return 0L;
        }
        if (this.m) {
            lw.r("closed");
            return 0L;
        }
        long j2 = this.o;
        if (j2 == 0) {
            return -1L;
        }
        long jL = super.l(id0Var, Math.min(j2, j));
        if (jL == -1) {
            this.p.b.f();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a(bh2.f);
            throw protocolException;
        }
        long j3 = this.o - jL;
        this.o = j3;
        if (j3 == 0) {
            a(he2.l);
        }
        return jL;
    }
}
