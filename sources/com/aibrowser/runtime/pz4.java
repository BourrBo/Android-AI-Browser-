package com.aibrowser.runtime;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pz4 implements Runnable {
    public final gk0 k;
    public volatile AtomicInteger l = new AtomicInteger(0);
    public final /* synthetic */ sz4 m;

    public pz4(sz4 sz4Var, gk0 gk0Var) {
        this.m = sz4Var;
        this.k = gk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar;
        String strConcat = "OkHttp ".concat(this.m.l.a.h());
        sz4 sz4Var = this.m;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            sz4Var.o.h();
            boolean z = false;
            try {
                try {
                    try {
                        this.k.b(sz4Var.g());
                        oVar = sz4Var.k.a;
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            dc dcVar = jn4.a;
                            dc dcVar2 = jn4.a;
                            StringBuilder sb = new StringBuilder("Callback failure for ");
                            sb.append((sz4Var.A ? "canceled " : "") + "call to " + sz4Var.l.a.h());
                            dcVar2.b(sb.toString(), 4, e);
                        } else {
                            this.k.c(e);
                        }
                        oVar = sz4Var.k.a;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        sz4Var.cancel();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            iOException.initCause(th);
                            this.k.c(iOException);
                        }
                        if (!(th instanceof InterruptedException)) {
                            throw th;
                        }
                        Thread.currentThread().interrupt();
                        oVar = sz4Var.k.a;
                    }
                } catch (Throwable th2) {
                    o oVar2 = sz4Var.k.a;
                    oVar2.getClass();
                    o.G(oVar2, null, null, this, 3);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
            oVar.getClass();
            o.G(oVar, null, null, this, 3);
            threadCurrentThread.setName(name);
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
