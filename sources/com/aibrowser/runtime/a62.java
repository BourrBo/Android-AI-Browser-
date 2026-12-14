package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a62 implements ow5 {
    public final ow5 k;

    public a62(ow5 ow5Var) {
        ow5Var.getClass();
        this.k = ow5Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.k.close();
    }

    @Override // com.aibrowser.runtime.ow5
    public final be6 e() {
        return this.k.e();
    }

    @Override // com.aibrowser.runtime.ow5
    public long l(id0 id0Var, long j) {
        id0Var.getClass();
        return this.k.l(id0Var, j);
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.k + ')';
    }
}
