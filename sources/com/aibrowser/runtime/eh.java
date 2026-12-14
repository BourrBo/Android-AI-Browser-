package com.aibrowser.runtime;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eh implements q82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ eh(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.q82
    public final Object F(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                fh fhVar = (fh) obj5;
                uk6 uk6VarB = ((i42) fhVar.e).b((h42) obj, (k52) obj2, ((i52) obj3).a, ((j52) obj4).a);
                if (uk6VarB instanceof uk6) {
                    Object obj6 = uk6VarB.k;
                    obj6.getClass();
                    return (Typeface) obj6;
                }
                os5 os5Var = new os5(uk6VarB, fhVar.j);
                fhVar.j = os5Var;
                Object obj7 = os5Var.c;
                obj7.getClass();
                return (Typeface) obj7;
            case 1:
                SQLiteCursorDriver sQLiteCursorDriver = (SQLiteCursorDriver) obj2;
                String str = (String) obj3;
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                sQLiteQuery.getClass();
                u72 u72Var = new u72(sQLiteQuery);
                k26 k26Var = (k26) ((ln3) obj5).l;
                int length = k26Var.n.length;
                for (int i = 1; i < length; i++) {
                    int i2 = k26Var.n[i];
                    if (i2 == 1) {
                        u72Var.c(k26Var.o[i], i);
                    } else if (i2 == 2) {
                        u72Var.p(i, k26Var.p[i]);
                    } else if (i2 == 3) {
                        String str2 = k26Var.q[i];
                        str2.getClass();
                        u72Var.n(i, str2);
                    } else if (i2 == 4) {
                        byte[] bArr = k26Var.r[i];
                        bArr.getClass();
                        u72Var.f(i, bArr);
                    } else if (i2 == 5) {
                        u72Var.g(i);
                    }
                }
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            case 2:
                mv0 mv0Var = (mv0) obj5;
                o73 o73Var = (o73) obj;
                ((Integer) obj2).getClass();
                z92 z92Var = (z92) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= z92Var.f(o73Var) ? 4 : 2;
                }
                if (z92Var.N(iIntValue & 1, (iIntValue & 131) != 130)) {
                    mv0Var.f(o73Var, z92Var, Integer.valueOf(iIntValue & 14));
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            default:
                rl5 rl5Var = (rl5) obj5;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                o53 o53Var = (o53) obj2;
                c34 c34Var = (c34) obj3;
                rk5 rk5Var = (rk5) obj4;
                long jP = o53Var.p();
                c15 c15Var = new c15(0.0f, 0.0f, (int) (jP >> 32), (int) (jP & 4294967295L));
                boolean zA = ht7.a(c34Var.a, c15Var);
                long jA = c34Var.a;
                if (!zA) {
                    jA = h78.a(jA, c15Var);
                }
                long jA2 = rl5Var.a(o53Var, jA);
                if ((9223372034707292159L & jA2) != 9205357640488583168L) {
                    rl5Var.o(zBooleanValue);
                    rl5Var.B = null;
                    rl5Var.t(jA2, 9205357640488583168L, false, rk5Var);
                    o32.a(rl5Var.r);
                    rl5Var.q(false);
                    rl5Var.C = true;
                }
                return nm6Var;
        }
    }
}
