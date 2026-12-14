package com.aibrowser.runtime;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rg8 {
    public static float a(EdgeEffect edgeEffect, float f, float f2, wc1 wc1Var) {
        float f3 = lo1.a;
        double dA = wc1Var.a() * 386.0878f * 160.0f * 0.84f;
        double dAbs = Math.abs(f) * 0.35f;
        double d = ((double) lo1.a) * dA;
        if (((float) (Math.exp((lo1.b / lo1.c) * Math.log(dAbs / d)) * d)) > c(edgeEffect) * f2) {
            return 0.0f;
        }
        d(edgeEffect, rl3.U(f));
        return f;
    }

    public static EdgeEffect b(Context context) {
        return Build.VERSION.SDK_INT >= 31 ? le.a(context) : new nb2(context);
    }

    public static float c(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return le.d(edgeEffect);
        }
        return 0.0f;
    }

    public static void d(EdgeEffect edgeEffect, int i) {
        if (Build.VERSION.SDK_INT >= 31) {
            edgeEffect.onAbsorb(i);
        } else if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(i);
        }
    }

    public static float e(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return le.f(edgeEffect, f, f2);
        }
        edgeEffect.onPull(f, f2);
        return f;
    }

    public static void f(EdgeEffect edgeEffect, float f) {
        if (!(edgeEffect instanceof nb2)) {
            edgeEffect.onRelease();
            return;
        }
        nb2 nb2Var = (nb2) edgeEffect;
        float f2 = nb2Var.b + f;
        nb2Var.b = f2;
        if (Math.abs(f2) > nb2Var.a) {
            nb2Var.onRelease();
        }
    }
}
