package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class n56 extends j56 {
    public final Runnable m;

    public n56(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.m = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.m.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.m;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(b91.z(runnable));
        sb.append(", ");
        sb.append(this.k);
        sb.append(", ");
        return l8.j(sb, this.l ? "Blocking" : "Non-blocking", ']');
    }
}
