package com.aibrowser.runtime;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v55 implements Closeable {
    public static final u55 k;

    static {
        xf0 xf0Var = xf0.n;
        xf0Var.getClass();
        id0 id0Var = new id0();
        id0Var.k0(xf0Var);
        k = new u55(null, xf0Var.k.length, id0Var);
    }

    public wd0 W() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }

    public abstract long a();

    public abstract im3 b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        kz6.c(W());
    }
}
