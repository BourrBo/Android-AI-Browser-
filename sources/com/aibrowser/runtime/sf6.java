package com.aibrowser.runtime;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sf6 implements Executor {
    public final Executor k;
    public Runnable m;
    public final ArrayDeque l = new ArrayDeque();
    public final Object n = new Object();

    public sf6(Executor executor) {
        this.k = executor;
    }

    public final void a() {
        synchronized (this.n) {
            Object objPoll = this.l.poll();
            Runnable runnable = (Runnable) objPoll;
            this.m = runnable;
            if (objPoll != null) {
                this.k.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.n) {
            this.l.offer(new ke(runnable, this, (byte) 7));
            if (this.m == null) {
                a();
            }
        }
    }
}
