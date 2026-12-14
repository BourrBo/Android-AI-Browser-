package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cn5 extends yj5 {
    public final /* synthetic */ AtomicReferenceArray q;

    public cn5(long j, cn5 cn5Var, int i) {
        super(j, cn5Var, i);
        this.q = new AtomicReferenceArray(bn5.f);
    }

    @Override // com.aibrowser.runtime.yj5
    public final int g() {
        return bn5.f;
    }

    @Override // com.aibrowser.runtime.yj5
    public final void h(int i, u21 u21Var) {
        this.q.set(i, bn5.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.n + ", hashCode=" + hashCode() + ']';
    }
}
