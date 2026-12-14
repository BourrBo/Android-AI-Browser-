package com.aibrowser.runtime;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ws8 {
    public static qo7 k;
    public static final ep7 l;
    public final String a;
    public final String b;
    public final ps8 c;
    public final oq5 d;
    public final pt8 e;
    public final pt8 f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        Objects.requireNonNull(objArr[0]);
        Objects.requireNonNull(objArr[1]);
        l = new ep7(objArr, (byte) 0);
    }

    public ws8(Context context, oq5 oq5Var, ps8 ps8Var, String str) {
        this.a = context.getPackageName();
        this.b = zt0.a(context);
        this.d = oq5Var;
        this.c = ps8Var;
        zs8.V0();
        this.g = str;
        sj3.s();
        this.e = sj3.D(new ki8(this, (byte) 3));
        sj3.s();
        Objects.requireNonNull(oq5Var);
        this.f = sj3.D(new ni8(oq5Var, (byte) 3));
        ep7 ep7Var = l;
        this.h = ep7Var.containsKey(str) ? fo1.d(context, (String) ep7Var.get(str), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * ((double) arrayList.size()))) - 1, 0))).longValue();
    }

    public final void b(vs8 vs8Var, in8 in8Var) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (d(in8Var, jElapsedRealtime)) {
            this.i.put(in8Var, Long.valueOf(jElapsedRealtime));
            ak7.a(1, new pm0(this, vs8Var.zza(), in8Var, c(), (byte) 2));
        }
    }

    public final String c() {
        pt8 pt8Var = this.e;
        if (pt8Var.e()) {
            return (String) pt8Var.c();
        }
        return yc3.c.a(this.g);
    }

    public final boolean d(in8 in8Var, long j) {
        HashMap map = this.i;
        return map.get(in8Var) == null || j - ((Long) map.get(in8Var)).longValue() > 30000;
    }
}
