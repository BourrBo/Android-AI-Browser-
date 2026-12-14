package com.aibrowser.runtime;

import android.database.sqlite.SQLiteDatabase;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o72 implements Closeable {
    public static final String[] l = new String[0];
    public static final b73 m;
    public static final b73 n;
    public final SQLiteDatabase k;

    static {
        t6 t6Var = new t6((byte) 28);
        fc3 fc3Var = fc3.k;
        m = hw2.t(fc3Var, t6Var);
        n = hw2.t(fc3Var, new t6((byte) 29));
    }

    public o72(SQLiteDatabase sQLiteDatabase) {
        this.k = sQLiteDatabase;
    }

    public final boolean M() {
        return this.k.inTransaction();
    }

    public final void a() {
        this.k.beginTransaction();
    }

    public final void b() {
        this.k.beginTransactionNonExclusive();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.k.close();
    }

    public final void d() {
        this.k.endTransaction();
    }

    public final boolean isOpen() {
        return this.k.isOpen();
    }

    public final void j() {
        this.k.setTransactionSuccessful();
    }
}
