package com.aibrowser.runtime;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class si8 {
    public static qs8 j;
    public static final ep7 k;
    public final String a;
    public final String b;
    public final hi8 c;
    public final oq5 d;
    public final pt8 e;
    public final pt8 f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new ep7(objArr, (byte) 2);
    }

    public si8(Context context, oq5 oq5Var, hi8 hi8Var) {
        new HashMap();
        this.a = context.getPackageName();
        this.b = zt0.a(context);
        this.d = oq5Var;
        this.c = hi8Var;
        vj8.u();
        this.g = "vision-common";
        sj3.s();
        this.e = sj3.D(new ki8(this, (byte) 0));
        sj3.s();
        oq5Var.getClass();
        this.f = sj3.D(new ni8(oq5Var, (byte) 0));
        ep7 ep7Var = k;
        this.h = ep7Var.containsKey("vision-common") ? fo1.d(context, (String) ep7Var.get("vision-common"), false) : -1;
    }
}
