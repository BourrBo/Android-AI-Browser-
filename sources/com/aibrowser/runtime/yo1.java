package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.os.Build;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yo1 implements vs8 {
    public static final long[] e = new long[0];
    public long a;
    public final Object b;
    public final Object c;
    public final Object d;

    public yo1(nn5 nn5Var, uw1 uw1Var) {
        nn5Var.getClass();
        this.b = nn5Var;
        this.c = uw1Var;
        int iE = nn5Var.e();
        if (iE <= 64) {
            this.a = iE != 64 ? (-1) << iE : 0L;
            this.d = e;
            return;
        }
        this.a = 0L;
        int i = (iE - 1) >>> 6;
        long[] jArr = new long[i];
        if ((iE & 63) != 0) {
            jArr[i - 1] = (-1) << iE;
        }
        this.d = jArr;
    }

    public int a(tz4 tz4Var, long j) {
        TimeZone timeZone = mz6.a;
        ArrayList arrayList = tz4Var.q;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String strConcat = "A connection to " + tz4Var.c.a.i + " was leaked. Did you forget to close a response body?";
                dc dcVar = jn4.a;
                dc dcVar2 = jn4.a;
                Object obj = ((qz4) reference).a;
                dcVar2.getClass();
                if (Build.VERSION.SDK_INT >= 30) {
                    obj.getClass();
                    c5.h(obj).warnIfOpen();
                } else {
                    if (obj == null) {
                        strConcat = strConcat.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
                    }
                    dcVar2.b(strConcat, 5, (Throwable) obj);
                }
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    tz4Var.r = j - this.a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    @Override // com.aibrowser.runtime.vs8
    public xk zza() {
        cc6 cc6Var = (cc6) this.b;
        long j = this.a;
        gn8 gn8Var = (gn8) this.c;
        fm2 fm2Var = (fm2) this.d;
        os5 os5Var = new os5();
        boolean z = false;
        rr rrVar = new rr((byte) 9, z);
        rrVar.l = Long.valueOf(j & Long.MAX_VALUE);
        rrVar.m = gn8Var;
        rrVar.n = Boolean.valueOf(cc6.i);
        Boolean bool = Boolean.TRUE;
        rrVar.o = bool;
        rrVar.p = bool;
        os5Var.a = new mm8(rrVar);
        cc6.j.getClass();
        Bitmap bitmap = fm2Var.a;
        ip2.i(bitmap);
        int allocationByteCount = bitmap.getAllocationByteCount();
        wx6 wx6Var = new wx6();
        wx6Var.k = gm8.BITMAP;
        wx6Var.l = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
        os5Var.b = new hm8(wx6Var);
        ln3 ln3Var = new ln3((byte) 29, z);
        bc6 bc6Var = cc6Var.g;
        ln3Var.l = yq8.LATIN;
        os5Var.c = new zq8(ln3Var);
        wq8 wq8Var = new wq8(os5Var);
        lc lcVar = new lc();
        lcVar.m = bc6Var.a() ? en8.TYPE_THICK : en8.TYPE_THIN;
        lcVar.n = wq8Var;
        return new xk(lcVar, 0);
    }

    public /* synthetic */ yo1(cc6 cc6Var, long j, gn8 gn8Var, fm2 fm2Var) {
        this.b = cc6Var;
        this.a = j;
        this.c = gn8Var;
        this.d = fm2Var;
    }

    public yo1(p56 p56Var) {
        TimeUnit.MINUTES.getClass();
        this.a = 300000000000L;
        this.b = p56Var.d();
        this.c = new ii1((Object) this, ps4.n(new StringBuilder(), mz6.b, " ConnectionPool connection closer"), (byte) 1);
        this.d = new ConcurrentLinkedQueue();
    }
}
