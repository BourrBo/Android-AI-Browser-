package com.aibrowser.runtime;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fj1 implements gj1 {
    public final ScheduledFuture k;

    public fj1(ScheduledFuture scheduledFuture) {
        this.k = scheduledFuture;
    }

    @Override // com.aibrowser.runtime.gj1
    public final void a() {
        this.k.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.k + ']';
    }
}
