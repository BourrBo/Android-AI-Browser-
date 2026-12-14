package com.aibrowser.runtime;

import android.graphics.Bitmap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y68 {
    public static final Bitmap a(xf xfVar) {
        if (xfVar instanceof xf) {
            return xfVar.a;
        }
        lw.w("Unable to obtain android.graphics.Bitmap");
        return null;
    }

    public static final List b(zb6 zb6Var, nu3 nu3Var) {
        if (nu3Var != null && nu3Var.m != 0) {
            return is0.j1(nu3Var.f());
        }
        if (zb6Var != null) {
            long j = zb6Var.a;
            if (!zb6.d(j)) {
                return qp2.V(new zm(zb6.g(j), zb6.f(j), new ww5(0L, 0L, (k52) null, (i52) null, (j52) null, (h42) null, (String) null, 0L, (w10) null, (eb6) null, (qh3) null, 0L, d76.c, (yp5) null, 61439)));
            }
        }
        return lq1.k;
    }

    public static final za6 c(k76 k76Var) {
        kc6 kc6Var = k76Var.m;
        if (kc6Var != null) {
            return new za6(new kc6(kc6Var, false), k76Var.l.length());
        }
        return null;
    }

    public static final Bitmap.Config d(int i) {
        if (i == 0) {
            return Bitmap.Config.ARGB_8888;
        }
        if (i == 1) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i == 2) {
            return Bitmap.Config.RGB_565;
        }
        if (i == 3) {
            return Bitmap.Config.RGBA_F16;
        }
        return i == 4 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }
}
