package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ak5 {
    public static final xj5 a = new xj5(new byte[0], 0, 0, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(xj5 xj5Var) {
        xj5Var.getClass();
        if (xj5Var.f != null || xj5Var.g != null) {
            lw.n("Failed requirement.");
            return;
        }
        if (xj5Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        xj5 xj5Var2 = a;
        xj5 xj5Var3 = (xj5) atomicReference.getAndSet(xj5Var2);
        if (xj5Var3 == xj5Var2) {
            return;
        }
        int i = xj5Var3 != null ? xj5Var3.c : 0;
        if (i >= 65536) {
            atomicReference.set(xj5Var3);
            return;
        }
        xj5Var.f = xj5Var3;
        xj5Var.b = 0;
        xj5Var.c = i + 8192;
        atomicReference.set(xj5Var);
    }

    public static final xj5 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        xj5 xj5Var = a;
        xj5 xj5Var2 = (xj5) atomicReference.getAndSet(xj5Var);
        if (xj5Var2 == xj5Var) {
            return new xj5();
        }
        if (xj5Var2 == null) {
            atomicReference.set(null);
            return new xj5();
        }
        atomicReference.set(xj5Var2.f);
        xj5Var2.f = null;
        xj5Var2.c = 0;
        return xj5Var2;
    }
}
