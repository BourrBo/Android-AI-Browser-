package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import android.util.DisplayMetrics;
import java.util.Arrays;
import java.util.function.DoubleUnaryOperator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zk8 {
    /* JADX WARN: Code duplicated, block: B:62:0x012f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0133  */
    /* JADX WARN: Code duplicated, block: B:66:0x013b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0144  */
    /* JADX WARN: Code duplicated, block: B:69:0x0147  */
    /* JADX WARN: Code duplicated, block: B:70:0x014a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x014c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0158  */
    /* JADX WARN: Code duplicated, block: B:76:0x0179  */
    /* JADX WARN: Code duplicated, block: B:79:0x0189  */
    /* JADX WARN: Code duplicated, block: B:83:0x019c  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b7  */
    public static xf a(int i, int i2, int i3) {
        ColorSpace rgb;
        String str;
        float[] fArrA;
        ColorSpace.Rgb.TransferParameters transferParameters;
        float[] fArr;
        final byte b;
        ColorSpace.Rgb rgb2;
        ColorSpace colorSpace;
        ColorSpace colorSpace2;
        ColorSpace colorSpace3;
        a75 a75Var = at0.e;
        y68.d(i3);
        Bitmap.Config configD = y68.d(i3);
        if (qp2.o(a75Var, a75Var)) {
            rgb = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (qp2.o(a75Var, at0.q)) {
            rgb = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (qp2.o(a75Var, at0.r)) {
            rgb = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (qp2.o(a75Var, at0.o)) {
            rgb = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (qp2.o(a75Var, at0.j)) {
            rgb = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (qp2.o(a75Var, at0.i)) {
            rgb = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (qp2.o(a75Var, at0.t)) {
            rgb = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (qp2.o(a75Var, at0.s)) {
            rgb = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (qp2.o(a75Var, at0.k)) {
            rgb = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (qp2.o(a75Var, at0.l)) {
            rgb = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (qp2.o(a75Var, at0.g)) {
            rgb = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (qp2.o(a75Var, at0.h)) {
            rgb = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (qp2.o(a75Var, at0.f)) {
            rgb = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (qp2.o(a75Var, at0.m)) {
            rgb = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (qp2.o(a75Var, at0.p)) {
            rgb = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else {
            if (!qp2.o(a75Var, at0.n)) {
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 34) {
                    if (qp2.o(a75Var, at0.v)) {
                        colorSpace3 = ColorSpace.get(ColorSpace.Named.BT2020_HLG);
                    } else {
                        colorSpace3 = qp2.o(a75Var, at0.w) ? ColorSpace.get(ColorSpace.Named.BT2020_PQ) : null;
                    }
                    if (colorSpace3 != null) {
                        colorSpace = colorSpace3;
                    } else if (i4 < 36) {
                        if (qp2.o(a75Var, at0.x)) {
                            colorSpace2 = ColorSpace.get(ColorSpace.Named.OK_LAB);
                        } else {
                            colorSpace2 = null;
                        }
                        if (colorSpace2 != null) {
                            colorSpace = colorSpace2;
                        } else if (a75Var != null) {
                            str = a75Var.a;
                            fArrA = a75Var.d.a();
                            vf6 vf6Var = a75Var.g;
                            if (vf6Var != null) {
                            }
                            fArr = a75Var.i;
                            b = 0;
                            if (transferParameters != null) {
                                rgb2 = new ColorSpace.Rgb(str, a75Var.h, fArrA, transferParameters);
                                if (!Float.isNaN(fArr[0])) {
                                    rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                                }
                            } else {
                                float[] fArr2 = a75Var.h;
                                final z65 z65Var = a75Var.l;
                                DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: com.aibrowser.runtime.ys0
                                    @Override // java.util.function.DoubleUnaryOperator
                                    public final double applyAsDouble(double d) {
                                        byte b2 = b;
                                        k82 k82Var = z65Var;
                                        switch (b2) {
                                            case 0:
                                                break;
                                        }
                                        return ((Number) k82Var.A(Double.valueOf(d))).doubleValue();
                                    }
                                };
                                final z65 z65Var2 = a75Var.o;
                                final byte b2 = 1;
                                rgb2 = new ColorSpace.Rgb(str, fArr2, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: com.aibrowser.runtime.ys0
                                    @Override // java.util.function.DoubleUnaryOperator
                                    public final double applyAsDouble(double d) {
                                        byte b3 = b2;
                                        k82 k82Var = z65Var2;
                                        switch (b3) {
                                            case 0:
                                                break;
                                        }
                                        return ((Number) k82Var.A(Double.valueOf(d))).doubleValue();
                                    }
                                }, a75Var.e, a75Var.f);
                            }
                            colorSpace = rgb2;
                        } else {
                            rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                        }
                    } else if (a75Var != null) {
                        str = a75Var.a;
                        fArrA = a75Var.d.a();
                        vf6 vf6Var2 = a75Var.g;
                        if (vf6Var2 != null) {
                        }
                        fArr = a75Var.i;
                        b = 0;
                        if (transferParameters != null) {
                            rgb2 = new ColorSpace.Rgb(str, a75Var.h, fArrA, transferParameters);
                            if (!Float.isNaN(fArr[0])) {
                                rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                            }
                        } else {
                            float[] fArr3 = a75Var.h;
                            final k82 z65Var3 = a75Var.l;
                            DoubleUnaryOperator doubleUnaryOperator2 = new DoubleUnaryOperator() { // from class: com.aibrowser.runtime.ys0
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d) {
                                    byte b3 = b;
                                    k82 k82Var = z65Var3;
                                    switch (b3) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) k82Var.A(Double.valueOf(d))).doubleValue();
                                }
                            };
                            final k82 z65Var4 = a75Var.o;
                            final byte b3 = 1;
                            rgb2 = new ColorSpace.Rgb(str, fArr3, fArrA, doubleUnaryOperator2, new DoubleUnaryOperator() { // from class: com.aibrowser.runtime.ys0
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d) {
                                    byte b4 = b3;
                                    k82 k82Var = z65Var4;
                                    switch (b4) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) k82Var.A(Double.valueOf(d))).doubleValue();
                                }
                            }, a75Var.e, a75Var.f);
                        }
                        colorSpace = rgb2;
                    } else {
                        rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                    }
                } else if (i4 < 36) {
                    if (qp2.o(a75Var, at0.x)) {
                        colorSpace2 = ColorSpace.get(ColorSpace.Named.OK_LAB);
                    } else {
                        colorSpace2 = null;
                    }
                    if (colorSpace2 != null) {
                        colorSpace = colorSpace2;
                    } else if (a75Var != null) {
                        str = a75Var.a;
                        fArrA = a75Var.d.a();
                        vf6 vf6Var3 = a75Var.g;
                        if (vf6Var3 != null) {
                        }
                        fArr = a75Var.i;
                        b = 0;
                        if (transferParameters != null) {
                            rgb2 = new ColorSpace.Rgb(str, a75Var.h, fArrA, transferParameters);
                            if (!Float.isNaN(fArr[0])) {
                                rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                            }
                        } else {
                            float[] fArr4 = a75Var.h;
                            final k82 z65Var5 = a75Var.l;
                            DoubleUnaryOperator doubleUnaryOperator3 = new DoubleUnaryOperator() { // from class: com.aibrowser.runtime.ys0
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d) {
                                    byte b4 = b;
                                    k82 k82Var = z65Var5;
                                    switch (b4) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) k82Var.A(Double.valueOf(d))).doubleValue();
                                }
                            };
                            final k82 z65Var6 = a75Var.o;
                            final byte b4 = 1;
                            rgb2 = new ColorSpace.Rgb(str, fArr4, fArrA, doubleUnaryOperator3, new DoubleUnaryOperator() { // from class: com.aibrowser.runtime.ys0
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d) {
                                    byte b5 = b4;
                                    k82 k82Var = z65Var6;
                                    switch (b5) {
                                        case 0:
                                            break;
                                    }
                                    return ((Number) k82Var.A(Double.valueOf(d))).doubleValue();
                                }
                            }, a75Var.e, a75Var.f);
                        }
                        colorSpace = rgb2;
                    } else {
                        rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                    }
                } else if (a75Var != null) {
                    str = a75Var.a;
                    fArrA = a75Var.d.a();
                    vf6 vf6Var4 = a75Var.g;
                    transferParameters = vf6Var4 != null ? new ColorSpace.Rgb.TransferParameters(vf6Var4.b, vf6Var4.c, vf6Var4.d, vf6Var4.e, vf6Var4.f, vf6Var4.g, vf6Var4.a) : null;
                    fArr = a75Var.i;
                    b = 0;
                    if (transferParameters != null) {
                        rgb2 = new ColorSpace.Rgb(str, a75Var.h, fArrA, transferParameters);
                        if (!Float.isNaN(fArr[0]) && !Arrays.equals(rgb2.getTransform(), fArr)) {
                            rgb = new ColorSpace.Rgb(str, fArr, transferParameters);
                        }
                    } else {
                        float[] fArr5 = a75Var.h;
                        final k82 z65Var7 = a75Var.l;
                        DoubleUnaryOperator doubleUnaryOperator4 = new DoubleUnaryOperator() { // from class: com.aibrowser.runtime.ys0
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d) {
                                byte b5 = b;
                                k82 k82Var = z65Var7;
                                switch (b5) {
                                    case 0:
                                        break;
                                }
                                return ((Number) k82Var.A(Double.valueOf(d))).doubleValue();
                            }
                        };
                        final k82 z65Var8 = a75Var.o;
                        final byte b5 = 1;
                        rgb2 = new ColorSpace.Rgb(str, fArr5, fArrA, doubleUnaryOperator4, new DoubleUnaryOperator() { // from class: com.aibrowser.runtime.ys0
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d) {
                                byte b6 = b5;
                                k82 k82Var = z65Var8;
                                switch (b6) {
                                    case 0:
                                        break;
                                }
                                return ((Number) k82Var.A(Double.valueOf(d))).doubleValue();
                            }
                        }, a75Var.e, a75Var.f);
                    }
                    colorSpace = rgb2;
                } else {
                    rgb = ColorSpace.get(ColorSpace.Named.SRGB);
                }
                return new xf(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configD, true, colorSpace));
            }
            rgb = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        colorSpace = rgb;
        return new xf(Bitmap.createBitmap((DisplayMetrics) null, i, i2, configD, true, colorSpace));
    }
}
