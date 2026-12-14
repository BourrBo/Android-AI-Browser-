package com.aibrowser.runtime;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s72 extends SQLiteOpenHelper {
    public static final /* synthetic */ int q = 0;
    public final Context k;
    public final u95 l;
    public final ho2 m;
    public boolean n;
    public final vt4 o;
    public boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s72(Context context, String str, final u95 u95Var, final ho2 ho2Var) {
        String string;
        super(context, str, null, ho2Var.b, new DatabaseErrorHandler() { // from class: com.aibrowser.runtime.p72
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i = s72.q;
                sQLiteDatabase.getClass();
                u95 u95Var2 = u95Var;
                o72 o72Var = (o72) u95Var2.l;
                if (o72Var == null || !o72Var.k.equals(sQLiteDatabase)) {
                    o72Var = new o72(sQLiteDatabase);
                    u95Var2.l = o72Var;
                }
                SQLiteDatabase sQLiteDatabase2 = o72Var.k;
                ho2Var.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + o72Var + ".path");
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        ho2.c(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                obj.getClass();
                                ho2.c((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                ho2.c(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    o72Var.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            }
        });
        ho2Var.getClass();
        this.k = context;
        this.l = u95Var;
        this.m = ho2Var;
        if (str == null) {
            string = UUID.randomUUID().toString();
            string.getClass();
        } else {
            string = str;
        }
        this.o = new vt4(string, context.getCacheDir(), false);
    }

    public final o72 a(boolean z) {
        vt4 vt4Var = this.o;
        try {
            vt4Var.a((this.p || getDatabaseName() == null) ? false : true);
            this.n = false;
            SQLiteDatabase sQLiteDatabaseD = d(z);
            if (!this.n) {
                return b(sQLiteDatabaseD);
            }
            close();
            return a(z);
        } finally {
            vt4Var.b();
        }
    }

    public final o72 b(SQLiteDatabase sQLiteDatabase) {
        u95 u95Var = this.l;
        o72 o72Var = (o72) u95Var.l;
        if (o72Var != null && o72Var.k.equals(sQLiteDatabase)) {
            return o72Var;
        }
        o72 o72Var2 = new o72(sQLiteDatabase);
        u95Var.l = o72Var2;
        return o72Var2;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        vt4 vt4Var = this.o;
        try {
            vt4Var.a(vt4Var.a);
            super.close();
            this.l.l = null;
            this.p = false;
        } finally {
            vt4Var.b();
        }
    }

    public final SQLiteDatabase d(boolean z) throws Throwable {
        SQLiteDatabase readableDatabase;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.p;
        if (databaseName != null && !z2 && (parentFile = this.k.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase2 = getReadableDatabase();
            readableDatabase2.getClass();
            return readableDatabase2;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z) {
                    readableDatabase = getWritableDatabase();
                    readableDatabase.getClass();
                } else {
                    readableDatabase = getReadableDatabase();
                    readableDatabase.getClass();
                }
                return readableDatabase;
            } catch (Throwable th) {
                th = th;
                if (th instanceof q72) {
                    q72 q72Var = (q72) th;
                    int iOrdinal = q72Var.k.ordinal();
                    th = q72Var.l;
                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                        throw th;
                    }
                    if (iOrdinal != 4) {
                        bv1.p();
                        return null;
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                throw th;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        boolean z = this.n;
        ho2 ho2Var = this.m;
        if (!z && ho2Var.b != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            b(sQLiteDatabase);
            ho2Var.getClass();
        } catch (Throwable th) {
            throw new q72(r72.k, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            ((xl3) this.m.c).q(new f26(b(sQLiteDatabase)));
        } catch (Throwable th) {
            throw new q72(r72.l, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.n = true;
        try {
            this.m.e(b(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new q72(r72.n, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.n) {
            try {
                ho2 ho2Var = this.m;
                o72 o72VarB = b(sQLiteDatabase);
                xl3 xl3Var = (xl3) ho2Var.c;
                xl3Var.s(new f26(o72VarB));
                xl3Var.h = o72VarB;
            } catch (Throwable th) {
                throw new q72(r72.o, th);
            }
        }
        this.p = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.n = true;
        try {
            this.m.e(b(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new q72(r72.m, th);
        }
    }
}
