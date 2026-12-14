package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kf6 {
    public c74 a;
    public long b;

    public kf6(c74 c74Var, int i) {
        this(0L, (i & 1) != 0 ? null : c74Var);
    }

    public static long a(kf6 kf6Var, long j, float f) {
        long jF = c34.f(kf6Var.b, j);
        kf6Var.b = jF;
        float fC = kf6Var.a == null ? c34.c(jF) : Math.abs(kf6Var.b(jF));
        if (fC <= 0.0f || fC < f) {
            return 9205357640488583168L;
        }
        c74 c74Var = kf6Var.a;
        long j2 = kf6Var.b;
        if (c74Var == null) {
            float fC2 = c34.c(j2);
            return c34.e(kf6Var.b, c34.g(f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) / fC2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) / fC2)) & 4294967295L)));
        }
        float fB = kf6Var.b(j2) - (Math.signum(kf6Var.b(kf6Var.b)) * f);
        long j3 = kf6Var.b;
        c74 c74Var2 = kf6Var.a;
        c74 c74Var3 = c74.l;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c74Var2 == c74Var3 ? j3 & 4294967295L : j3 >> 32));
        if (kf6Var.a == c74Var3) {
            return (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fB)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
    }

    public final float b(long j) {
        return Float.intBitsToFloat((int) (this.a == c74.l ? j >> 32 : j & 4294967295L));
    }

    public kf6(long j, c74 c74Var) {
        this.a = c74Var;
        this.b = j;
    }
}
