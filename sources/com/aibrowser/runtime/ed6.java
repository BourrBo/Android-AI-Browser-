package com.aibrowser.runtime;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ed6 extends ft2 {
    public static final /* synthetic */ long q = mx.a.objectFieldOffset(ed6.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread o = Thread.currentThread();
    public gj1 p;

    public static void p(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // com.aibrowser.runtime.ft2
    public final boolean m() {
        return true;
    }

    @Override // com.aibrowser.runtime.ft2
    public final void n(Throwable th) {
        while (true) {
            Unsafe unsafe = mx.a;
            long j = q;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                p(intVolatile);
                throw null;
            }
            ed6 ed6Var = this;
            if (unsafe.compareAndSwapInt(ed6Var, q, intVolatile, 2)) {
                ed6Var.o.interrupt();
                unsafe.putIntVolatile(ed6Var, j, 3);
                return;
            }
            this = ed6Var;
        }
    }

    public final void o() {
        ed6 ed6Var;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = q;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                ed6Var = this;
                if (unsafe.compareAndSwapInt(ed6Var, j, intVolatile, 1)) {
                    gj1 gj1Var = ed6Var.p;
                    if (gj1Var != null) {
                        gj1Var.a();
                        return;
                    }
                    return;
                }
            } else {
                if (intVolatile != 2) {
                    if (intVolatile == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        p(intVolatile);
                        throw null;
                    }
                }
                ed6Var = this;
            }
            this = ed6Var;
        }
    }
}
