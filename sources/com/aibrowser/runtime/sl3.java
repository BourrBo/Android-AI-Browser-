package com.aibrowser.runtime;

import android.graphics.PointF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sl3 implements Cloneable {
    public float[] k;

    public sl3(g6 g6Var) {
        this.k = new float[]{(float) g6Var.k, (float) g6Var.l, 0.0f, (float) g6Var.m, (float) g6Var.n, 0.0f, (float) g6Var.o, (float) g6Var.p, 1.0f};
    }

    public static sl3 d(th0 th0Var) {
        if (!(th0Var instanceof rh0)) {
            return new sl3();
        }
        rh0 rh0Var = (rh0) th0Var;
        if (rh0Var.k.size() < 6) {
            return new sl3();
        }
        for (int i = 0; i < 6; i++) {
            if (!(rh0Var.j0(i) instanceof ei0)) {
                return new sl3();
            }
        }
        sl3 sl3Var = new sl3();
        float[] fArr = new float[9];
        sl3Var.k = fArr;
        fArr[0] = ((ei0) rh0Var.j0(0)).f0();
        sl3Var.k[1] = ((ei0) rh0Var.j0(1)).f0();
        sl3Var.k[3] = ((ei0) rh0Var.j0(2)).f0();
        sl3Var.k[4] = ((ei0) rh0Var.j0(3)).f0();
        sl3Var.k[6] = ((ei0) rh0Var.j0(4)).f0();
        sl3Var.k[7] = ((ei0) rh0Var.j0(5)).f0();
        sl3Var.k[8] = 1.0f;
        return sl3Var;
    }

    public static sl3 e(double d, float f, float f2) {
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        return new sl3(fCos, fSin, -fSin, fCos, f, f2);
    }

    public static sl3 f(float f, float f2) {
        return new sl3(f, 0.0f, 0.0f, f2, 0.0f, 0.0f);
    }

    public static sl3 i(float f, float f2) {
        return new sl3(1.0f, 0.0f, 0.0f, 1.0f, f, f2);
    }

    public static boolean n(float f) {
        return Math.abs(f) <= Float.MAX_VALUE;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final sl3 clone() {
        return new sl3((float[]) this.k.clone());
    }

    public final g6 c() {
        float[] fArr = this.k;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[3];
        float f4 = fArr[4];
        float f5 = fArr[6];
        float f6 = fArr[7];
        g6 g6Var = new g6();
        g6Var.q = -1;
        g6Var.k = f;
        g6Var.l = f2;
        g6Var.m = f3;
        g6Var.n = f4;
        g6Var.o = f5;
        g6Var.p = f6;
        return g6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sl3.class == obj.getClass()) {
            return Arrays.equals(this.k, ((sl3) obj).k);
        }
        return false;
    }

    public final float g() {
        float[] fArr = this.k;
        if (fArr[1] == 0.0f) {
            return fArr[0];
        }
        return (float) Math.sqrt(Math.pow(this.k[1], 2.0d) + Math.pow(fArr[0], 2.0d));
    }

    public final float h() {
        float[] fArr = this.k;
        float f = fArr[3];
        if (f == 0.0f) {
            return fArr[4];
        }
        return (float) Math.sqrt(Math.pow(this.k[4], 2.0d) + Math.pow(f, 2.0d));
    }

    public final int hashCode() {
        return Arrays.hashCode(this.k);
    }

    public final float k() {
        return this.k[6];
    }

    public final float l() {
        return this.k[7];
    }

    public final sl3 o(sl3 sl3Var) {
        return p(sl3Var, new sl3());
    }

    public final sl3 p(sl3 sl3Var, sl3 sl3Var2) {
        float[] fArr = (sl3Var2 == null || sl3Var2 == sl3Var || sl3Var2 == this) ? new float[9] : sl3Var2.k;
        float[] fArr2 = this.k;
        float[] fArr3 = sl3Var.k;
        float f = fArr2[0] * fArr3[0];
        float f2 = fArr2[1];
        float f3 = fArr3[3];
        float f4 = fArr2[2];
        float f5 = fArr3[6];
        float f6 = (f4 * f5) + (f2 * f3) + f;
        fArr[0] = f6;
        float f7 = fArr2[0];
        float f8 = fArr3[1] * f7;
        float f9 = fArr3[4];
        float f10 = fArr3[7];
        fArr[1] = (f4 * f10) + (f2 * f9) + f8;
        float f11 = f7 * fArr3[2];
        float f12 = fArr2[1];
        float f13 = fArr3[5];
        float f14 = fArr3[8];
        fArr[2] = (f4 * f14) + (f12 * f13) + f11;
        float f15 = fArr2[3];
        float f16 = fArr3[0];
        float f17 = fArr2[4];
        float f18 = (f3 * f17) + (f15 * f16);
        float f19 = fArr2[5];
        fArr[3] = (f19 * f5) + f18;
        float f20 = fArr2[3];
        float f21 = fArr3[1];
        fArr[4] = (f19 * f10) + (f17 * f9) + (f20 * f21);
        float f22 = fArr3[2];
        fArr[5] = (f19 * f14) + (fArr2[4] * f13) + (f20 * f22);
        float f23 = fArr2[6] * f16;
        float f24 = fArr2[7];
        float f25 = (fArr3[3] * f24) + f23;
        float f26 = fArr2[8];
        fArr[6] = (f5 * f26) + f25;
        float f27 = fArr2[6];
        fArr[7] = (f10 * f26) + (f24 * fArr3[4]) + (f21 * f27);
        fArr[8] = (f26 * f14) + (fArr2[7] * fArr3[5]) + (f27 * f22);
        if (!n(f6) || !n(fArr[1]) || !n(fArr[2]) || !n(fArr[3]) || !n(fArr[4]) || !n(fArr[5]) || !n(fArr[6]) || !n(fArr[7]) || !n(fArr[8])) {
            lw.n("Multiplying two matrices produces illegal values");
            return null;
        }
        if (sl3Var2 == null) {
            return new sl3(fArr);
        }
        sl3Var2.k = fArr;
        return sl3Var2;
    }

    public final PointF q(float f, float f2) {
        float[] fArr = this.k;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[3];
        float f6 = fArr[4];
        return new PointF((f5 * f2) + (f3 * f) + fArr[6], (f2 * f6) + (f * f4) + fArr[7]);
    }

    public final String toString() {
        return "[" + this.k[0] + "," + this.k[1] + "," + this.k[3] + "," + this.k[4] + "," + this.k[6] + "," + this.k[7] + "]";
    }

    public sl3(float[] fArr) {
        this.k = fArr;
    }

    public sl3(float f, float f2, float f3, float f4, float f5, float f6) {
        this.k = new float[]{f, f2, 0.0f, f3, f4, 0.0f, f5, f6, 1.0f};
    }

    public sl3() {
        this.k = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }
}
