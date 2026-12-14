package com.aibrowser.runtime;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l50 extends m0 {
    public final Thread o;
    public final dv1 p;

    public l50(u21 u21Var, Thread thread, dv1 dv1Var) {
        super(u21Var, true);
        this.o = thread;
        this.p = dv1Var;
    }

    @Override // com.aibrowser.runtime.kt2
    public final void n(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.o;
        if (qp2.o(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
