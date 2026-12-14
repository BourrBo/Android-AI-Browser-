package com.aibrowser.runtime;

import android.content.res.TypedArray;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j84 implements AutoCloseable {
    public final f84 k;
    public i84 l;
    public boolean m;

    public j84(f84 f84Var) {
        f84Var.getClass();
        this.k = f84Var;
        if (f84Var.m) {
            lw.r("External activity host is closed.");
            throw null;
        }
        f84Var.l.add(this);
    }

    public static void j(i84 i84Var) {
        boolean zIsTerminated;
        boolean zIsTerminated2;
        if (i84Var.f) {
            return;
        }
        i84Var.f = true;
        AutoCloseable autoCloseable = i84Var.a;
        AutoCloseable autoCloseable2 = i84Var.c;
        i84Var.a = null;
        i84Var.c = null;
        i84Var.d = null;
        TimeUnit timeUnit = TimeUnit.DAYS;
        boolean z = false;
        if (autoCloseable != null) {
            try {
                gt2.z(autoCloseable);
            } catch (Throwable th) {
                if (autoCloseable2 != null) {
                    if (autoCloseable2 instanceof AutoCloseable) {
                        autoCloseable2.close();
                    } else if (autoCloseable2 instanceof ExecutorService) {
                        ExecutorService executorService = (ExecutorService) autoCloseable2;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, timeUnit);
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
                    } else {
                        if (!(autoCloseable2 instanceof TypedArray)) {
                            zu3.m();
                            return;
                        }
                        ((TypedArray) autoCloseable2).recycle();
                    }
                }
                throw th;
            }
        }
        if (autoCloseable2 != null) {
            if (autoCloseable2 instanceof AutoCloseable) {
                autoCloseable2.close();
                return;
            }
            if (!(autoCloseable2 instanceof ExecutorService)) {
                if (autoCloseable2 instanceof TypedArray) {
                    ((TypedArray) autoCloseable2).recycle();
                    return;
                } else {
                    zu3.m();
                    return;
                }
            }
            ExecutorService executorService2 = (ExecutorService) autoCloseable2;
            if (executorService2 == ForkJoinPool.commonPool() || (zIsTerminated2 = executorService2.isTerminated())) {
                return;
            }
            executorService2.shutdown();
            while (!zIsTerminated2) {
                try {
                    zIsTerminated2 = executorService2.awaitTermination(1L, timeUnit);
                } catch (InterruptedException unused2) {
                    if (!z) {
                        executorService2.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public final void a(i84 i84Var, z72 z72Var) {
        z72 z72Var2;
        i84 i84Var2 = this.l;
        if (i84Var2 != i84Var || i84Var.e) {
            return;
        }
        i84Var.e = true;
        i84Var.d = z72Var;
        if (!this.k.o || i84Var2 == null || (z72Var2 = i84Var2.d) == null) {
            return;
        }
        this.l = null;
        j(i84Var2);
        z72Var2.a();
    }

    public final void b(k82 k82Var) {
        d(false, new j73(k82Var, (byte) 1));
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.m = true;
        f84 f84Var = this.k;
        f84Var.getClass();
        f84Var.l.remove(this);
        i84 i84Var = this.l;
        this.l = null;
        if (i84Var != null) {
            j(i84Var);
        }
    }

    public final void d(boolean z, o82 o82Var) {
        Object a65Var;
        if (this.m) {
            lw.r("External activity owner is closed.");
            return;
        }
        i84 i84Var = this.l;
        this.l = null;
        if (i84Var != null) {
            j(i84Var);
        }
        f84 f84Var = this.k;
        if (f84Var.m) {
            lw.r("External activity host is closed.");
            return;
        }
        i84 i84Var2 = new i84((AutoCloseable) f84Var.k.a(), z);
        this.l = i84Var2;
        try {
            AutoCloseable autoCloseable = (AutoCloseable) o82Var.invoke(new gl1((Object) this, (Object) i84Var2, (byte) 17), new m73(this, i84Var2, (byte) 7));
            if (i84Var2.f) {
                gt2.r(autoCloseable);
            } else {
                i84Var2.c = autoCloseable;
            }
            a65Var = nm6.a;
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (b65.a(a65Var) != null) {
            if (this.l == i84Var2) {
                this.l = null;
            }
            j(i84Var2);
        }
        et2.M(a65Var);
    }
}
