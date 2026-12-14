package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class t72 implements g26 {
    public final Context k;
    public final String l;
    public final ho2 m;
    public final o36 n;
    public boolean o;

    public t72(Context context, String str, ho2 ho2Var) {
        ho2Var.getClass();
        this.k = context;
        this.l = str;
        this.m = ho2Var;
        this.n = new o36(new ai(this, (byte) 7));
    }

    @Override // com.aibrowser.runtime.g26
    public final o72 B() {
        return ((s72) this.n.getValue()).a(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.n.l != es3.r) {
            ((s72) this.n.getValue()).close();
        }
    }

    @Override // com.aibrowser.runtime.g26
    public final String getDatabaseName() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.g26
    public final void setWriteAheadLoggingEnabled(boolean z) {
        if (this.n.l != es3.r) {
            ((s72) this.n.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.o = z;
    }
}
