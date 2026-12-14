package com.aibrowser.runtime;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.os.Build;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s58 {
    public static final void a(z72 z72Var, ha haVar, z92 z92Var, int i) {
        ha haVar2;
        ha haVar3;
        z72Var.getClass();
        z92Var.X(-976445106);
        int i2 = i | (z92Var.h(z72Var) ? 4 : 2) | 16;
        byte b = 1;
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                ns6 ns6VarA = oh3.a(z92Var);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                haVar3 = (ha) vp2.B(f35.a.b(ha.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var), hq2.y(ns6VarA), z92Var);
            } else {
                z92Var.Q();
                haVar3 = haVar;
            }
            z92Var.q();
            hw2.b(null, null, null, null, null, 0, 0L, 0L, null, ds3.e0(1595986653, new d8(haVar3, z72Var, qp2.y(haVar3.e, z92Var), b), z92Var), z92Var, 805306368, 511);
            haVar2 = haVar3;
        } else {
            z92Var.Q();
            haVar2 = haVar;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new wa0((byte) 6, i, z72Var, haVar2);
        }
    }

    public static void b(PendingIntent pendingIntent) {
        int i = Build.VERSION.SDK_INT;
        if (i < 34) {
            pendingIntent.send();
            return;
        }
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            if (i >= 36) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(4);
            } else {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            }
            pendingIntent.send(activityOptionsMakeBasic.toBundle());
        } catch (PendingIntent.CanceledException e) {
            Log.e("TextClassification", "error sending pendingIntent: " + pendingIntent + " error: " + e);
        }
    }
}
