package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class yy5 extends z1 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // com.aibrowser.runtime.z1
    public final boolean a(y1 y1Var) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(rl3.N);
        return true;
    }

    @Override // com.aibrowser.runtime.z1
    public final g11[] b(y1 y1Var) {
        this.a.set(null);
        return he.a;
    }
}
