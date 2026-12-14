package com.aibrowser.runtime;

import android.content.Context;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class er8 {
    public static final sk7 b = sk7.a(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public er8(Context context, oq5 oq5Var) {
        new HashMap();
        new HashMap();
        context.getPackageName();
        zt0.a(context);
        synchronized (sr8.class) {
            byte b2 = 0;
            if (sr8.l == null) {
                sr8.l = new sr8(b2);
            }
        }
        this.a = "common";
        sj3.s();
        sj3.D(new ki8(this, (byte) 2));
        sj3.s();
        Objects.requireNonNull(oq5Var);
        sj3.D(new ni8(oq5Var, (byte) 2));
        sk7 sk7Var = b;
        if (sk7Var.containsKey("common")) {
            fo1.d(context, (String) sk7Var.get("common"), false);
        }
    }
}
