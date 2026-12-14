package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zh0 extends ry4 {
    public final /* synthetic */ td5 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh0(td5 td5Var, td5 td5Var2) {
        super(td5Var);
        this.m = td5Var2;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.m.close();
    }
}
