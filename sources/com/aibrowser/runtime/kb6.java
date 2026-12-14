package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kb6 {
    public final hb6 a;
    public final oo4 b;

    public kb6(hb6 hb6Var, oo4 oo4Var) {
        this.a = hb6Var;
        this.b = oo4Var;
    }

    public final void a() {
        hb6 hb6Var = this.a;
        AtomicReference atomicReference = hb6Var.b;
        while (!atomicReference.compareAndSet(this, null)) {
            if (atomicReference.get() != this) {
                return;
            }
        }
        hb6Var.a.f();
    }

    public final void b(c15 c15Var) {
        if (qp2.o((kb6) this.a.b.get(), this)) {
            this.b.d(c15Var);
        }
    }

    public final void c(bb6 bb6Var, bb6 bb6Var2) {
        if (qp2.o((kb6) this.a.b.get(), this)) {
            this.b.a(bb6Var, bb6Var2);
        }
    }

    public final void d(bb6 bb6Var, k34 k34Var, pb6 pb6Var, f86 f86Var, c15 c15Var, c15 c15Var2) {
        if (qp2.o((kb6) this.a.b.get(), this)) {
            this.b.c(bb6Var, k34Var, pb6Var, f86Var, c15Var, c15Var2);
        }
    }
}
