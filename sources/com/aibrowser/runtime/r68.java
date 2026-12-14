package com.aibrowser.runtime;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r68 {
    public static final long a(bg6 bg6Var, ra6 ra6Var, rb6 rb6Var, long j) {
        long j2;
        long jO = ra6Var.o();
        if ((9223372034707292159L & jO) != 9205357640488583168L && bg6Var.d().m.length() != 0) {
            long j3 = bg6Var.d().n;
            kd2 kd2VarM = ra6Var.m();
            int i = kd2VarM == null ? -1 : e96.a[kd2VarM.ordinal()];
            if (i != -1) {
                if (i == 1 || i == 2) {
                    int i2 = zb6.c;
                    j2 = j3 >> 32;
                } else {
                    if (i != 3) {
                        bv1.p();
                        return 0L;
                    }
                    int i3 = zb6.c;
                    j2 = j3 & 4294967295L;
                }
                int i4 = (int) j2;
                pb6 pb6VarC = rb6Var.c();
                if (pb6VarC != null) {
                    hs3 hs3Var = pb6VarC.b;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jO >> 32));
                    int iD = hs3Var.d(i4);
                    float f = pb6VarC.f(iD);
                    float fG = pb6VarC.g(iD);
                    float fN = et2.n(fIntBitsToFloat, Math.min(f, fG), Math.max(f, fG));
                    if (eo2.a(j, 0L) || Math.abs(fIntBitsToFloat - fN) <= ((int) (j >> 32)) / 2) {
                        float f2 = hs3Var.f(iD);
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(((hs3Var.b(iD) - f2) / 2.0f) + f2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fN)) << 32);
                        o53 o53VarE = rb6Var.e();
                        c34 c34Var = null;
                        if (o53VarE != null) {
                            if (!o53VarE.s()) {
                                o53VarE = null;
                            }
                            if (o53VarE != null) {
                                jFloatToRawIntBits = h78.a(jFloatToRawIntBits, ht7.d(o53VarE));
                            }
                        }
                        o53 o53VarE2 = rb6Var.e();
                        if (o53VarE2 == null) {
                            return jFloatToRawIntBits;
                        }
                        if (!o53VarE2.s()) {
                            o53VarE2 = null;
                        }
                        if (o53VarE2 == null) {
                            return jFloatToRawIntBits;
                        }
                        o53 o53Var = (o53) rb6Var.d.getValue();
                        if (o53Var != null) {
                            if (!o53Var.s()) {
                                o53Var = null;
                            }
                            if (o53Var != null) {
                                c34Var = new c34(o53Var.T(o53VarE2, jFloatToRawIntBits));
                            }
                        }
                        return c34Var != null ? c34Var.a : jFloatToRawIntBits;
                    }
                }
            }
        }
        return 9205357640488583168L;
    }

    public static final long b(long j) {
        long j2 = 63 & j;
        if (j2 >= 16) {
            j = (j & (-64)) | (j2 + 1);
        }
        int i = ps0.h;
        return j;
    }

    public static final long c(long j) {
        long j2 = 63 & j;
        int i = (int) j2;
        if (i <= 15) {
            return j;
        }
        if (i == at0.u.c) {
            return rl3.X(j);
        }
        if ((i == at0.v.c || i == at0.w.c) && Build.VERSION.SDK_INT < 34) {
            return rl3.X(j);
        }
        return (i != at0.x.c || Build.VERSION.SDK_INT >= 36) ? (j & (-64)) | (j2 - 1) : rl3.X(j);
    }

    public static final long d(long j) {
        int i = (int) (63 & j);
        return (i == at0.x.c || i == at0.s.c || i == at0.t.c) ? c(ps0.a(j, at0.e)) : c(j);
    }
}
