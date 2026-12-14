package com.aibrowser.runtime;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class za5 implements Closeable {
    public static final cr1 o = new cr1("proto");
    public final nd5 k;
    public final jr0 l;
    public final jr0 m;
    public final yz n;

    public za5(jr0 jr0Var, jr0 jr0Var2, yz yzVar, nd5 nd5Var) {
        this.k = nd5Var;
        this.l = jr0Var;
        this.m = jr0Var2;
        this.n = yzVar;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, h00 h00Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(h00Var.a, String.valueOf(pt4.a(h00Var.c))));
        byte[] bArr = h00Var.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String m(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((e00) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object t(Cursor cursor, xa5 xa5Var) {
        try {
            return xa5Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        nd5 nd5Var = this.k;
        nd5Var.getClass();
        jr0 jr0Var = this.m;
        long jA = jr0Var.a();
        while (true) {
            try {
                return nd5Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (jr0Var.a() >= ((long) this.n.c) + jA) {
                    throw new m36("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.k.close();
    }

    public final Object d(xa5 xa5Var) {
        SQLiteDatabase sQLiteDatabaseA = a();
        sQLiteDatabaseA.beginTransaction();
        try {
            Object objApply = xa5Var.apply(sQLiteDatabaseA);
            sQLiteDatabaseA.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    public final Object j(n36 n36Var) {
        SQLiteDatabase sQLiteDatabaseA = a();
        jr0 jr0Var = this.m;
        long jA = jr0Var.a();
        while (true) {
            try {
                sQLiteDatabaseA.beginTransaction();
                try {
                    Object objC0 = n36Var.c0();
                    sQLiteDatabaseA.setTransactionSuccessful();
                    return objC0;
                } finally {
                    sQLiteDatabaseA.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (jr0Var.a() >= ((long) this.n.c) + jA) {
                    throw new m36("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
