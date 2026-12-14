package com.aibrowser.runtime;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j26 extends l26 {
    public final /* synthetic */ byte n = 1;
    public final Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j26(o72 o72Var, String str) {
        super(o72Var, str);
        o72Var.getClass();
        str.getClass();
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = o72Var.k.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        this.o = new v72(sQLiteStatementCompileStatement);
    }

    @Override // com.aibrowser.runtime.ab5
    public final String F(int i) {
        switch (this.n) {
            case 0:
                return ((k26) this.o).F(i);
            case 1:
                a();
                ir7.i(21, "no row");
                throw null;
            default:
                a();
                ir7.i(21, "no row");
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public int U() {
        switch (this.n) {
            case 0:
                return (int) ((k26) this.o).getLong(0);
            default:
                return super.U();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    @Override // com.aibrowser.runtime.ab5
    public final boolean Y() throws IllegalAccessException, InvocationTargetException {
        byte b = this.n;
        o72 o72Var = this.k;
        Object obj = this.o;
        switch (b) {
            case 0:
                k26 k26Var = (k26) obj;
                boolean zY = k26Var.Y();
                if (k26Var.F(0).equalsIgnoreCase("wal")) {
                    o72Var.k.enableWriteAheadLogging();
                } else {
                    o72Var.k.disableWriteAheadLogging();
                }
                return zY;
            case 1:
                a();
                ((v72) obj).l.execute();
                return false;
            default:
                int iOrdinal = ((i26) obj).ordinal();
                if (iOrdinal == 0) {
                    o72Var.j();
                    o72Var.d();
                } else if (iOrdinal == 1) {
                    o72Var.d();
                } else if (iOrdinal == 2) {
                    o72Var.a();
                } else if (iOrdinal == 3) {
                    o72Var.b();
                } else if (iOrdinal == 4) {
                    SQLiteDatabase sQLiteDatabase = o72Var.k;
                    b73 b73Var = o72.n;
                    if (((Method) b73Var.getValue()) != null) {
                        b73 b73Var2 = o72.m;
                        if (((Method) b73Var2.getValue()) != null) {
                            Method method = (Method) b73Var.getValue();
                            method.getClass();
                            Method method2 = (Method) b73Var2.getValue();
                            method2.getClass();
                            Object objInvoke = method2.invoke(sQLiteDatabase, null);
                            if (objInvoke != null) {
                                method.invoke(objInvoke, 0, null, 0, null);
                            } else {
                                lw.r("Required value was null.");
                            }
                        } else {
                            o72Var.a();
                        }
                    } else {
                        o72Var.a();
                    }
                } else {
                    bv1.p();
                }
                return false;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void c(long j, int i) {
        byte b = this.n;
        Object obj = this.o;
        switch (b) {
            case 0:
                ((k26) obj).c(j, i);
                return;
            case 1:
                a();
                ((v72) obj).c(j, i);
                return;
            default:
                a();
                ir7.i(25, "column index out of range");
                throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.n;
        Object obj = this.o;
        switch (b) {
            case 0:
                ((k26) obj).close();
                break;
            case 1:
                ((v72) obj).close();
                this.m = true;
                break;
            default:
                this.m = true;
                break;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void f(int i, byte[] bArr) {
        byte b = this.n;
        Object obj = this.o;
        switch (b) {
            case 0:
                bArr.getClass();
                ((k26) obj).f(i, bArr);
                return;
            case 1:
                bArr.getClass();
                a();
                ((v72) obj).f(i, bArr);
                return;
            default:
                bArr.getClass();
                a();
                ir7.i(25, "column index out of range");
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void g(int i) {
        byte b = this.n;
        Object obj = this.o;
        switch (b) {
            case 0:
                ((k26) obj).g(i);
                return;
            case 1:
                a();
                ((v72) obj).g(i);
                return;
            default:
                a();
                ir7.i(25, "column index out of range");
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final byte[] getBlob(int i) {
        switch (this.n) {
            case 0:
                return ((k26) this.o).getBlob(i);
            case 1:
                a();
                ir7.i(21, "no row");
                throw null;
            default:
                a();
                ir7.i(21, "no row");
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final int getColumnCount() {
        switch (this.n) {
            case 0:
                return ((k26) this.o).getColumnCount();
            case 1:
                a();
                return 0;
            default:
                a();
                return 0;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final String getColumnName(int i) {
        switch (this.n) {
            case 0:
                return ((k26) this.o).getColumnName(i);
            case 1:
                a();
                ir7.i(21, "no row");
                throw null;
            default:
                a();
                ir7.i(21, "no row");
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final long getLong(int i) {
        switch (this.n) {
            case 0:
                return ((k26) this.o).getLong(i);
            case 1:
                a();
                ir7.i(21, "no row");
                throw null;
            default:
                a();
                ir7.i(21, "no row");
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final boolean isNull(int i) {
        switch (this.n) {
            case 0:
                return ((k26) this.o).isNull(i);
            case 1:
                a();
                ir7.i(21, "no row");
                throw null;
            default:
                a();
                ir7.i(21, "no row");
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.l26, com.aibrowser.runtime.ab5
    public void k() {
        byte b = this.n;
        Object obj = this.o;
        switch (b) {
            case 0:
                ((k26) obj).k();
                break;
            case 1:
                a();
                ((v72) obj).k();
                break;
            default:
                super.k();
                break;
        }
    }

    @Override // com.aibrowser.runtime.l26, com.aibrowser.runtime.ab5
    public void reset() {
        switch (this.n) {
            case 0:
                ((k26) this.o).reset();
                break;
            default:
                super.reset();
                break;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public final void u(int i, String str) {
        byte b = this.n;
        Object obj = this.o;
        switch (b) {
            case 0:
                str.getClass();
                ((k26) obj).u(i, str);
                return;
            case 1:
                str.getClass();
                a();
                ((v72) obj).n(i, str);
                return;
            default:
                str.getClass();
                a();
                ir7.i(25, "column index out of range");
                throw null;
        }
    }

    @Override // com.aibrowser.runtime.ab5
    public boolean v() {
        switch (this.n) {
            case 0:
                return ((k26) this.o).v();
            default:
                return super.v();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j26(o72 o72Var, String str, i26 i26Var) {
        super(o72Var, str);
        o72Var.getClass();
        str.getClass();
        this.o = i26Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j26(o72 o72Var, String str, k26 k26Var) {
        super(o72Var, str);
        o72Var.getClass();
        str.getClass();
        this.o = k26Var;
    }
}
