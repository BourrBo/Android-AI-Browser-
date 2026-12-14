package com.aibrowser.runtime;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h93 implements wj6, n36 {
    public final int k;
    public final Object l;
    public final Object m;
    public final Object n;
    public final Object o;

    public h93(o oVar, f91 f91Var, ts2 ts2Var, int i) {
        oVar.getClass();
        ts2Var.getClass();
        this.l = oVar;
        this.m = f91Var;
        this.k = i;
        ArrayList typeParameters = ts2Var.getTypeParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i2));
            i2++;
        }
        this.n = linkedHashMap;
        this.o = ((is2) ((o) this.l).l).a.c(new m(this, (byte) 22));
    }

    @Override // com.aibrowser.runtime.wj6
    public tj6 U(o25 o25Var) {
        o25Var.getClass();
        g93 g93Var = (g93) ((el1) this.o).A(o25Var);
        return g93Var != null ? g93Var : ((wj6) ((o) this.l).m).U(o25Var);
    }

    @Override // com.aibrowser.runtime.n36
    public Object c0() {
        Boolean bool;
        zz zzVar = (zz) this.l;
        oz5 oz5Var = (oz5) zzVar.o;
        sz szVar = (sz) this.m;
        Iterable iterable = (Iterable) this.n;
        h00 h00Var = (h00) this.o;
        int i = szVar.a;
        za5 za5Var = (za5) zzVar.n;
        if (i == 2) {
            za5Var.getClass();
            if (iterable.iterator().hasNext()) {
                String strConcat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(za5.m(iterable));
                SQLiteDatabase sQLiteDatabaseA = za5Var.a();
                sQLiteDatabaseA.beginTransaction();
                try {
                    sQLiteDatabaseA.compileStatement(strConcat).execute();
                    sQLiteDatabaseA.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                    sQLiteDatabaseA.setTransactionSuccessful();
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable th) {
                    sQLiteDatabaseA.endTransaction();
                    throw th;
                }
            }
            oz5Var.G(h00Var, this.k + 1, false);
            return null;
        }
        za5Var.getClass();
        if (iterable.iterator().hasNext()) {
            za5Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(za5.m(iterable))).execute();
        }
        if (i == 1) {
            za5Var.d(new ie2(((jr0) zzVar.r).a() + szVar.b, h00Var));
        }
        SQLiteDatabase sQLiteDatabaseA2 = za5Var.a();
        sQLiteDatabaseA2.beginTransaction();
        try {
            Long lB = za5.b(sQLiteDatabaseA2, h00Var);
            if (lB == null) {
                bool = Boolean.FALSE;
            } else {
                Cursor cursorRawQuery = za5Var.a().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lB.toString()});
                try {
                    Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                    bool = boolValueOf;
                } catch (Throwable th2) {
                    cursorRawQuery.close();
                    throw th2;
                }
            }
            sQLiteDatabaseA2.setTransactionSuccessful();
            sQLiteDatabaseA2.endTransaction();
            if (!bool.booleanValue()) {
                return null;
            }
            oz5Var.G(h00Var, 1, true);
            return null;
        } catch (Throwable th3) {
            sQLiteDatabaseA2.endTransaction();
            throw th3;
        }
    }

    public h93(zz zzVar, sz szVar, Iterable iterable, h00 h00Var, int i) {
        this.l = zzVar;
        this.m = szVar;
        this.n = iterable;
        this.o = h00Var;
        this.k = i;
    }
}
