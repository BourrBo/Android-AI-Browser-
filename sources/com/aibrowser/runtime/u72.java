package com.aibrowser.runtime;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class u72 implements h26 {
    public final SQLiteProgram k;

    public u72(SQLiteProgram sQLiteProgram) {
        this.k = sQLiteProgram;
    }

    @Override // com.aibrowser.runtime.h26
    public final void c(long j, int i) {
        this.k.bindLong(i, j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.k.close();
    }

    @Override // com.aibrowser.runtime.h26
    public final void f(int i, byte[] bArr) {
        bArr.getClass();
        this.k.bindBlob(i, bArr);
    }

    @Override // com.aibrowser.runtime.h26
    public final void g(int i) {
        this.k.bindNull(i);
    }

    @Override // com.aibrowser.runtime.h26
    public final void k() {
        this.k.clearBindings();
    }

    @Override // com.aibrowser.runtime.h26
    public final void n(int i, String str) {
        str.getClass();
        this.k.bindString(i, str);
    }

    @Override // com.aibrowser.runtime.h26
    public final void p(int i, double d) {
        this.k.bindDouble(i, d);
    }
}
