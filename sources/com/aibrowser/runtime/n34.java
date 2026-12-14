package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n34 extends v55 {
    public final v55 l;
    public final oz4 m;
    public IOException n;

    public n34(v55 v55Var) {
        this.l = v55Var;
        this.m = new oz4(new u40(this, v55Var.W()));
    }

    @Override // com.aibrowser.runtime.v55
    public final wd0 W() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.v55
    public final long a() {
        return this.l.a();
    }

    @Override // com.aibrowser.runtime.v55
    public final im3 b() {
        return this.l.b();
    }

    @Override // com.aibrowser.runtime.v55, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.l.close();
    }
}
