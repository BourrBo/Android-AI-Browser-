package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class a75 extends xs0 {
    public static final zu3 r = new zu3();
    public final xu6 d;
    public final float e;
    public final float f;
    public final vf6 g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final zj1 k;
    public final z65 l;
    public final w65 m;
    public final zj1 n;
    public final z65 o;
    public final w65 p;
    public final boolean q;

    /* JADX WARN: Code duplicated, block: B:41:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:42:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:45:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:47:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:53:0x0213  */
    /* JADX WARN: Code duplicated, block: B:56:0x021c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0230  */
    /* JADX WARN: Code duplicated, block: B:65:0x0248  */
    /* JADX WARN: Code duplicated, block: B:75:0x0213 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x020e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public a75(String str, float[] fArr, xu6 xu6Var, float[] fArr2, zj1 zj1Var, zj1 zj1Var2, float f, float f2, vf6 vf6Var, int i) {
        char c;
        float f3;
        float[] fArr3;
        float f4;
        float[] fArr4;
        a75 a75Var;
        double d;
        boolean z;
        int i2;
        super(i, 12884901888L, str);
        this.d = xu6Var;
        this.e = f;
        this.f = f2;
        this.g = vf6Var;
        this.k = zj1Var;
        byte b = 1;
        this.l = new z65(this, b);
        byte b2 = 0;
        this.m = new w65(this, b2);
        this.n = zj1Var2;
        this.o = new z65(this, b2);
        this.p = new w65(this, b);
        if (fArr.length != 6 && fArr.length != 9) {
            lw.n("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
            throw null;
        }
        if (f >= f2) {
            throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f2 + "; min must be strictly < max");
        }
        float[] fArr5 = new float[6];
        if (fArr.length == 9) {
            float f5 = fArr[0];
            float f6 = fArr[1];
            float f7 = f5 + f6 + fArr[2];
            fArr5[0] = f5 / f7;
            fArr5[1] = f6 / f7;
            float f8 = fArr[3];
            float f9 = fArr[4];
            float f10 = f8 + f9 + fArr[5];
            fArr5[2] = f8 / f10;
            fArr5[3] = f9 / f10;
            float f11 = fArr[6];
            float f12 = fArr[7];
            float f13 = f11 + f12 + fArr[8];
            fArr5[4] = f11 / f13;
            fArr5[5] = f12 / f13;
        } else {
            System.arraycopy(fArr, 0, fArr5, 0, 6);
        }
        this.h = fArr5;
        if (fArr2 == null) {
            float f14 = fArr5[0];
            float f15 = fArr5[1];
            float f16 = fArr5[2];
            float f17 = fArr5[3];
            float f18 = fArr5[4];
            float f19 = fArr5[5];
            f3 = 1.0f;
            float f20 = xu6Var.a;
            c = 1;
            float f21 = xu6Var.b;
            float f22 = 1.0f - f14;
            float f23 = f22 / f15;
            float f24 = 1.0f - f16;
            float f25 = 1.0f - f18;
            float f26 = (1.0f - f20) / f21;
            float f27 = f14 / f15;
            float f28 = (f16 / f17) - f27;
            float f29 = (f20 / f21) - f27;
            float f30 = (f24 / f17) - f23;
            float f31 = (f18 / f19) - f27;
            float f32 = (((f26 - f23) * f28) - (f29 * f30)) / ((((f25 / f19) - f23) * f28) - (f30 * f31));
            float f33 = (f29 - (f31 * f32)) / f28;
            float f34 = (1.0f - f33) - f32;
            float f35 = f34 / f15;
            float f36 = f33 / f17;
            float f37 = f32 / f19;
            fArr3 = new float[]{f14 * f35, f34, (f22 - f15) * f35, f16 * f36, f33, (f24 - f17) * f36, f18 * f37, f32, (f25 - f19) * f37};
            this.i = fArr3;
        } else {
            c = 1;
            f3 = 1.0f;
            if (fArr2.length != 9) {
                lw.n(ps4.h(fArr2.length, "Transform must have 9 entries! Has "));
                throw null;
            }
            this.i = fArr2;
            fArr3 = fArr2;
        }
        this.j = pj6.h0(fArr3);
        float fI = qu2.i(fArr5);
        float[] fArr6 = at0.a;
        if (fI / qu2.i(at0.b) > 0.9f) {
            float[] fArr7 = at0.a;
            float f38 = fArr5[0];
            float f39 = fArr7[0];
            float f40 = fArr5[c];
            float f41 = fArr7[c];
            float f42 = fArr5[2];
            float f43 = fArr7[2];
            float f44 = fArr5[3];
            float f45 = fArr7[3];
            float f46 = fArr5[4];
            float f47 = fArr7[4];
            float f48 = fArr5[5];
            float f49 = fArr7[5];
            f4 = 0.0f;
            float[] fArr8 = new float[6];
            fArr8[0] = f38 - f39;
            fArr8[c] = f40 - f41;
            fArr8[2] = f42 - f43;
            fArr8[3] = f44 - f45;
            fArr8[4] = f46 - f47;
            fArr8[5] = f48 - f49;
            float f50 = fArr8[0];
            float f51 = fArr8[c];
            if (((f41 - f49) * f50) - ((f39 - f47) * f51) >= 0.0f && ((f39 - f43) * f51) - ((f41 - f45) * f50) >= 0.0f) {
                float f52 = fArr8[2];
                float f53 = fArr8[3];
                if (((f45 - f41) * f52) - ((f43 - f39) * f53) >= 0.0f && ((f43 - f47) * f53) - ((f45 - f49) * f52) >= 0.0f) {
                    float f54 = fArr8[4];
                    float f55 = fArr8[5];
                    if (((f49 - f45) * f54) - ((f47 - f43) * f55) < 0.0f || ((f47 - f39) * f55) - ((f49 - f41) * f54) < 0.0f) {
                    }
                }
            }
            if (i != 0) {
                fArr4 = at0.a;
                if (fArr5 == fArr4) {
                    i2 = 0;
                    while (true) {
                        if (i2 < 6) {
                            if (Float.compare(fArr5[i2], fArr4[i2]) != 0 || Math.abs(fArr5[i2] - fArr4[i2]) <= 0.001f) {
                                i2++;
                            }
                        } else if (pj6.V(xu6Var, pj6.D)) {
                            float[] fArr9 = at0.a;
                            a75Var = at0.e;
                            d = 0.0d;
                            while (true) {
                                if (d <= 1.0d) {
                                    z = c;
                                } else if (Math.abs(zj1Var.b(d) - a75Var.k.b(d)) > 0.001d) {
                                }
                                d += 0.00392156862745098d;
                            }
                        }
                    }
                } else if (pj6.V(xu6Var, pj6.D) && f == f4 && f2 == f3) {
                    float[] fArr10 = at0.a;
                    a75Var = at0.e;
                    d = 0.0d;
                    while (true) {
                        if (d <= 1.0d) {
                            z = c;
                        } else if (Math.abs(zj1Var.b(d) - a75Var.k.b(d)) > 0.001d && Math.abs(zj1Var2.b(d) - a75Var.n.b(d)) <= 0.001d) {
                            d += 0.00392156862745098d;
                        }
                    }
                }
                z = 0;
            } else {
                z = c;
            }
            this.q = z;
        }
        f4 = 0.0f;
        int i3 = (f > f4 ? 1 : (f == f4 ? 0 : -1));
        if (i != 0) {
            fArr4 = at0.a;
            if (fArr5 == fArr4) {
                i2 = 0;
                while (true) {
                    if (i2 < 6) {
                        if (Float.compare(fArr5[i2], fArr4[i2]) != 0) {
                        }
                        i2++;
                    } else if (pj6.V(xu6Var, pj6.D)) {
                        float[] fArr11 = at0.a;
                        a75Var = at0.e;
                        d = 0.0d;
                        while (true) {
                            if (d <= 1.0d) {
                                z = c;
                            } else if (Math.abs(zj1Var.b(d) - a75Var.k.b(d)) > 0.001d) {
                            }
                            d += 0.00392156862745098d;
                        }
                    }
                }
            } else if (pj6.V(xu6Var, pj6.D)) {
                float[] fArr12 = at0.a;
                a75Var = at0.e;
                d = 0.0d;
                while (true) {
                    if (d <= 1.0d) {
                        z = c;
                    } else if (Math.abs(zj1Var.b(d) - a75Var.k.b(d)) > 0.001d) {
                    }
                    d += 0.00392156862745098d;
                }
            }
            z = 0;
        } else {
            z = c;
        }
        this.q = z;
    }

    @Override // com.aibrowser.runtime.xs0
    public final float a(int i) {
        return this.f;
    }

    @Override // com.aibrowser.runtime.xs0
    public final float b(int i) {
        return this.e;
    }

    @Override // com.aibrowser.runtime.xs0
    public final boolean c() {
        return this.q;
    }

    @Override // com.aibrowser.runtime.xs0
    public final long d(float f, float f2, float f3) {
        double d = f;
        w65 w65Var = this.p;
        float fB = (float) w65Var.b(d);
        float fB2 = (float) w65Var.b(f2);
        float fB3 = (float) w65Var.b(f3);
        float[] fArr = this.i;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits((fArr[6] * fB3) + ((fArr[3] * fB2) + (fArr[0] * fB)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((fArr[7] * fB3) + (fArr[4] * fB2) + (fArr[1] * fB))));
    }

    @Override // com.aibrowser.runtime.xs0
    public final float e(float f, float f2, float f3) {
        double d = f;
        w65 w65Var = this.p;
        float fB = (float) w65Var.b(d);
        float fB2 = (float) w65Var.b(f2);
        float fB3 = (float) w65Var.b(f3);
        float[] fArr = this.i;
        return (fArr[8] * fB3) + (fArr[5] * fB2) + (fArr[2] * fB);
    }

    @Override // com.aibrowser.runtime.xs0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a75.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        a75 a75Var = (a75) obj;
        if (Float.compare(a75Var.e, this.e) != 0 || Float.compare(a75Var.f, this.f) != 0 || !qp2.o(this.d, a75Var.d) || !Arrays.equals(this.h, a75Var.h)) {
            return false;
        }
        vf6 vf6Var = a75Var.g;
        vf6 vf6Var2 = this.g;
        if (vf6Var2 != null) {
            return qp2.o(vf6Var2, vf6Var);
        }
        if (vf6Var == null) {
            return true;
        }
        if (qp2.o(this.k, a75Var.k)) {
            return qp2.o(this.n, a75Var.n);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.xs0
    public final long f(float f, float f2, float f3, float f4, xs0 xs0Var) {
        float[] fArr = this.j;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        w65 w65Var = this.m;
        return rl3.b((float) w65Var.b(f5), (float) w65Var.b(f6), (float) w65Var.b(f7), f4, xs0Var);
    }

    @Override // com.aibrowser.runtime.xs0
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.h) + ((this.d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.e;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        vf6 vf6Var = this.g;
        int iHashCode2 = iFloatToIntBits2 + (vf6Var != null ? vf6Var.hashCode() : 0);
        if (vf6Var != null) {
            return iHashCode2;
        }
        return this.n.hashCode() + ((this.k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    public a75(String str, float[] fArr, xu6 xu6Var, final vf6 vf6Var, int i) {
        double d;
        zj1 zj1Var;
        zj1 zj1Var2;
        double d2 = vf6Var.a;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = d2 == -3.0d;
        double d3 = vf6Var.g;
        double d4 = vf6Var.f;
        if (z) {
            d = -3.0d;
            final byte b3 = 4;
            zj1Var = new zj1() { // from class: com.aibrowser.runtime.y65
                @Override // com.aibrowser.runtime.zj1
                public final double b(double d5) {
                    byte b4 = b3;
                    vf6 vf6Var2 = vf6Var;
                    switch (b4) {
                        case 0:
                            float[] fArr2 = at0.a;
                            return at0.a(vf6Var2, d5);
                        case 1:
                            float[] fArr3 = at0.a;
                            return at0.c(vf6Var2, d5);
                        case 2:
                            double d6 = vf6Var2.b;
                            return d5 >= vf6Var2.e ? Math.pow((d6 * d5) + vf6Var2.c, vf6Var2.a) : vf6Var2.d * d5;
                        case 3:
                            double d7 = vf6Var2.b;
                            double d8 = vf6Var2.c;
                            double d9 = vf6Var2.d;
                            return d5 >= vf6Var2.e ? Math.pow((d7 * d5) + d8, vf6Var2.a) + vf6Var2.f : (d9 * d5) + vf6Var2.g;
                        case 4:
                            float[] fArr4 = at0.a;
                            return at0.b(vf6Var2, d5);
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            float[] fArr5 = at0.a;
                            return at0.d(vf6Var2, d5);
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            double d10 = vf6Var2.b;
                            double d11 = vf6Var2.c;
                            double d12 = vf6Var2.d;
                            return d5 >= vf6Var2.e * d12 ? (Math.pow(d5, 1.0d / vf6Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = vf6Var2.b;
                            double d14 = vf6Var2.c;
                            double d15 = vf6Var2.d;
                            return d5 >= vf6Var2.e * d15 ? (Math.pow(d5 - vf6Var2.f, 1.0d / vf6Var2.a) - d14) / d13 : (d5 - vf6Var2.g) / d15;
                    }
                }
            };
        } else {
            d = -3.0d;
            if (d2 == -2.0d) {
                final byte b4 = 5;
                zj1Var = new zj1() { // from class: com.aibrowser.runtime.y65
                    @Override // com.aibrowser.runtime.zj1
                    public final double b(double d5) {
                        byte b5 = b4;
                        vf6 vf6Var2 = vf6Var;
                        switch (b5) {
                            case 0:
                                float[] fArr2 = at0.a;
                                return at0.a(vf6Var2, d5);
                            case 1:
                                float[] fArr3 = at0.a;
                                return at0.c(vf6Var2, d5);
                            case 2:
                                double d6 = vf6Var2.b;
                                return d5 >= vf6Var2.e ? Math.pow((d6 * d5) + vf6Var2.c, vf6Var2.a) : vf6Var2.d * d5;
                            case 3:
                                double d7 = vf6Var2.b;
                                double d8 = vf6Var2.c;
                                double d9 = vf6Var2.d;
                                return d5 >= vf6Var2.e ? Math.pow((d7 * d5) + d8, vf6Var2.a) + vf6Var2.f : (d9 * d5) + vf6Var2.g;
                            case 4:
                                float[] fArr4 = at0.a;
                                return at0.b(vf6Var2, d5);
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                float[] fArr5 = at0.a;
                                return at0.d(vf6Var2, d5);
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                double d10 = vf6Var2.b;
                                double d11 = vf6Var2.c;
                                double d12 = vf6Var2.d;
                                return d5 >= vf6Var2.e * d12 ? (Math.pow(d5, 1.0d / vf6Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = vf6Var2.b;
                                double d14 = vf6Var2.c;
                                double d15 = vf6Var2.d;
                                return d5 >= vf6Var2.e * d15 ? (Math.pow(d5 - vf6Var2.f, 1.0d / vf6Var2.a) - d14) / d13 : (d5 - vf6Var2.g) / d15;
                        }
                    }
                };
            } else if (d4 == 0.0d && d3 == 0.0d) {
                final byte b5 = 6;
                zj1Var = new zj1() { // from class: com.aibrowser.runtime.y65
                    @Override // com.aibrowser.runtime.zj1
                    public final double b(double d5) {
                        byte b6 = b5;
                        vf6 vf6Var2 = vf6Var;
                        switch (b6) {
                            case 0:
                                float[] fArr2 = at0.a;
                                return at0.a(vf6Var2, d5);
                            case 1:
                                float[] fArr3 = at0.a;
                                return at0.c(vf6Var2, d5);
                            case 2:
                                double d6 = vf6Var2.b;
                                return d5 >= vf6Var2.e ? Math.pow((d6 * d5) + vf6Var2.c, vf6Var2.a) : vf6Var2.d * d5;
                            case 3:
                                double d7 = vf6Var2.b;
                                double d8 = vf6Var2.c;
                                double d9 = vf6Var2.d;
                                return d5 >= vf6Var2.e ? Math.pow((d7 * d5) + d8, vf6Var2.a) + vf6Var2.f : (d9 * d5) + vf6Var2.g;
                            case 4:
                                float[] fArr4 = at0.a;
                                return at0.b(vf6Var2, d5);
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                float[] fArr5 = at0.a;
                                return at0.d(vf6Var2, d5);
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                double d10 = vf6Var2.b;
                                double d11 = vf6Var2.c;
                                double d12 = vf6Var2.d;
                                return d5 >= vf6Var2.e * d12 ? (Math.pow(d5, 1.0d / vf6Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = vf6Var2.b;
                                double d14 = vf6Var2.c;
                                double d15 = vf6Var2.d;
                                return d5 >= vf6Var2.e * d15 ? (Math.pow(d5 - vf6Var2.f, 1.0d / vf6Var2.a) - d14) / d13 : (d5 - vf6Var2.g) / d15;
                        }
                    }
                };
            } else {
                final byte b6 = 7;
                zj1Var = new zj1() { // from class: com.aibrowser.runtime.y65
                    @Override // com.aibrowser.runtime.zj1
                    public final double b(double d5) {
                        byte b7 = b6;
                        vf6 vf6Var2 = vf6Var;
                        switch (b7) {
                            case 0:
                                float[] fArr2 = at0.a;
                                return at0.a(vf6Var2, d5);
                            case 1:
                                float[] fArr3 = at0.a;
                                return at0.c(vf6Var2, d5);
                            case 2:
                                double d6 = vf6Var2.b;
                                return d5 >= vf6Var2.e ? Math.pow((d6 * d5) + vf6Var2.c, vf6Var2.a) : vf6Var2.d * d5;
                            case 3:
                                double d7 = vf6Var2.b;
                                double d8 = vf6Var2.c;
                                double d9 = vf6Var2.d;
                                return d5 >= vf6Var2.e ? Math.pow((d7 * d5) + d8, vf6Var2.a) + vf6Var2.f : (d9 * d5) + vf6Var2.g;
                            case 4:
                                float[] fArr4 = at0.a;
                                return at0.b(vf6Var2, d5);
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                float[] fArr5 = at0.a;
                                return at0.d(vf6Var2, d5);
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                double d10 = vf6Var2.b;
                                double d11 = vf6Var2.c;
                                double d12 = vf6Var2.d;
                                return d5 >= vf6Var2.e * d12 ? (Math.pow(d5, 1.0d / vf6Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = vf6Var2.b;
                                double d14 = vf6Var2.c;
                                double d15 = vf6Var2.d;
                                return d5 >= vf6Var2.e * d15 ? (Math.pow(d5 - vf6Var2.f, 1.0d / vf6Var2.a) - d14) / d13 : (d5 - vf6Var2.g) / d15;
                        }
                    }
                };
            }
        }
        if (d2 == d) {
            zj1Var2 = new zj1() { // from class: com.aibrowser.runtime.y65
                @Override // com.aibrowser.runtime.zj1
                public final double b(double d5) {
                    byte b7 = b;
                    vf6 vf6Var2 = vf6Var;
                    switch (b7) {
                        case 0:
                            float[] fArr2 = at0.a;
                            return at0.a(vf6Var2, d5);
                        case 1:
                            float[] fArr3 = at0.a;
                            return at0.c(vf6Var2, d5);
                        case 2:
                            double d6 = vf6Var2.b;
                            return d5 >= vf6Var2.e ? Math.pow((d6 * d5) + vf6Var2.c, vf6Var2.a) : vf6Var2.d * d5;
                        case 3:
                            double d7 = vf6Var2.b;
                            double d8 = vf6Var2.c;
                            double d9 = vf6Var2.d;
                            return d5 >= vf6Var2.e ? Math.pow((d7 * d5) + d8, vf6Var2.a) + vf6Var2.f : (d9 * d5) + vf6Var2.g;
                        case 4:
                            float[] fArr4 = at0.a;
                            return at0.b(vf6Var2, d5);
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            float[] fArr5 = at0.a;
                            return at0.d(vf6Var2, d5);
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            double d10 = vf6Var2.b;
                            double d11 = vf6Var2.c;
                            double d12 = vf6Var2.d;
                            return d5 >= vf6Var2.e * d12 ? (Math.pow(d5, 1.0d / vf6Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = vf6Var2.b;
                            double d14 = vf6Var2.c;
                            double d15 = vf6Var2.d;
                            return d5 >= vf6Var2.e * d15 ? (Math.pow(d5 - vf6Var2.f, 1.0d / vf6Var2.a) - d14) / d13 : (d5 - vf6Var2.g) / d15;
                    }
                }
            };
        } else if (d2 == -2.0d) {
            zj1Var2 = new zj1() { // from class: com.aibrowser.runtime.y65
                @Override // com.aibrowser.runtime.zj1
                public final double b(double d5) {
                    byte b7 = b2;
                    vf6 vf6Var2 = vf6Var;
                    switch (b7) {
                        case 0:
                            float[] fArr2 = at0.a;
                            return at0.a(vf6Var2, d5);
                        case 1:
                            float[] fArr3 = at0.a;
                            return at0.c(vf6Var2, d5);
                        case 2:
                            double d6 = vf6Var2.b;
                            return d5 >= vf6Var2.e ? Math.pow((d6 * d5) + vf6Var2.c, vf6Var2.a) : vf6Var2.d * d5;
                        case 3:
                            double d7 = vf6Var2.b;
                            double d8 = vf6Var2.c;
                            double d9 = vf6Var2.d;
                            return d5 >= vf6Var2.e ? Math.pow((d7 * d5) + d8, vf6Var2.a) + vf6Var2.f : (d9 * d5) + vf6Var2.g;
                        case 4:
                            float[] fArr4 = at0.a;
                            return at0.b(vf6Var2, d5);
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            float[] fArr5 = at0.a;
                            return at0.d(vf6Var2, d5);
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            double d10 = vf6Var2.b;
                            double d11 = vf6Var2.c;
                            double d12 = vf6Var2.d;
                            return d5 >= vf6Var2.e * d12 ? (Math.pow(d5, 1.0d / vf6Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = vf6Var2.b;
                            double d14 = vf6Var2.c;
                            double d15 = vf6Var2.d;
                            return d5 >= vf6Var2.e * d15 ? (Math.pow(d5 - vf6Var2.f, 1.0d / vf6Var2.a) - d14) / d13 : (d5 - vf6Var2.g) / d15;
                    }
                }
            };
        } else if (d4 == 0.0d && d3 == 0.0d) {
            final byte b7 = 2;
            zj1Var2 = new zj1() { // from class: com.aibrowser.runtime.y65
                @Override // com.aibrowser.runtime.zj1
                public final double b(double d5) {
                    byte b8 = b7;
                    vf6 vf6Var2 = vf6Var;
                    switch (b8) {
                        case 0:
                            float[] fArr2 = at0.a;
                            return at0.a(vf6Var2, d5);
                        case 1:
                            float[] fArr3 = at0.a;
                            return at0.c(vf6Var2, d5);
                        case 2:
                            double d6 = vf6Var2.b;
                            return d5 >= vf6Var2.e ? Math.pow((d6 * d5) + vf6Var2.c, vf6Var2.a) : vf6Var2.d * d5;
                        case 3:
                            double d7 = vf6Var2.b;
                            double d8 = vf6Var2.c;
                            double d9 = vf6Var2.d;
                            return d5 >= vf6Var2.e ? Math.pow((d7 * d5) + d8, vf6Var2.a) + vf6Var2.f : (d9 * d5) + vf6Var2.g;
                        case 4:
                            float[] fArr4 = at0.a;
                            return at0.b(vf6Var2, d5);
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            float[] fArr5 = at0.a;
                            return at0.d(vf6Var2, d5);
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            double d10 = vf6Var2.b;
                            double d11 = vf6Var2.c;
                            double d12 = vf6Var2.d;
                            return d5 >= vf6Var2.e * d12 ? (Math.pow(d5, 1.0d / vf6Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = vf6Var2.b;
                            double d14 = vf6Var2.c;
                            double d15 = vf6Var2.d;
                            return d5 >= vf6Var2.e * d15 ? (Math.pow(d5 - vf6Var2.f, 1.0d / vf6Var2.a) - d14) / d13 : (d5 - vf6Var2.g) / d15;
                    }
                }
            };
        } else {
            final byte b8 = 3;
            zj1Var2 = new zj1() { // from class: com.aibrowser.runtime.y65
                @Override // com.aibrowser.runtime.zj1
                public final double b(double d5) {
                    byte b9 = b8;
                    vf6 vf6Var2 = vf6Var;
                    switch (b9) {
                        case 0:
                            float[] fArr2 = at0.a;
                            return at0.a(vf6Var2, d5);
                        case 1:
                            float[] fArr3 = at0.a;
                            return at0.c(vf6Var2, d5);
                        case 2:
                            double d6 = vf6Var2.b;
                            return d5 >= vf6Var2.e ? Math.pow((d6 * d5) + vf6Var2.c, vf6Var2.a) : vf6Var2.d * d5;
                        case 3:
                            double d7 = vf6Var2.b;
                            double d8 = vf6Var2.c;
                            double d9 = vf6Var2.d;
                            return d5 >= vf6Var2.e ? Math.pow((d7 * d5) + d8, vf6Var2.a) + vf6Var2.f : (d9 * d5) + vf6Var2.g;
                        case 4:
                            float[] fArr4 = at0.a;
                            return at0.b(vf6Var2, d5);
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                            float[] fArr5 = at0.a;
                            return at0.d(vf6Var2, d5);
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            double d10 = vf6Var2.b;
                            double d11 = vf6Var2.c;
                            double d12 = vf6Var2.d;
                            return d5 >= vf6Var2.e * d12 ? (Math.pow(d5, 1.0d / vf6Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = vf6Var2.b;
                            double d14 = vf6Var2.c;
                            double d15 = vf6Var2.d;
                            return d5 >= vf6Var2.e * d15 ? (Math.pow(d5 - vf6Var2.f, 1.0d / vf6Var2.a) - d14) / d13 : (d5 - vf6Var2.g) / d15;
                    }
                }
            };
        }
        this(str, fArr, xu6Var, null, zj1Var, zj1Var2, 0.0f, 1.0f, vf6Var, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a75(String str, float[] fArr, xu6 xu6Var, final double d, float f, float f2, int i) {
        zj1 zj1Var;
        zj1 zj1Var2 = r;
        if (d == 1.0d) {
            zj1Var = zj1Var2;
        } else {
            final byte b = 0;
            zj1Var = new zj1() { // from class: com.aibrowser.runtime.x65
                @Override // com.aibrowser.runtime.zj1
                public final double b(double d2) {
                    switch (b) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        if (d != 1.0d) {
            final byte b2 = 1;
            zj1Var2 = new zj1() { // from class: com.aibrowser.runtime.x65
                @Override // com.aibrowser.runtime.zj1
                public final double b(double d2) {
                    switch (b2) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        this(str, fArr, xu6Var, null, zj1Var, zj1Var2, f, f2, new vf6(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }
}
