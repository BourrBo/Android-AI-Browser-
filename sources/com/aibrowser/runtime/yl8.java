package com.aibrowser.runtime;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yl8 {
    public static yr8 i;
    public static final ep7 j;
    public final String a;
    public final String b;
    public final ul8 c;
    public final oq5 d;
    public final pt8 e;
    public final pt8 f;
    public final String g;
    public final int h;

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        j = new ep7(objArr, (byte) 1);
    }

    public yl8(Context context, oq5 oq5Var, ul8 ul8Var) {
        new HashMap();
        new HashMap();
        this.a = context.getPackageName();
        this.b = zt0.a(context);
        this.d = oq5Var;
        this.c = ul8Var;
        pm8.L0();
        this.g = "play-services-code-scanner";
        sj3.s();
        this.e = sj3.D(new ki8(this, (byte) 1));
        sj3.s();
        oq5Var.getClass();
        this.f = sj3.D(new ni8(oq5Var, (byte) 1));
        ep7 ep7Var = j;
        this.h = ep7Var.containsKey("play-services-code-scanner") ? fo1.d(context, (String) ep7Var.get("play-services-code-scanner"), false) : -1;
    }
}
