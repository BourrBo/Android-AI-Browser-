package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ee3 implements Runnable {
    public Runnable k;
    public final /* synthetic */ fe3 l;

    public ee3(fe3 fe3Var, Runnable runnable) {
        this.l = fe3Var;
        this.k = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        while (true) {
            try {
                this.k.run();
            } catch (Throwable th) {
                be8.a(iq1.k, th);
            }
            try {
                Runnable runnableI0 = this.l.i0();
                if (runnableI0 == null) {
                    return;
                }
                this.k = runnableI0;
                i++;
                if (i >= 16) {
                    fe3 fe3Var = this.l;
                    if (he.i0(fe3Var.n, fe3Var)) {
                        fe3 fe3Var2 = this.l;
                        he.h0(fe3Var2.n, fe3Var2, this);
                        return;
                    }
                }
            } catch (Throwable th2) {
                fe3 fe3Var3 = this.l;
                synchronized (fe3Var3.q) {
                    fe3.r.decrementAndGet(fe3Var3);
                    throw th2;
                }
            }
        }
    }
}
