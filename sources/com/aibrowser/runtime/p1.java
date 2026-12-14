package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class p1 extends w38 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public p1(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // com.aibrowser.runtime.w38
    public final boolean a(s1 s1Var, o1 o1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(s1Var, o1Var, o1.b)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(s1Var) == o1Var);
        return false;
    }

    @Override // com.aibrowser.runtime.w38
    public final boolean b(s1 s1Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(s1Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(s1Var) == obj);
        return false;
    }

    @Override // com.aibrowser.runtime.w38
    public final boolean c(s1 s1Var, r1 r1Var, r1 r1Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(s1Var, r1Var, r1Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(s1Var) == r1Var);
        return false;
    }

    @Override // com.aibrowser.runtime.w38
    public final void e(r1 r1Var, r1 r1Var2) {
        this.b.lazySet(r1Var, r1Var2);
    }

    @Override // com.aibrowser.runtime.w38
    public final void f(r1 r1Var, Thread thread) {
        this.a.lazySet(r1Var, thread);
    }
}
