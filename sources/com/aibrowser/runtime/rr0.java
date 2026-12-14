package com.aibrowser.runtime;

import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rr0 {
    public static final double k = Math.toRadians(34.0d);
    public static final double l = Math.toRadians(30.0d);
    public static final double m = Math.toRadians(12.0d);
    public final k94 a;
    public final vc4 b;
    public final double c;
    public final double d;
    public vc4 e;
    public boolean f = false;
    public double g;
    public double h;
    public double i;
    public double j;

    public rr0(k94 k94Var, double d, double d2, vc4 vc4Var) {
        this.a = k94Var;
        this.c = d;
        this.d = d2;
        this.b = vc4Var;
    }

    public static int d(double d, double d2, double d3, double d4, double d5, double[] dArr) {
        double dAcos = 0.0d;
        if (Double.compare(d5, 0.0d) == 0) {
            dArr[0] = k;
            dArr[1] = 0.0d;
            return -1;
        }
        double d6 = d2 * 2.0d;
        int iCeil = (int) Math.ceil((d5 - d6) / d);
        double d7 = (d5 - ((((double) iCeil) * d) + d6)) / 2.0d;
        double d8 = ((d3 * d4) + d7) / d4;
        if (d8 >= -1.0d && d8 <= 1.0d) {
            dAcos = Math.acos(d8);
        }
        dArr[0] = dAcos;
        dArr[1] = d7;
        return iCeil;
    }

    public final vc4 a(vc4 vc4Var, float f) {
        float fMax;
        float fMax2;
        float fMax3;
        vc4 vc4Var2 = this.b;
        float fE = vc4Var2.e();
        float f2 = vc4Var2.f();
        float fG = vc4Var2.g();
        float fH = vc4Var2.h();
        float fMin = Math.min(fE, fG);
        float fMin2 = Math.min(f2, fH);
        float fMax4 = Math.max(fMin, fG);
        float fMax5 = Math.max(fMin2, fH);
        if (vc4Var != null) {
            float fMax6 = Math.max(vc4Var.e(), f);
            fMax2 = Math.max(vc4Var.f(), f);
            fMax3 = Math.max(vc4Var.g(), f);
            fMax = Math.max(vc4Var.h(), f);
            f = fMax6;
        } else {
            fMax = f;
            fMax2 = fMax;
            fMax3 = fMax2;
        }
        float f3 = fMin + f;
        float f4 = fMin2 + fMax2;
        return new vc4(f3, f4, (fMax4 - fMax3) - f3, (fMax5 - fMax) - f4);
    }

    public final void b(PointF[] pointFArr, boolean z) throws IOException {
        double d;
        double d2;
        double d3;
        long j;
        k94 k94Var;
        int i;
        int i2;
        double d4;
        int i3;
        rr0 rr0Var = this;
        PointF[] pointFArr2 = pointFArr;
        int length = pointFArr2.length;
        double d5 = 0.5d;
        int i4 = 0;
        boolean z2 = true;
        if (length > 2) {
            PointF pointF = pointFArr2[0];
            int i5 = length;
            int i6 = 1;
            while (i6 < length) {
                PointF pointF2 = pointFArr2[i6];
                if (Math.abs(pointF2.x - pointF.x) < 0.5d && Math.abs(pointF2.y - pointF.y) < 0.5d) {
                    pointFArr2[i6] = null;
                    i5--;
                }
                i6++;
                pointF = pointF2;
            }
            if (i5 != length) {
                PointF[] pointFArr3 = new PointF[i5];
                int i7 = 0;
                for (PointF pointF3 : pointFArr2) {
                    if (pointF3 != null) {
                        pointFArr3[i7] = pointF3;
                        i7++;
                    }
                }
                pointFArr2 = pointFArr3;
            }
        }
        int length2 = pointFArr2.length;
        double d6 = 0.0d;
        int i8 = 0;
        while (i8 < length2) {
            int i9 = i8 + 1;
            PointF pointF4 = pointFArr2[i8];
            float f = pointF4.x;
            PointF pointF5 = pointFArr2[i9 % length2];
            d6 += (double) ((f * pointF5.y) - (pointF4.y * pointF5.x));
            i8 = i9;
            d5 = d5;
        }
        double d7 = d5;
        if (d6 < 0.0d) {
            int length3 = pointFArr2.length;
            int i10 = length3 / 2;
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = (length3 - i11) - 1;
                PointF pointF6 = pointFArr2[i11];
                pointFArr2[i11] = pointFArr2[i12];
                pointFArr2[i12] = pointF6;
            }
        }
        int length4 = pointFArr2.length;
        if (length4 < 2) {
            return;
        }
        double d8 = rr0Var.c;
        k94 k94Var2 = rr0Var.a;
        if (d8 <= 0.0d) {
            PointF pointF7 = pointFArr2[0];
            rr0Var.n(pointF7.x, pointF7.y);
            for (int i13 = 1; i13 < length4; i13++) {
                PointF pointF8 = pointFArr2[i13];
                double d9 = pointF8.x;
                double d10 = pointF8.y;
                if (rr0Var.f) {
                    rr0Var.o(d9, d10);
                } else {
                    rr0Var.g = d9;
                    rr0Var.h = d10;
                    rr0Var.i = d9;
                    rr0Var.j = d10;
                    rr0Var.f = true;
                    k94Var2.g0(2);
                }
                k94Var2.H((float) d9, (float) d10);
            }
            return;
        }
        double d11 = (rr0Var.d * d7) + (d8 * (z ? 4.75d : 4.0d));
        double d12 = d11 < d7 ? d7 : d11;
        double d13 = k;
        double dCos = Math.cos(d13);
        double d14 = dCos * 2.0d * d12;
        double d15 = dCos * d12;
        double[] dArr = new double[2];
        PointF pointF9 = pointFArr2[0];
        float f2 = pointF9.x;
        int i14 = length4 - 2;
        PointF pointF10 = pointFArr2[i14];
        double d16 = d(d14, d15, dCos, d12, Math.hypot((double) (f2 - pointF10.x), (double) (pointF9.y - pointF10.y)), dArr) == 0 ? dArr[0] : d13;
        double dAtan2 = 0.0d;
        int i15 = 0;
        while (true) {
            int i16 = i15 + 1;
            if (i16 >= length4) {
                return;
            }
            PointF pointF11 = pointFArr2[i15];
            PointF pointF12 = pointFArr2[i16];
            boolean z3 = z2;
            int i17 = i4;
            PointF[] pointFArr4 = pointFArr2;
            int i18 = length4;
            double dHypot = Math.hypot(pointF12.x - pointF11.x, pointF12.y - pointF11.y);
            if (Double.compare(dHypot, 0.0d) == 0) {
                d16 = d13;
                d = d14;
                d2 = d15;
                d3 = dCos;
                d4 = d12;
                j = 0;
                k94Var = k94Var2;
            } else {
                int iD = d(d14, d15, dCos, d12, dHypot, dArr);
                d = d14;
                d2 = d15;
                d3 = dCos;
                if (iD < 0) {
                    if (!rr0Var.f) {
                        rr0Var.n(pointF11.x, pointF11.y);
                    }
                    k94Var = k94Var2;
                    d4 = d12;
                    j = 0;
                } else {
                    double d17 = dArr[i17];
                    double d18 = dArr[z3 ? 1 : 0];
                    double d19 = d16;
                    double dAtan3 = Math.atan2(pointF12.y - pointF11.y, pointF12.x - pointF11.x);
                    if (i15 == 0) {
                        PointF pointF13 = pointFArr4[i14];
                        dAtan2 = Math.atan2(pointF11.y - pointF13.y, pointF11.x - pointF13.x);
                    }
                    double d20 = Double.compare(dHypot, 0.0d) == 0 ? 0.0d : ((double) (pointF12.x - pointF11.x)) / dHypot;
                    double d21 = Double.compare(dHypot, 0.0d) == 0 ? 0.0d : ((double) (pointF12.y - pointF11.y)) / dHypot;
                    double d22 = pointF11.x;
                    double d23 = pointF11.y;
                    boolean z4 = !rr0Var.f;
                    double d24 = dAtan2 + 3.141592653589793d + d19;
                    double radians = d24 - Math.toRadians(22.0d);
                    j = 0;
                    k94Var = k94Var2;
                    double d25 = d12;
                    rr0Var.k(d24, radians, d22, d23, d25, d12, null, z4);
                    j(radians, dAtan3 - d17, d25, d25, d22, d23, false);
                    double d26 = d25;
                    double d27 = (d18 * 2.0d) + d;
                    double d28 = d22 + (d27 * d20);
                    double d29 = d23 + (d27 * d21);
                    if (iD >= 1) {
                        double d30 = dAtan3 + 3.141592653589793d;
                        double d31 = d30 + d17;
                        double d32 = d31 - l;
                        i = iD;
                        k(d31, d32, d28, d29, d26, d26, null, false);
                        double d33 = d30 + 1.5707963267948966d;
                        k(d32, d33, d28, d29, d26, d26, null, false);
                        k(d33, (d30 + 3.141592653589793d) - d13, d28, d29, d26, d26, null, false);
                        d28 += d * d20;
                        d29 += d * d21;
                        i2 = i - 1;
                    } else {
                        i = iD;
                        i2 = i;
                    }
                    double d34 = d28;
                    double d35 = d29;
                    ArrayList arrayList = new ArrayList();
                    double d36 = dAtan3 + 3.141592653589793d;
                    int i19 = i2;
                    double d37 = d36 + m;
                    rr0Var = this;
                    rr0Var.k(d36 + d13, d37, 0.0d, 0.0d, d26, d26, arrayList, false);
                    double d38 = d36 + 1.5707963267948966d;
                    rr0Var.k(d37, d38, 0.0d, 0.0d, d26, d26, arrayList, false);
                    rr0Var.k(d38, (d36 + 3.141592653589793d) - d13, 0.0d, 0.0d, d26, d26, arrayList, false);
                    PointF[] pointFArr5 = (PointF[]) arrayList.toArray(new PointF[arrayList.size()]);
                    int i20 = i17;
                    while (i20 < i19) {
                        int length5 = pointFArr5.length;
                        if (length5 % 3 == 1) {
                            PointF pointF14 = pointFArr5[i17];
                            rr0Var.n(((double) pointF14.x) + d34, ((double) pointF14.y) + d35);
                            i3 = 1;
                        } else {
                            i3 = i17;
                        }
                        while (true) {
                            int i21 = i3 + 2;
                            if (i21 < length5) {
                                PointF pointF15 = pointFArr5[i3];
                                PointF pointF16 = pointFArr5[i3 + 1];
                                PointF pointF17 = pointFArr5[i21];
                                double d39 = ((double) pointF15.x) + d34;
                                double d40 = ((double) pointF15.y) + d35;
                                double d41 = ((double) pointF16.x) + d34;
                                double d42 = ((double) pointF16.y) + d35;
                                int i22 = i20;
                                double d43 = ((double) pointF17.x) + d34;
                                double d44 = d26;
                                double d45 = ((double) pointF17.y) + d35;
                                rr0Var.o(d39, d40);
                                rr0Var.o(d41, d42);
                                rr0Var.o(d43, d45);
                                k94Var.m((float) d39, (float) d40, (float) d41, (float) d42, (float) d43, (float) d45);
                                i3 += 3;
                                length5 = length5;
                                pointFArr5 = pointFArr5;
                                i20 = i22;
                                d26 = d44;
                            }
                        }
                        d34 = (d * d20) + d34;
                        d35 = (d * d21) + d35;
                        i20++;
                        pointFArr5 = pointFArr5;
                    }
                    d4 = d26;
                    if (i != 0) {
                        d17 = d13;
                    }
                    d16 = d17;
                    dAtan2 = dAtan3;
                }
            }
            k94Var2 = k94Var;
            i15 = i16;
            dCos = d3;
            pointFArr2 = pointFArr4;
            i4 = i17;
            d14 = d;
            d15 = d2;
            length4 = i18;
            d12 = d4;
            z2 = true;
        }
    }

    public final void c(double d, double d2, double d3, double d4, boolean z) throws IOException {
        PointF[] pointFArr;
        double d5 = d3 - d;
        double d6 = d4 - d2;
        if (this.c <= 0.0d) {
            this.a.a((float) d, (float) d2, (float) d5, (float) d6);
            this.g = d;
            this.h = d2;
            this.i = d3;
            this.j = d4;
            return;
        }
        if (d5 < 1.0d) {
            float f = (float) d;
            float f2 = (float) d2;
            pointFArr = new PointF[]{new PointF(f, f2), new PointF(f, (float) d4), new PointF(f, f2)};
        } else if (d6 < 1.0d) {
            float f3 = (float) d;
            float f4 = (float) d2;
            pointFArr = new PointF[]{new PointF(f3, f4), new PointF((float) d3, f4), new PointF(f3, f4)};
        } else {
            float f5 = (float) d;
            float f6 = (float) d2;
            float f7 = (float) d3;
            float f8 = (float) d4;
            pointFArr = new PointF[]{new PointF(f5, f6), new PointF(f7, f6), new PointF(f7, f8), new PointF(f5, f8), new PointF(f5, f6)};
        }
        b(pointFArr, z);
    }

    public final void e(vc4 vc4Var) throws IOException {
        vc4 vc4VarA = a(vc4Var, 0.0f);
        this.e = vc4VarA;
        double dE = vc4VarA.e();
        double dF = this.e.f();
        double dG = this.e.g();
        double dH = this.e.h();
        double d = this.c;
        if (d <= 0.0d) {
            h(dE, dF, dG, dH);
        } else {
            double d2 = dG - dE;
            double d3 = dH - dF;
            double d4 = ((this.d * 0.5d) + (d * 4.75d)) * 0.5d;
            if (d2 < d4 && d3 < d4) {
                h(dE, dF, dG, dH);
            } else if ((d2 >= 5.0d || d3 <= 20.0d) && (d2 <= 20.0d || d3 >= 5.0d)) {
                Math.sin(m);
            } else {
                c(dE, dF, dG, dH, true);
            }
        }
        i();
    }

    public final void f(float[][] fArr) throws IOException {
        int length = fArr.length;
        PointF[] pointFArr = new PointF[length];
        for (int i = 0; i < length; i++) {
            float[] fArr2 = fArr[i];
            if (fArr2.length == 2) {
                pointFArr[i] = new PointF(fArr2[0], fArr2[1]);
            } else if (fArr2.length == 6) {
                pointFArr[i] = new PointF(fArr2[4], fArr2[5]);
            }
        }
        b(pointFArr, false);
        i();
    }

    public final void g(vc4 vc4Var) throws IOException {
        vc4 vc4VarA = a(vc4Var, (float) (this.d / 2.0d));
        this.e = vc4VarA;
        c(vc4VarA.e(), this.e.f(), this.e.g(), this.e.h(), false);
        i();
    }

    public final void h(double d, double d2, double d3, double d4) throws IOException {
        j(0.0d, 6.283185307179586d, Math.abs(d3 - d) / 2.0d, Math.abs(d4 - d2) / 2.0d, (d + d3) / 2.0d, (d2 + d4) / 2.0d, true);
    }

    public final void i() {
        if (this.f) {
            this.a.j();
        }
        double d = this.d;
        if (d > 0.0d) {
            double d2 = d / 2.0d;
            this.g -= d2;
            this.h -= d2;
            this.i += d2;
            this.j += d2;
        }
    }

    public final void j(double d, double d2, double d3, double d4, double d5, double d6, boolean z) throws IOException {
        double dCos = (Math.cos(d) * d3) + d5;
        double dSin = (Math.sin(d) * d4) + d6;
        double d7 = d2 - d;
        while (d7 < 0.0d) {
            d7 += 6.283185307179586d;
        }
        rr0 rr0Var = this;
        if (z) {
            rr0Var.n(dCos, dSin);
        }
        double d8 = d7;
        double d9 = 0.0d;
        while (d8 > 1.5707963267948966d) {
            double d10 = d + d9;
            rr0Var.k(d10, d10 + 1.5707963267948966d, d5, d6, d3, d4, null, false);
            d9 += 1.5707963267948966d;
            d8 -= 1.5707963267948966d;
            rr0Var = this;
        }
        if (d8 > 0.0d) {
            k(d + d9, d + d7, d5, d6, d3, d4, null, false);
        }
    }

    public final void k(double d, double d2, double d3, double d4, double d5, double d6, ArrayList arrayList, boolean z) throws IOException {
        double d7;
        double dCos = Math.cos(d);
        double dSin = Math.sin(d);
        double dCos2 = Math.cos(d2);
        double dSin2 = Math.sin(d2);
        double d8 = (d2 - d) / 2.0d;
        double dSin3 = Math.sin(d8);
        if (Double.compare(dSin3, 0.0d) == 0) {
            if (z) {
                double d9 = (dCos * d5) + d3;
                double d10 = (dSin * d6) + d4;
                if (arrayList != null) {
                    arrayList.add(new PointF((float) d9, (float) d10));
                    return;
                } else {
                    n(d9, d10);
                    return;
                }
            }
            return;
        }
        double dCos3 = ((1.0d - Math.cos(d8)) * 1.333333333d) / dSin3;
        double d11 = ((dCos - (dCos3 * dSin)) * d5) + d3;
        double d12 = (((dCos3 * dCos) + dSin) * d6) + d4;
        double d13 = (((dCos3 * dSin2) + dCos2) * d5) + d3;
        double d14 = ((dSin2 - (dCos3 * dCos2)) * d6) + d4;
        double d15 = (dCos2 * d5) + d3;
        double d16 = (dSin2 * d6) + d4;
        if (z) {
            double d17 = (d5 * dCos) + d3;
            d7 = d16;
            double d18 = (d6 * dSin) + d4;
            if (arrayList != null) {
                arrayList.add(new PointF((float) d17, (float) d18));
            } else {
                n(d17, d18);
            }
        } else {
            d7 = d16;
        }
        if (arrayList != null) {
            arrayList.add(new PointF((float) d11, (float) d12));
            arrayList.add(new PointF((float) d13, (float) d14));
            arrayList.add(new PointF((float) d15, (float) d7));
        } else {
            double d19 = d7;
            o(d11, d12);
            o(d13, d14);
            o(d15, d19);
            this.a.m((float) d11, (float) d12, (float) d13, (float) d14, (float) d15, (float) d19);
        }
    }

    public final vc4 l() {
        vc4 vc4Var = this.b;
        if (vc4Var == null) {
            double d = this.d;
            float f = ((float) d) / 2.0f;
            return new vc4(f, f, (float) d, (float) d);
        }
        vc4 vc4Var2 = this.e;
        if (vc4Var2 != null) {
            vc4Var = vc4Var2;
        }
        float fE = vc4Var.e() - ((float) this.g);
        float f2 = vc4Var.f() - ((float) this.h);
        return new vc4(fE, f2, (((float) this.i) - vc4Var.g()) - fE, (((float) this.j) - vc4Var.h()) - f2);
    }

    public final vc4 m() {
        double d = this.g;
        double d2 = this.h;
        return new vc4((float) d, (float) d2, (float) (this.i - d), (float) (this.j - d2));
    }

    public final void n(double d, double d2) throws IOException {
        boolean z = this.f;
        k94 k94Var = this.a;
        if (z) {
            o(d, d2);
        } else {
            this.g = d;
            this.h = d2;
            this.i = d;
            this.j = d2;
            this.f = true;
            k94Var.g0(2);
        }
        k94Var.J((float) d, (float) d2);
    }

    public final void o(double d, double d2) {
        this.g = Math.min(this.g, d);
        this.h = Math.min(this.h, d2);
        this.i = Math.max(this.i, d);
        this.j = Math.max(this.j, d2);
    }
}
