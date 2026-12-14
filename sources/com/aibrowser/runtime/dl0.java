package com.aibrowser.runtime;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dl0 implements fl0 {
    public final ScheduledFuture k;

    public dl0(ScheduledFuture scheduledFuture) {
        this.k = scheduledFuture;
    }

    @Override // com.aibrowser.runtime.fl0
    public final void b(Throwable th) {
        this.k.cancel(false);
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.k + ']';
    }
}
