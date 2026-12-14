package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hi1 implements AutoCloseable {
    public final fi1 k;
    public boolean l;
    public final /* synthetic */ mi1 m;

    public hi1(mi1 mi1Var, fi1 fi1Var) {
        this.m = mi1Var;
        this.k = fi1Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.l) {
            return;
        }
        this.l = true;
        mi1 mi1Var = this.m;
        synchronized (mi1Var.r) {
            fi1 fi1Var = this.k;
            int i = fi1Var.h - 1;
            fi1Var.h = i;
            if (i == 0 && fi1Var.f) {
                mi1Var.D(fi1Var);
            }
        }
    }
}
