package com.aibrowser.runtime;

import android.graphics.BlendMode;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f68 {
    public static final m66 a(hc1 hc1Var) {
        y66 y66Var;
        k66 k66Var = new k66();
        fo2.E(hc1Var, o66.a, new cl5(new cl5((Object) k66Var, (byte) 5), new fi5(1, k66Var, k66.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0, (byte) 21)));
        tt3 tt3Var = new tt3();
        tt3 tt3Var2 = k66Var.a;
        Object[] objArr = tt3Var2.a;
        int i = tt3Var2.b;
        int i2 = 0;
        boolean z = true;
        l66 l66Var = null;
        while (true) {
            y66Var = y66.b;
            if (i2 >= i) {
                break;
            }
            l66 l66Var2 = (l66) objArr[i2];
            if (!z || l66Var2 != y66Var) {
                if (l66Var2 == y66Var && l66Var == y66Var) {
                    z = false;
                } else {
                    if (l66Var2 != y66Var) {
                        tt3 tt3Var3 = k66Var.b;
                        Object[] objArr2 = tt3Var3.a;
                        int i3 = tt3Var3.b;
                        int i4 = 0;
                        while (true) {
                            if (i4 < i3) {
                                if (((Boolean) ((k82) objArr2[i4]).A(l66Var2)).booleanValue()) {
                                    i4++;
                                } else {
                                    z = false;
                                }
                            }
                        }
                    }
                    tt3Var.a(l66Var2);
                    z = false;
                    l66Var = l66Var2;
                }
            }
            i2++;
        }
        if (((l66) (tt3Var.i() ? null : tt3Var.a[tt3Var.b - 1])) == y66Var) {
            tt3Var.l(tt3Var.b - 1);
        }
        rt3 rt3Var = tt3Var.c;
        if (rt3Var == null) {
            rt3Var = new rt3(tt3Var);
            tt3Var.c = rt3Var;
        }
        return new m66(rt3Var);
    }

    public static final BlendMode b(int i) {
        if (i == 0) {
            return BlendMode.CLEAR;
        }
        if (i == 1) {
            return BlendMode.SRC;
        }
        if (i == 2) {
            return BlendMode.DST;
        }
        if (i == 3) {
            return BlendMode.SRC_OVER;
        }
        if (i == 4) {
            return BlendMode.DST_OVER;
        }
        if (i == 5) {
            return BlendMode.SRC_IN;
        }
        if (i == 6) {
            return BlendMode.DST_IN;
        }
        if (i == 7) {
            return BlendMode.SRC_OUT;
        }
        if (i == 8) {
            return BlendMode.DST_OUT;
        }
        if (i == 9) {
            return BlendMode.SRC_ATOP;
        }
        if (i == 10) {
            return BlendMode.DST_ATOP;
        }
        if (i == 11) {
            return BlendMode.XOR;
        }
        if (i == 12) {
            return BlendMode.PLUS;
        }
        if (i == 13) {
            return BlendMode.MODULATE;
        }
        if (i == 14) {
            return BlendMode.SCREEN;
        }
        if (i == 15) {
            return BlendMode.OVERLAY;
        }
        if (i == 16) {
            return BlendMode.DARKEN;
        }
        if (i == 17) {
            return BlendMode.LIGHTEN;
        }
        if (i == 18) {
            return BlendMode.COLOR_DODGE;
        }
        if (i == 19) {
            return BlendMode.COLOR_BURN;
        }
        if (i == 20) {
            return BlendMode.HARD_LIGHT;
        }
        if (i == 21) {
            return BlendMode.SOFT_LIGHT;
        }
        if (i == 22) {
            return BlendMode.DIFFERENCE;
        }
        if (i == 23) {
            return BlendMode.EXCLUSION;
        }
        if (i == 24) {
            return BlendMode.MULTIPLY;
        }
        if (i == 25) {
            return BlendMode.HUE;
        }
        if (i == 26) {
            return BlendMode.SATURATION;
        }
        if (i == 27) {
            return BlendMode.COLOR;
        }
        return i == 28 ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }
}
