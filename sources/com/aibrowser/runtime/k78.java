package com.aibrowser.runtime;

import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k78 {
    public static float a(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHandwritingGestureLineMargin();
    }

    public static float b(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHandwritingSlop();
    }

    public static final long c(pb6 pb6Var, int i, boolean z, boolean z2) {
        hs3 hs3Var = pb6Var.b;
        long j = pb6Var.c;
        int iD = hs3Var.d(i);
        if (iD >= hs3Var.f) {
            return 9205357640488583168L;
        }
        return (((long) Float.floatToRawIntBits(et2.n(pb6Var.e(i, pb6Var.a(((!z || z2) && (z || !z2)) ? Math.max(i + (-1), 0) : i) == pb6Var.i(i)), 0.0f, (int) (j >> 32)))) << 32) | (((long) Float.floatToRawIntBits(et2.n(hs3Var.b(iD), 0.0f, (int) (j & 4294967295L)))) & 4294967295L);
    }
}
