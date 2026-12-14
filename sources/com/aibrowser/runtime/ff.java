package com.aibrowser.runtime;

import android.app.DownloadManager;
import android.content.Context;
import android.database.Cursor;
import java.time.Clock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ff {
    public final Context a;
    public final DownloadManager b;
    public final fr2 c;
    public final hs1 d;
    public final sj3 e;
    public final Clock f;

    public ff(Context context, DownloadManager downloadManager, fr2 fr2Var, hs1 hs1Var, kk1 kk1Var, sj3 sj3Var, Clock clock) {
        downloadManager.getClass();
        hs1Var.getClass();
        clock.getClass();
        this.a = context;
        this.b = downloadManager;
        this.c = fr2Var;
        this.d = hs1Var;
        this.e = sj3Var;
        this.f = clock;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    public static jk1 a(jk1 jk1Var, Cursor cursor, long j) {
        lk1 lk1Var;
        lk1 lk1Var2;
        long j2;
        long j3;
        long j4;
        long j5;
        Integer numValueOf;
        int i = cursor.getInt(cursor.getColumnIndexOrThrow("status"));
        lk1 lk1Var3 = lk1.o;
        if (i == 1) {
            lk1Var = lk1.k;
        } else if (i == 2) {
            lk1Var = lk1.l;
        } else {
            if (i != 4) {
                if (i != 8) {
                    lk1Var2 = lk1Var3;
                } else {
                    lk1Var = lk1.n;
                }
                j2 = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_so_far"));
                if (j2 < 0) {
                    j3 = 0;
                } else {
                    j3 = j2;
                }
                j4 = cursor.getLong(cursor.getColumnIndexOrThrow("total_size"));
                if (j4 < 0) {
                    j5 = 0;
                } else {
                    j5 = j4;
                }
                String string = cursor.getString(cursor.getColumnIndexOrThrow("local_uri"));
                numValueOf = Integer.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow("reason")));
                if (lk1Var2 != lk1Var3) {
                    numValueOf = null;
                }
                Integer num = numValueOf;
                long j6 = jk1Var.a;
                String str = jk1Var.b;
                String str2 = jk1Var.c;
                String str3 = jk1Var.d;
                long j7 = jk1Var.j;
                str.getClass();
                str2.getClass();
                return new jk1(j6, str, str2, str3, lk1Var2, j3, j5, string, num, j7, j);
            }
            lk1Var = lk1.m;
        }
        lk1Var2 = lk1Var;
        j2 = cursor.getLong(cursor.getColumnIndexOrThrow("bytes_so_far"));
        if (j2 < 0) {
            j3 = 0;
        } else {
            j3 = j2;
        }
        j4 = cursor.getLong(cursor.getColumnIndexOrThrow("total_size"));
        if (j4 < 0) {
            j5 = 0;
        } else {
            j5 = j4;
        }
        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("local_uri"));
        numValueOf = Integer.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow("reason")));
        if (lk1Var2 != lk1Var3) {
            numValueOf = null;
        }
        Integer num2 = numValueOf;
        long j8 = jk1Var.a;
        String str4 = jk1Var.b;
        String str5 = jk1Var.c;
        String str6 = jk1Var.d;
        long j9 = jk1Var.j;
        str4.getClass();
        str5.getClass();
        return new jk1(j8, str4, str5, str6, lk1Var2, j3, j5, string2, num2, j9, j);
    }
}
