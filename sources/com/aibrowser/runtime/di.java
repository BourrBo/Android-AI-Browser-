package com.aibrowser.runtime;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class di {
    public static final List c = qp2.W("/system/app/Superuser.apk", "/system/bin/su", "/system/xbin/su", "/sbin/su", "/su/bin/su", "/data/local/bin/su", "/data/local/xbin/su");
    public final Context a;
    public final hs1 b;

    public di(Context context, hs1 hs1Var) {
        hs1Var.getClass();
        this.a = context;
        this.b = hs1Var;
    }
}
