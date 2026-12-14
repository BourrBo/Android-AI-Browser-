package com.aibrowser.runtime;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j80 implements od3, ld3, AutoCloseable {
    public final od3 k;
    public final h80 l;
    public final rd3 m;
    public boolean n;
    public boolean o;
    public boolean p;
    public iv q;

    public j80(od3 od3Var, h80 h80Var) {
        od3Var.getClass();
        h80Var.getClass();
        this.k = od3Var;
        this.l = h80Var;
        this.m = new rd3(this, true);
        this.n = h80Var.k.a();
        d();
    }

    @Override // com.aibrowser.runtime.ld3
    public final void b(od3 od3Var, bd3 bd3Var) {
        d();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean zIsTerminated;
        if (this.p) {
            return;
        }
        this.p = true;
        AutoCloseable autoCloseable = this.q;
        if (autoCloseable != null) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else {
                if (!(autoCloseable instanceof ExecutorService)) {
                    zu3.m();
                    return;
                }
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        this.q = null;
        if (this.o) {
            this.k.m().f(this);
        }
        this.m.g(cd3.k);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0011 A[PHI: r1
  0x0011: PHI (r1v3 com.aibrowser.runtime.cd3) = (r1v0 com.aibrowser.runtime.cd3), (r1v2 com.aibrowser.runtime.cd3) binds: [B:6:0x000f, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    public final void d() {
        if (this.p) {
            return;
        }
        cd3 cd3Var = this.k.m().i;
        cd3 cd3Var2 = cd3.k;
        if (cd3Var == cd3Var2) {
            cd3Var = cd3Var2;
        } else if (!this.n) {
            cd3Var2 = cd3.m;
            if (cd3Var.compareTo(cd3Var2) >= 0) {
                cd3Var = cd3Var2;
            }
        }
        this.m.g(cd3Var);
    }

    @Override // com.aibrowser.runtime.od3
    public final rd3 m() {
        return this.m;
    }
}
