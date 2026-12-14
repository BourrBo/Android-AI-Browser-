package com.aibrowser.runtime;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k26 extends l26 {
    public int[] n;
    public long[] o;
    public double[] p;
    public String[] q;
    public byte[][] r;
    public Cursor s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k26(o72 o72Var, String str) {
        super(o72Var, str);
        o72Var.getClass();
        str.getClass();
        this.n = new int[0];
        this.o = new long[0];
        this.p = new double[0];
        this.q = new String[0];
        this.r = new byte[0][];
    }

    public static void j(Cursor cursor, int i) {
        if (i < 0 || i >= cursor.getColumnCount()) {
            ir7.i(25, "column index out of range");
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final String F(int i) {
        a();
        Cursor cursorM = m();
        j(cursorM, i);
        String string = cursorM.getString(i);
        string.getClass();
        return string;
    }

    @Override // com.aibrowser.runtime.ab5
    public final boolean Y() {
        a();
        d();
        Cursor cursor = this.s;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        lw.r("Required value was null.");
        return false;
    }

    public final void b(int i, int i2) {
        int i3 = i2 + 1;
        int[] iArr = this.n;
        if (iArr.length < i3) {
            this.n = Arrays.copyOf(iArr, i3);
        }
        if (i == 1) {
            long[] jArr = this.o;
            if (jArr.length < i3) {
                this.o = Arrays.copyOf(jArr, i3);
                return;
            }
            return;
        }
        if (i == 2) {
            double[] dArr = this.p;
            if (dArr.length < i3) {
                this.p = Arrays.copyOf(dArr, i3);
                return;
            }
            return;
        }
        if (i == 3) {
            String[] strArr = this.q;
            if (strArr.length < i3) {
                this.q = (String[]) Arrays.copyOf(strArr, i3);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        byte[][] bArr = this.r;
        if (bArr.length < i3) {
            this.r = (byte[][]) Arrays.copyOf(bArr, i3);
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void c(long j, int i) {
        a();
        b(1, i);
        this.n[i] = 1;
        this.o[i] = j;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.m) {
            k();
            reset();
        }
        this.m = true;
    }

    public final void d() {
        if (this.s == null) {
            ln3 ln3Var = new ln3(this, (byte) 13);
            o72 o72Var = this.k;
            o72Var.getClass();
            final eh ehVar = new eh(ln3Var, (byte) 1);
            Cursor cursorRawQueryWithFactory = o72Var.k.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: com.aibrowser.runtime.n72
                @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                    return (Cursor) ehVar.F(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
                }
            }, ((k26) ln3Var.l).l, o72.l, null);
            cursorRawQueryWithFactory.getClass();
            this.s = cursorRawQueryWithFactory;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void f(int i, byte[] bArr) {
        bArr.getClass();
        a();
        b(4, i);
        this.n[i] = 4;
        this.r[i] = bArr;
    }

    @Override // com.aibrowser.runtime.ab5
    public final void g(int i) {
        a();
        b(5, i);
        this.n[i] = 5;
    }

    @Override // com.aibrowser.runtime.ab5
    public final byte[] getBlob(int i) {
        a();
        Cursor cursorM = m();
        j(cursorM, i);
        byte[] blob = cursorM.getBlob(i);
        blob.getClass();
        return blob;
    }

    @Override // com.aibrowser.runtime.ab5
    public final int getColumnCount() {
        a();
        d();
        Cursor cursor = this.s;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // com.aibrowser.runtime.ab5
    public final String getColumnName(int i) {
        a();
        d();
        Cursor cursor = this.s;
        if (cursor == null) {
            lw.r("Required value was null.");
            return null;
        }
        j(cursor, i);
        String columnName = cursor.getColumnName(i);
        columnName.getClass();
        return columnName;
    }

    @Override // com.aibrowser.runtime.ab5
    public final long getLong(int i) {
        a();
        Cursor cursorM = m();
        j(cursorM, i);
        return cursorM.getLong(i);
    }

    @Override // com.aibrowser.runtime.ab5
    public final boolean isNull(int i) {
        a();
        Cursor cursorM = m();
        j(cursorM, i);
        return cursorM.isNull(i);
    }

    @Override // com.aibrowser.runtime.l26, com.aibrowser.runtime.ab5
    public final void k() {
        a();
        this.n = new int[0];
        this.o = new long[0];
        this.p = new double[0];
        this.q = new String[0];
        this.r = new byte[0][];
    }

    public final Cursor m() {
        Cursor cursor = this.s;
        if (cursor != null) {
            return cursor;
        }
        ir7.i(21, "no row");
        throw null;
    }

    @Override // com.aibrowser.runtime.l26, com.aibrowser.runtime.ab5
    public final void reset() {
        a();
        Cursor cursor = this.s;
        if (cursor != null) {
            cursor.close();
        }
        this.s = null;
    }

    @Override // com.aibrowser.runtime.ab5
    public final void u(int i, String str) {
        str.getClass();
        a();
        b(3, i);
        this.n[i] = 3;
        this.q[i] = str;
    }
}
