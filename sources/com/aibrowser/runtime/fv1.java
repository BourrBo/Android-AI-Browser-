package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fv1 extends gv1 {
    public final Runnable m;

    public fv1(long j, Runnable runnable) {
        super(j);
        this.m = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.m.run();
    }

    @Override // com.aibrowser.runtime.gv1
    public final String toString() {
        return super.toString() + this.m;
    }
}
