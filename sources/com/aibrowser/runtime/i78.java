package com.aibrowser.runtime;

import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i78 {
    public static final long a(int i, int i2, bg6 bg6Var) {
        hk2 hk2Var;
        zf6 zf6Var;
        if (i == -1) {
            return (((long) i2) << 32) | 4294967295L;
        }
        boolean z = i > i2;
        pd1 pd1Var = bg6Var.d;
        go2 go2Var = (pd1Var == null || (zf6Var = (zf6) pd1Var.getValue()) == null) ? null : zf6Var.b;
        long jA = go2Var != null ? go2Var.a(i, false) : fo2.d(i, i);
        long jF = bg6Var.f(jA);
        if (zb6.d(jA) && zb6.d(jF)) {
            hk2Var = hk2.k;
        } else if (zb6.d(jA) || zb6.d(jF)) {
            hk2Var = (!zb6.d(jA) || zb6.d(jF)) ? hk2.n : hk2.l;
        } else {
            hk2Var = hk2.m;
        }
        int iOrdinal = hk2Var.ordinal();
        wu6 wu6Var = wu6.l;
        wu6 wu6Var2 = wu6.k;
        if (iOrdinal == 0) {
            if (z) {
                wu6Var = wu6Var2;
            }
            return ie8.a(i, wu6Var);
        }
        if (iOrdinal == 1) {
            if (z) {
                return i == ((int) (jF >> 32)) ? ie8.a(i, wu6Var2) : ie8.a((int) (jF & 4294967295L), wu6Var);
            }
            return i == ((int) (jF & 4294967295L)) ? ie8.a(i, wu6Var) : ie8.a((int) (jF >> 32), wu6Var2);
        }
        if (iOrdinal == 2) {
            return z ? ie8.a((int) (jF & 4294967295L), wu6Var2) : ie8.a((int) (jF >> 32), wu6Var);
        }
        if (iOrdinal == 3) {
            return (((long) i) << 32) | 4294967295L;
        }
        bv1.p();
        return 0L;
    }

    public static final void b(TextPaint textPaint, float f) {
        if (Float.isNaN(f)) {
            return;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        textPaint.setAlpha(Math.round(f * 255.0f));
    }
}
