package com.aibrowser.runtime;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qa1 extends sv1 implements Executor {
    public static final qa1 m = new qa1();
    public static final w21 n;

    static {
        sm6 sm6Var = sm6.m;
        int i = w36.a;
        if (64 >= i) {
            i = 64;
        }
        n = sm6Var.h0(et2.L(i, "kotlinx.coroutines.io.parallelism", 12));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c0(iq1.k, runnable);
    }

    @Override // com.aibrowser.runtime.w21
    public final void f0(u21 u21Var, Runnable runnable) {
        n.f0(u21Var, runnable);
    }

    @Override // com.aibrowser.runtime.w21
    public final w21 h0(int i) {
        return sm6.m.h0(i);
    }

    @Override // com.aibrowser.runtime.w21
    public final String toString() {
        return "Dispatchers.IO";
    }
}
