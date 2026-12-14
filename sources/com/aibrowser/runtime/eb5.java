package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class eb5 implements g11, f31 {
    public static final AtomicReferenceFieldUpdater l = AtomicReferenceFieldUpdater.newUpdater(eb5.class, Object.class, "result");
    public final g11 k;
    private volatile Object result;

    public eb5(g11 g11Var) {
        e31 e31Var = e31.k;
        this.k = g11Var;
        this.result = e31Var;
    }

    @Override // com.aibrowser.runtime.f31
    public final f31 getCallerFrame() {
        g11 g11Var = this.k;
        if (g11Var instanceof f31) {
            return (f31) g11Var;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.g11
    public final u21 getContext() {
        return this.k.getContext();
    }

    @Override // com.aibrowser.runtime.g11
    public final void resumeWith(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
        while (true) {
            Object obj2 = this.result;
            e31 e31Var = e31.l;
            if (obj2 == e31Var) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, e31Var, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != e31Var) {
                    }
                }
                return;
            }
            e31 e31Var2 = e31.k;
            if (obj2 != e31Var2) {
                lw.r("Already resumed");
                return;
            }
            e31 e31Var3 = e31.m;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, e31Var2, e31Var3)) {
                    this.k.resumeWith(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == e31Var2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.k;
    }
}
