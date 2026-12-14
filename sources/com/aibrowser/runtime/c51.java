package com.aibrowser.runtime;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c51 implements Closeable {
    public tx4 k;
    public l31 l;
    public tx4 m;
    public tx4 n;
    public tx4 o;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((za5) this.n.get()).close();
    }
}
