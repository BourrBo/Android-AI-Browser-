package com.aibrowser.runtime;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class rl0 implements zm1 {
    public final ql0 k;
    public final kr l;
    public zg m;
    public zg n;

    public rl0() {
        zc1 zc1Var = b91.c;
        ql0 ql0Var = new ql0();
        ql0Var.a = zc1Var;
        ql0Var.b = p53.k;
        ql0Var.c = fq1.a;
        ql0Var.d = 0L;
        this.k = ql0Var;
        this.l = new kr(this);
    }

    public static zg b(rl0 rl0Var, long j, an1 an1Var, float f, int i) {
        zg zgVarD = rl0Var.d(an1Var);
        Paint paint = (Paint) zgVarD.c;
        if (f != 1.0f) {
            j = ps0.b(ps0.c(j) * f, j);
        }
        long jA = hy6.a.a(paint);
        int i2 = ps0.h;
        if (!pl6.a(jA, j)) {
            zgVarD.g(j);
        }
        if (((Shader) zgVarD.d) != null) {
            zgVarD.j(null);
        }
        if (!qp2.o((g50) zgVarD.e, null)) {
            zgVarD.h(null);
        }
        if (zgVarD.b != i) {
            zgVarD.f(i);
        }
        if (paint.isFilterBitmap()) {
            return zgVarD;
        }
        zgVarD.i(1);
        return zgVarD;
    }

    @Override // com.aibrowser.runtime.zm1
    public final void C(long j, float f, float f2, long j2, long j3, an1 an1Var) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.k.c.s(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), f, f2, b(this, j, an1Var, 1.0f, 3));
    }

    @Override // com.aibrowser.runtime.zm1
    public final void G(long j, long j2, long j3, float f, int i) {
        pl0 pl0Var = this.k.c;
        zg zgVarK = this.n;
        if (zgVarK == null) {
            zgVarK = pj6.K();
            zgVarK.n(1);
            this.n = zgVarK;
        }
        Paint paint = (Paint) zgVarK.c;
        long jA = hy6.a.a(paint);
        int i2 = ps0.h;
        if (!pl6.a(jA, j)) {
            zgVarK.g(j);
        }
        if (((Shader) zgVarK.d) != null) {
            zgVarK.j(null);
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
        if (zgVarK.b() != i) {
            zgVarK.k(i);
        }
        if (zgVarK.c() != 0) {
            zgVarK.l(0);
        }
        if (!paint.isFilterBitmap()) {
            zgVarK.i(1);
        }
        pl0Var.o(j2, j3, zgVarK);
    }

    @Override // com.aibrowser.runtime.zm1
    public final void K0(long j, long j2, long j3, float f, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.k.c.i(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i3), b(this, j, yy1.a, f, i));
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        return this.k.a.a();
    }

    public final zg c(ed0 ed0Var, an1 an1Var, float f, g50 g50Var, int i, int i2) {
        zg zgVarD = d(an1Var);
        Paint paint = (Paint) zgVarD.c;
        if (ed0Var != null) {
            ed0Var.a(f, h(), zgVarD);
        } else {
            if (((Shader) zgVarD.d) != null) {
                zgVarD.j(null);
            }
            long jA = hy6.a.a(paint);
            long j = ps0.b;
            if (!pl6.a(jA, j)) {
                zgVarD.g(j);
            }
            if (paint.getAlpha() / 255.0f != f) {
                zgVarD.e(f);
            }
        }
        if (!qp2.o((g50) zgVarD.e, g50Var)) {
            zgVarD.h(g50Var);
        }
        if (zgVarD.b != i) {
            zgVarD.f(i);
        }
        if (paint.isFilterBitmap() == i2) {
            return zgVarD;
        }
        zgVarD.i(i2);
        return zgVarD;
    }

    public final zg d(an1 an1Var) {
        if (qp2.o(an1Var, yy1.a)) {
            zg zgVar = this.m;
            if (zgVar != null) {
                return zgVar;
            }
            zg zgVarK = pj6.K();
            zgVarK.n(0);
            this.m = zgVarK;
            return zgVarK;
        }
        if (!(an1Var instanceof r06)) {
            lw.q();
            return null;
        }
        zg zgVarK2 = this.n;
        if (zgVarK2 == null) {
            zgVarK2 = pj6.K();
            zgVarK2.n(1);
            this.n = zgVarK2;
        }
        Paint paint = (Paint) zgVarK2.c;
        float strokeWidth = paint.getStrokeWidth();
        r06 r06Var = (r06) an1Var;
        float f = r06Var.a;
        if (strokeWidth != f) {
            zgVarK2.m(f);
        }
        int iB = zgVarK2.b();
        int i = r06Var.c;
        if (iB != i) {
            zgVarK2.k(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = r06Var.b;
        if (strokeMiter != f2) {
            paint.setStrokeMiter(f2);
        }
        int iC = zgVarK2.c();
        int i2 = r06Var.d;
        if (iC == i2) {
            return zgVarK2;
        }
        zgVarK2.l(i2);
        return zgVarK2;
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        return this.k.a.e0();
    }

    @Override // com.aibrowser.runtime.zm1
    public final void f0(float f, long j, long j2) {
        this.k.c.k(f, j2, b(this, j, yy1.a, 1.0f, 3));
    }

    @Override // com.aibrowser.runtime.zm1
    public final p53 getLayoutDirection() {
        return this.k.b;
    }

    @Override // com.aibrowser.runtime.zm1
    public final void n(long j, long j2, long j3, long j4, an1 an1Var) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.k.c.l(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), b(this, j, an1Var, 1.0f, 3));
    }

    @Override // com.aibrowser.runtime.zm1
    public final void o0(xf xfVar, long j, long j2, long j3, float f, g50 g50Var, int i) {
        this.k.c.b(xfVar, j, j2, j3, c(null, yy1.a, f, g50Var, 3, i));
    }

    @Override // com.aibrowser.runtime.zm1
    public final kr r0() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.zm1
    public final void v0(gh ghVar, long j, an1 an1Var) {
        this.k.c.r(ghVar, b(this, j, an1Var, 1.0f, 3));
    }

    @Override // com.aibrowser.runtime.zm1
    public final void y(gh ghVar, ed0 ed0Var, float f, an1 an1Var, int i) {
        this.k.c.r(ghVar, c(ed0Var, an1Var, f, null, i, 1));
    }
}
