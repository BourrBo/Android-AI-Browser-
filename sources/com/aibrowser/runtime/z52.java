package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z52 implements xs5 {
    public final xs5 k;

    public z52(xs5 xs5Var) {
        xs5Var.getClass();
        this.k = xs5Var;
    }

    @Override // com.aibrowser.runtime.xs5
    public void N(id0 id0Var, long j) {
        this.k.N(id0Var, j);
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.k.close();
    }

    @Override // com.aibrowser.runtime.xs5
    public final be6 e() {
        return this.k.e();
    }

    @Override // com.aibrowser.runtime.xs5, java.io.Flushable
    public void flush() {
        this.k.flush();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.k + ')';
    }
}
