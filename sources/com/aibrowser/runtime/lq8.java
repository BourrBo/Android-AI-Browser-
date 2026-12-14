package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lq8 {
    public static final float a(long j, c15 c15Var) {
        float f = c15Var.d;
        float f2 = c15Var.c;
        if (ht7.a(j, c15Var)) {
            return 0.0f;
        }
        float fD = c34.d(c34.e(c15Var.f(), j));
        if (fD >= Float.MAX_VALUE) {
            fD = Float.MAX_VALUE;
        }
        float fD2 = c34.d(c34.e((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(c15Var.b)) & 4294967295L), j));
        if (fD2 < fD) {
            fD = fD2;
        }
        float fD3 = c34.d(c34.e((((long) Float.floatToRawIntBits(c15Var.a)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), j));
        if (fD3 < fD) {
            fD = fD3;
        }
        float fD4 = c34.d(c34.e((((long) Float.floatToRawIntBits(f)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32), j));
        return fD4 < fD ? fD4 : fD;
    }
}
