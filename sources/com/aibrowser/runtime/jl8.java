package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jl8 {
    public static final boolean a(rk2 rk2Var) {
        return !rk2Var.h && rk2Var.d;
    }

    public static final boolean b(rk2 rk2Var) {
        return rk2Var.h && !rk2Var.d;
    }

    public static final long c(rk2 rk2Var, c74 c74Var, qk2 qk2Var, boolean z) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j;
        long j2 = rk2Var.g;
        if (c74Var != null) {
            int i = qk2Var.a;
            if (i == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            } else if (i == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L));
            }
            if (c74Var == c74.l) {
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
                jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                j = jFloatToRawIntBits2 << 32;
            } else {
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
                jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
                j = jFloatToRawIntBits3 << 32;
            }
            j2 = j | (jFloatToRawIntBits & 4294967295L);
        }
        long jE = c34.e(d(rk2Var, c74Var, qk2Var), j2);
        if (z || !rk2Var.i) {
            return jE;
        }
        return 0L;
    }

    public static final long d(rk2 rk2Var, c74 c74Var, qk2 qk2Var) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j;
        if (c74Var == null) {
            return rk2Var.c;
        }
        int i = qk2Var.a;
        if (i == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (rk2Var.c >> 32));
        } else {
            if (i != 2) {
                return rk2Var.c;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (rk2Var.c & 4294967295L));
        }
        if (c74Var == c74.l) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            j = jFloatToRawIntBits3 << 32;
        }
        return j | (4294967295L & jFloatToRawIntBits);
    }
}
