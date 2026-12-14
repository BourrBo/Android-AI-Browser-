package com.aibrowser.runtime;

import android.view.inputmethod.HandwritingGesture;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mk8 {
    public static int a(bg6 bg6Var, HandwritingGesture handwritingGesture) {
        yt0 yt0Var = bg6Var.a;
        o oVar = bg6Var.b;
        ((k76) yt0Var.c).a().y();
        k76 k76Var = (k76) yt0Var.c;
        k76Var.s = null;
        bg6Var.l(k76Var);
        yt0Var.b(oVar, true, i86.k);
        yt0Var.i(true);
        yt0Var.h(((k76) yt0Var.c).n);
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        bg6.h(bg6Var, fallbackText, false, false, 28);
        return 5;
    }

    public static int b(HandwritingGesture handwritingGesture, rm1 rm1Var) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        rm1Var.A(new pt0(1, fallbackText));
        return 5;
    }

    public static void c(bg6 bg6Var, long j, int i) {
        boolean zD = zb6.d(j);
        i86 i86Var = i86.k;
        if (zD) {
            yt0 yt0Var = bg6Var.a;
            o oVar = bg6Var.b;
            ((k76) yt0Var.c).a().y();
            k76 k76Var = (k76) yt0Var.c;
            k76Var.s = null;
            bg6Var.l(k76Var);
            yt0Var.b(oVar, true, i86Var);
            yt0Var.i(true);
            yt0Var.h(((k76) yt0Var.c).n);
            return;
        }
        long jE = bg6Var.e(j);
        yt0 yt0Var2 = bg6Var.a;
        o oVar2 = bg6Var.b;
        ((k76) yt0Var2.c).a().y();
        k76 k76Var2 = (k76) yt0Var2.c;
        int i2 = (int) (jE >> 32);
        int i3 = (int) (jE & 4294967295L);
        ui4 ui4Var = k76Var2.l;
        if (i2 >= i3) {
            lw.n(ps4.g(i2, i3, "Do not set reversed or empty range: ", " > "));
            return;
        }
        k76Var2.s = new gh4(new fb6(i), new zb6(fo2.d(et2.o(i2, 0, ui4Var.length()), et2.o(i3, 0, ui4Var.length()))));
        yt0Var2.b(oVar2, true, i86Var);
        yt0Var2.i(true);
        yt0Var2.h(((k76) yt0Var2.c).n);
    }

    public static void d(long j, an anVar, boolean z, rm1 rm1Var) {
        if (z) {
            j = nk8.a(j, anVar);
        }
        int i = (int) (4294967295L & j);
        rm1Var.A(new vd2(new vo1[]{new io5(i, i), new rc1(zb6.e(j), 0)}));
    }
}
