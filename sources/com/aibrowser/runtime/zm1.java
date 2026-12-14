package com.aibrowser.runtime;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public interface zm1 extends wc1 {
    static void B(zm1 zm1Var, gh ghVar, ed0 ed0Var, float f, r06 r06Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        an1 an1Var = r06Var;
        if ((i & 8) != 0) {
            an1Var = yy1.a;
        }
        zm1Var.y(ghVar, ed0Var, f2, an1Var, (i & 32) != 0 ? 3 : 0);
    }

    static void I(zm1 zm1Var, gh ghVar, long j, an1 an1Var, int i) {
        if ((i & 8) != 0) {
            an1Var = yy1.a;
        }
        zm1Var.v0(ghVar, j, an1Var);
    }

    static long Y(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static void c0(zm1 zm1Var, xf xfVar, long j, long j2, float f, g50 g50Var, int i, int i2) {
        zm1Var.o0(xfVar, 0L, j, (i2 & 16) != 0 ? j : j2, (i2 & 32) != 0 ? 1.0f : f, g50Var, (i2 & 512) != 0 ? 1 : i);
    }

    static void g0(zm1 zm1Var, long j, float f, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = zm1Var.C0();
        }
        zm1Var.f0(f, j, j2);
    }

    static void j(zm1 zm1Var, long j, long j2, long j3, float f, int i) {
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long j4 = j2;
        zm1Var.K0(j, j4, (i & 4) != 0 ? Y(zm1Var.h(), j4) : j3, (i & 8) != 0 ? 1.0f : f, (i & 64) != 0 ? 3 : 0);
    }

    static void l0(k63 k63Var, ed0 ed0Var, long j, long j2, float f, float f2) {
        rl0 rl0Var = k63Var.k;
        pl0 pl0Var = rl0Var.k.c;
        zg zgVarK = rl0Var.n;
        if (zgVarK == null) {
            zgVarK = pj6.K();
            zgVarK.n(1);
            rl0Var.n = zgVarK;
        }
        Paint paint = (Paint) zgVarK.c;
        if (ed0Var != null) {
            ed0Var.a(f2, rl0Var.h(), zgVarK);
        } else if (paint.getAlpha() / 255.0f != f2) {
            zgVarK.e(f2);
        }
        if (!qp2.o((g50) zgVarK.e, null)) {
            zgVarK.h(null);
        }
        if (zgVarK.b != 3) {
            zgVarK.f(3);
        }
        if (paint.getStrokeWidth() != f) {
            zgVarK.m(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (zgVarK.b() != 0) {
            zgVarK.k(0);
        }
        if (zgVarK.c() != 0) {
            zgVarK.l(0);
        }
        if (!paint.isFilterBitmap()) {
            zgVarK.i(1);
        }
        pl0Var.o(j, j2, zgVarK);
    }

    static void m(zm1 zm1Var, long j, long j2, long j3, float f, int i, int i2) {
        zm1Var.G(j, j2, j3, f, (i2 & 16) != 0 ? 0 : i);
    }

    static void o(k63 k63Var, ed0 ed0Var, long j, long j2, long j3, an1 an1Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j4 = j;
        k63Var.e(ed0Var, j4, (i & 4) != 0 ? Y(k63Var.k.h(), j4) : j2, j3, 1.0f, (i & 32) != 0 ? yy1.a : an1Var);
    }

    static void t(k63 k63Var, xf xfVar, g50 g50Var) {
        rl0 rl0Var = k63Var.k;
        rl0Var.k.c.d(xfVar, rl0Var.c(null, yy1.a, 1.0f, g50Var, 3, 1));
    }

    static void u0(k63 k63Var, ed0 ed0Var, long j, long j2, float f, an1 an1Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = Y(k63Var.k.h(), j3);
        }
        k63Var.d(ed0Var, j3, j2, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? yy1.a : an1Var);
    }

    static void x(zm1 zm1Var, long j, long j2, long j3, long j4, an1 an1Var, int i) {
        zm1Var.n(j, (i & 2) != 0 ? 0L : j2, j3, j4, an1Var);
    }

    void C(long j, float f, float f2, long j2, long j3, an1 an1Var);

    default long C0() {
        return vp2.i(r0().z());
    }

    void G(long j, long j2, long j3, float f, int i);

    void K0(long j, long j2, long j3, float f, int i);

    void f0(float f, long j, long j2);

    p53 getLayoutDirection();

    default long h() {
        return r0().z();
    }

    void n(long j, long j2, long j3, long j4, an1 an1Var);

    void o0(xf xfVar, long j, long j2, long j3, float f, g50 g50Var, int i);

    kr r0();

    void v0(gh ghVar, long j, an1 an1Var);

    void y(gh ghVar, ed0 ed0Var, float f, an1 an1Var, int i);
}
