package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class za1 extends sv1 {
    public static final za1 n;
    public c31 m;

    static {
        int i = r56.c;
        int i2 = r56.d;
        long j = r56.e;
        String str = r56.a;
        za1 za1Var = new za1();
        za1Var.m = new c31(i, i2, j, str);
        n = za1Var;
    }

    @Override // com.aibrowser.runtime.w21
    public final void c0(u21 u21Var, Runnable runnable) {
        c31.d(this.m, runnable, 6);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // com.aibrowser.runtime.w21
    public final void f0(u21 u21Var, Runnable runnable) {
        c31.d(this.m, runnable, 2);
    }

    @Override // com.aibrowser.runtime.w21
    public final w21 h0(int i) {
        ip2.k(i);
        return i >= r56.c ? this : super.h0(i);
    }

    @Override // com.aibrowser.runtime.w21
    public final String toString() {
        return "Dispatchers.Default";
    }
}
