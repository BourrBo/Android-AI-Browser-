package com.aibrowser.runtime;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g6 implements Cloneable, Serializable {
    public double k;
    public double l;
    public double m;
    public double n;
    public double o;
    public double p;
    public transient int q;

    public g6(g6 g6Var) {
        this.q = g6Var.q;
        this.k = g6Var.k;
        this.l = g6Var.l;
        this.m = g6Var.m;
        this.n = g6Var.n;
        this.o = g6Var.o;
        this.p = g6Var.p;
    }

    public static g6 d(double d, double d2) {
        g6 g6Var = new g6();
        g6Var.k = d;
        g6Var.n = d2;
        g6Var.p = 0.0d;
        g6Var.o = 0.0d;
        g6Var.m = 0.0d;
        g6Var.l = 0.0d;
        if (d == 1.0d && d2 == 1.0d) {
            g6Var.q = 0;
            return g6Var;
        }
        g6Var.q = -1;
        return g6Var;
    }

    public static g6 e(double d, double d2) {
        g6 g6Var = new g6();
        g6Var.n = 1.0d;
        g6Var.k = 1.0d;
        g6Var.l = 0.0d;
        g6Var.m = 0.0d;
        g6Var.o = d;
        g6Var.p = d2;
        if (d == 0.0d && d2 == 0.0d) {
            g6Var.q = 0;
            return g6Var;
        }
        g6Var.q = 1;
        return g6Var;
    }

    public final void a(g6 g6Var) {
        double d = g6Var.k;
        double d2 = this.k;
        double d3 = g6Var.l;
        double d4 = this.m;
        double d5 = (d3 * d4) + (d * d2);
        double d6 = this.l;
        double d7 = this.n;
        double d8 = (d3 * d7) + (d * d6);
        double d9 = g6Var.m;
        double d10 = d9 * d2;
        double d11 = g6Var.n;
        double d12 = (d11 * d4) + d10;
        double d13 = (d11 * d7) + (d9 * d6);
        double d14 = g6Var.o;
        double d15 = d14 * d2;
        double d16 = g6Var.p;
        double d17 = (d4 * d16) + d15 + this.o;
        double d18 = (d7 * d16) + (d14 * d6) + this.p;
        this.q = -1;
        this.k = d5;
        this.l = d8;
        this.m = d12;
        this.n = d13;
        this.o = d17;
        this.p = d18;
    }

    public final void c(double[] dArr) {
        dArr[0] = this.k;
        dArr[1] = this.l;
        dArr[2] = this.m;
        dArr[3] = this.n;
        if (dArr.length > 4) {
            dArr[4] = this.o;
            dArr[5] = this.p;
        }
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g6) {
            g6 g6Var = (g6) obj;
            if (this.k == g6Var.k && this.m == g6Var.m && this.o == g6Var.o && this.l == g6Var.l && this.n == g6Var.n && this.p == g6Var.p) {
                return true;
            }
        }
        return false;
    }

    public final void f(double d, double d2) {
        a(d(d, d2));
    }

    public final Matrix g() {
        Matrix matrix = new Matrix();
        matrix.setValues(new float[]{(float) this.k, (float) this.m, (float) this.o, (float) this.l, (float) this.n, (float) this.p, 0.0f, 0.0f, 1.0f});
        return matrix;
    }

    public final void h(PointF pointF, PointF pointF2) {
        double d = pointF.x;
        double d2 = this.k * d;
        double d3 = pointF.y;
        pointF2.set((float) ((this.m * d3) + d2 + this.o), (float) ((d3 * this.n) + (d * this.l) + this.p));
    }

    public final void i(float[] fArr, float[] fArr2) {
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (true) {
            i2--;
            if (i2 < 0) {
                return;
            }
            float f = fArr[i];
            double d = f;
            double d2 = fArr[i + 1];
            fArr2[i3] = (float) ((this.m * d2) + (this.k * d) + this.o);
            fArr2[i3 + 1] = (float) ((d2 * this.n) + (d * this.l) + this.p);
            i += 2;
            i3 += 2;
        }
    }

    public final String toString() {
        return g6.class.getName() + "[[" + this.k + ", " + this.m + ", " + this.o + "], [" + this.l + ", " + this.n + ", " + this.p + "]]";
    }

    public g6() {
        this.q = 0;
        this.n = 1.0d;
        this.k = 1.0d;
        this.p = 0.0d;
        this.o = 0.0d;
        this.m = 0.0d;
        this.l = 0.0d;
    }
}
