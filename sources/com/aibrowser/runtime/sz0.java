package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sz0 implements fn5 {
    public final AtomicReference a;

    public sz0(fn5 fn5Var) {
        this.a = new AtomicReference(fn5Var);
    }

    @Override // com.aibrowser.runtime.fn5
    public final Iterator iterator() {
        fn5 fn5Var = (fn5) this.a.getAndSet(null);
        if (fn5Var != null) {
            return fn5Var.iterator();
        }
        lw.r("This sequence can be consumed only once.");
        return null;
    }
}
