package com.aibrowser.runtime;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ie2 implements xa5, n44 {
    public final /* synthetic */ byte k;
    public long l;
    public final Object m;

    public ie2(oz4 oz4Var) {
        this.k = (byte) 0;
        this.m = oz4Var;
        this.l = 262144L;
    }

    @Override // com.aibrowser.runtime.n44
    public void B0(Exception exc) {
        byte b = this.k;
        fm8 fm8Var = (fm8) this.m;
        switch (b) {
            case 2:
                fm8Var.b.set(this.l);
                break;
            default:
                fm8Var.b.set(this.l);
                break;
        }
    }

    @Override // com.aibrowser.runtime.xa5
    public Object apply(Object obj) {
        long j = this.l;
        h00 h00Var = (h00) this.m;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        cr1 cr1Var = za5.o;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j));
        String str = h00Var.a;
        ot4 ot4Var = h00Var.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(pt4.a(ot4Var))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put("priority", Integer.valueOf(pt4.a(ot4Var)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public ie2(long j, h00 h00Var) {
        this.k = (byte) 1;
        this.l = j;
        this.m = h00Var;
    }

    public /* synthetic */ ie2(byte b, long j, Object obj) {
        this.k = b;
        this.m = obj;
        this.l = j;
    }
}
