package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mb5 implements b73, Serializable {
    public static final AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(mb5.class, Object.class, "l");
    public volatile z72 k;
    public volatile Object l;

    @Override // com.aibrowser.runtime.b73
    public final Object getValue() {
        Object obj = this.l;
        es3 es3Var = es3.r;
        if (obj != es3Var) {
            return obj;
        }
        z72 z72Var = this.k;
        if (z72Var != null) {
            Object objA = z72Var.a();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, es3Var, objA)) {
                if (atomicReferenceFieldUpdater.get(this) != es3Var) {
                }
            }
            this.k = null;
            return objA;
        }
        return this.l;
    }

    public final String toString() {
        return this.l != es3.r ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
