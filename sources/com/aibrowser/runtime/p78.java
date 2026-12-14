package com.aibrowser.runtime;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p78 {
    public static final md1 a(View view) {
        zw6 zw6Var;
        Context context = view.getContext();
        Context baseContext = context;
        while (true) {
            if (baseContext instanceof ContextWrapper) {
                if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService) || (baseContext instanceof Application)) {
                    break;
                }
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() != null) {
                    baseContext = contextWrapper.getBaseContext();
                }
            }
            baseContext = null;
            break;
        }
        if (baseContext == null) {
            Configuration configuration = context.getResources().getConfiguration();
            ad1 ad1VarH = ds3.h(context);
            long jC = he.c(configuration.screenWidthDp, configuration.screenHeightDp);
            long jG0 = ad1VarH.G0(jC);
            return new md1((((long) ((int) Float.intBitsToFloat((int) (jG0 & 4294967295L)))) & 4294967295L) | (((long) ((int) Float.intBitsToFloat((int) (jG0 >> 32)))) << 32), jC);
        }
        xw6.a.getClass();
        ww6 ww6Var = ww6.a;
        yw6 yw6Var = ww6.b;
        yw6Var.getClass();
        ContextWrapper contextWrapper2 = (ContextWrapper) baseContext;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            zw6Var = yc1.l;
        } else {
            zw6Var = i >= 30 ? c70.l : pc2.x;
        }
        vw6 vw6VarA = zw6Var.a(contextWrapper2, yw6Var.b);
        long jHeight = (4294967295L & ((long) vw6VarA.a().height())) | (((long) vw6VarA.a().width()) << 32);
        return new md1(jHeight, ds3.h(baseContext).v(fo2.D(jHeight)));
    }

    public static final void b(d14 d14Var, l76 l76Var, l76 l76Var2, eh0 eh0Var, boolean z) {
        nu3 nu3Var = (nu3) eh0Var.l;
        int i = nu3Var.m;
        if (i > 1) {
            d14Var.Y0(new pc6(0, l76Var.m.toString(), l76Var2.m.toString(), l76Var.n, l76Var2.n, 0L, false, 32));
            return;
        }
        if (i == 1) {
            cn0 cn0Var = (cn0) nu3Var.k[0];
            long jD = fo2.d(cn0Var.c, cn0Var.d);
            cn0 cn0Var2 = (cn0) ((nu3) eh0Var.l).k[0];
            long jD2 = fo2.d(cn0Var2.a, cn0Var2.b);
            if (zb6.d(jD) && zb6.d(jD2)) {
                return;
            }
            d14Var.Y0(new pc6(zb6.g(jD), fo2.C(jD, l76Var), fo2.C(jD2, l76Var2), l76Var.n, l76Var2.n, 0L, z, 32));
        }
    }
}
