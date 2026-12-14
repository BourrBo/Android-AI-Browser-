package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface wc1 {
    default int B0(float f) {
        float fM0 = m0(f);
        if (Float.isInfinite(fM0)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fM0);
    }

    default float E(long j) {
        if (!rc6.a(qc6.b(j), 4294967296L)) {
            tl2.b("Only Sp can convert to Px");
        }
        float[] fArr = g52.a;
        if (e0() < 1.03f) {
            return e0() * qc6.c(j);
        }
        f52 f52VarA = g52.a(e0());
        if (f52VarA != null) {
            return f52VarA.b(qc6.c(j));
        }
        return e0() * qc6.c(j);
    }

    default long G0(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fM0 = m0(yk1.b(j));
        float fM1 = m0(yk1.a(j));
        return (((long) Float.floatToRawIntBits(fM0)) << 32) | (((long) Float.floatToRawIntBits(fM1)) & 4294967295L);
    }

    default float J0(long j) {
        if (!rc6.a(qc6.b(j), 4294967296L)) {
            tl2.b("Only Sp can convert to Px");
        }
        return m0(E(j));
    }

    default long M(float f) {
        return u(X(f));
    }

    default float S(int i) {
        return i / a();
    }

    default float X(float f) {
        return f / a();
    }

    float a();

    float e0();

    default float m0(float f) {
        return a() * f;
    }

    default long u(float f) {
        float[] fArr = g52.a;
        if (e0() < 1.03f) {
            return vp2.t(f / e0(), 4294967296L);
        }
        f52 f52VarA = g52.a(e0());
        return vp2.t(f52VarA != null ? f52VarA.a(f) : f / e0(), 4294967296L);
    }

    default long v(long j) {
        if (j != 9205357640488583168L) {
            return he.c(X(Float.intBitsToFloat((int) (j >> 32))), X(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    default int w0(long j) {
        return Math.round(J0(j));
    }
}
