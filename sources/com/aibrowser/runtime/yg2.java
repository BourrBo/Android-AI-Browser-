package com.aibrowser.runtime;

import java.io.IOException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yg2 extends wg2 {
    public long o;
    public boolean p;
    public final /* synthetic */ bh2 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg2(bh2 bh2Var, zh2 zh2Var) {
        super(bh2Var, zh2Var);
        zh2Var.getClass();
        this.q = bh2Var;
        this.o = -1L;
        this.p = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zH;
        if (this.m) {
            return;
        }
        if (this.p) {
            TimeZone timeZone = mz6.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zH = mz6.h(this, 100);
            } catch (IOException unused) {
                zH = false;
            }
            if (!zH) {
                this.q.b.f();
                a(bh2.f);
            }
        }
        this.m = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ed, code lost:
    
        if (r18.p == false) goto L52;
     */
    @Override // com.aibrowser.runtime.wg2, com.aibrowser.runtime.ow5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long l(com.aibrowser.runtime.id0 r19, long r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.yg2.l(com.aibrowser.runtime.id0, long):long");
    }
}
