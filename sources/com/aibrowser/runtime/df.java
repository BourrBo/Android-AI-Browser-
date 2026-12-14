package com.aibrowser.runtime;

import android.app.DownloadManager;
import android.database.Cursor;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class df extends x26 implements o82 {
    public Cursor k;
    public byte l;
    public final /* synthetic */ ff m;
    public final /* synthetic */ long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df(ff ffVar, long j, g11 g11Var) {
        super(2, g11Var);
        this.m = ffVar;
        this.n = j;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new df(this.m, this.n, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((df) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws IOException {
        Cursor cursorQuery;
        Cursor cursor;
        ff ffVar = this.m;
        fr2 fr2Var = ffVar.c;
        byte b = this.l;
        nm6 nm6Var = nm6.a;
        long j = this.n;
        e31 e31Var = e31.k;
        if (b == 0) {
            et2.M(obj);
            this.l = (byte) 1;
            obj = fr2Var.t(j, this);
            if (obj != e31Var) {
            }
            return e31Var;
        }
        if (b != 1) {
            if (b != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cursor = this.k;
            try {
                et2.M(obj);
                cursorQuery = cursor;
                t60.r(cursorQuery, null);
                return nm6Var;
            } catch (Throwable th) {
                th = th;
                try {
                    throw th;
                } catch (Throwable th2) {
                    t60.r(cursor, th);
                    throw th2;
                }
            }
        }
        et2.M(obj);
        jk1 jk1Var = (jk1) obj;
        if (jk1Var == null || (cursorQuery = ffVar.b.query(new DownloadManager.Query().setFilterById(j))) == null) {
            return nm6Var;
        }
        try {
            if (cursorQuery.moveToFirst()) {
                jk1 jk1VarA = ff.a(jk1Var, cursorQuery, ffVar.f.millis());
                this.k = cursorQuery;
                this.l = (byte) 2;
                if (fr2Var.G(jk1VarA, this) != e31Var) {
                    cursor = cursorQuery;
                    cursorQuery = cursor;
                }
                return e31Var;
            }
            t60.r(cursorQuery, null);
            return nm6Var;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursorQuery;
            throw th;
        }
    }
}
