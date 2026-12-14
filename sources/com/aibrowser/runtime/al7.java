package com.aibrowser.runtime;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class al7 {
    public static final mv0 a = new mv0(-1131826196, false, new gk((byte) 15));

    public static final void a(gh ghVar, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = d5;
        double d11 = (d7 / 180.0d) * 3.141592653589793d;
        double dCos = Math.cos(d11);
        double dSin = Math.sin(d11);
        double d12 = ((d2 * dSin) + (d * dCos)) / d10;
        double d13 = ((d2 * dCos) + ((-d) * dSin)) / d6;
        double d14 = ((d4 * dSin) + (d3 * dCos)) / d10;
        double d15 = ((d4 * dCos) + ((-d3) * dSin)) / d6;
        double d16 = d12 - d14;
        double d17 = d13 - d15;
        double d18 = (d12 + d14) / 2.0d;
        double d19 = (d13 + d15) / 2.0d;
        double d20 = (d17 * d17) + (d16 * d16);
        if (d20 == 0.0d) {
            return;
        }
        double d21 = (1.0d / d20) - 0.25d;
        if (d21 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d20) / 1.99999d);
            a(ghVar, d, d2, d3, d4, d10 * dSqrt, d6 * dSqrt, d7, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d21);
        double d22 = d16 * dSqrt2;
        double d23 = dSqrt2 * d17;
        if (z == z2) {
            d8 = d18 - d23;
            d9 = d19 + d22;
        } else {
            d8 = d18 + d23;
            d9 = d19 - d22;
        }
        double dAtan2 = Math.atan2(d13 - d9, d12 - d8);
        double dAtan3 = Math.atan2(d15 - d9, d14 - d8) - dAtan2;
        if (z2 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d24 = d8 * d10;
        double d25 = d9 * d6;
        double d26 = (d24 * dCos) - (d25 * dSin);
        double d27 = (d25 * dCos) + (d24 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(d11);
        double dSin2 = Math.sin(d11);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d28 = -d10;
        double d29 = d28 * dCos2;
        double d30 = d6 * dSin2;
        double d31 = (d29 * dSin3) - (d30 * dCos3);
        double d32 = d28 * dSin2;
        double d33 = d6 * dCos2;
        double d34 = (dCos3 * d33) + (dSin3 * d32);
        double d35 = dAtan3 / ((double) iCeil);
        double d36 = dAtan2;
        double d37 = d31;
        int i = 0;
        double d38 = d34;
        double d39 = d2;
        while (i < iCeil) {
            double d40 = d36 + d35;
            double dSin4 = Math.sin(d40);
            double dCos4 = Math.cos(d40);
            int i2 = iCeil;
            double d41 = (((d10 * dCos2) * dCos4) + d26) - (d30 * dSin4);
            double d42 = (d33 * dSin4) + (d10 * dSin2 * dCos4) + d27;
            double d43 = (d29 * dSin4) - (d30 * dCos4);
            double d44 = (dCos4 * d33) + (dSin4 * d32);
            double d45 = d40 - d36;
            double dTan = Math.tan(d45 / 2.0d);
            double dSqrt3 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d45)) / 3.0d;
            ghVar.a.cubicTo((float) ((d37 * dSqrt3) + d), (float) ((d38 * dSqrt3) + d39), (float) (d41 - (dSqrt3 * d43)), (float) (d42 - (dSqrt3 * d44)), (float) d41, (float) d42);
            d35 = d35;
            dSin2 = dSin2;
            d26 = d26;
            d = d41;
            i++;
            d32 = d32;
            d36 = d40;
            d38 = d44;
            d37 = d43;
            iCeil = i2;
            d39 = d42;
            d10 = d5;
        }
    }

    public static final void b(List list, gh ghVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        List list2 = list;
        Path path = ghVar.a;
        Path.FillType fillType = path.getFillType();
        Path.FillType fillType2 = Path.FillType.EVEN_ODD;
        boolean z = fillType == fillType2;
        ghVar.h();
        if (!z) {
            fillType2 = Path.FillType.WINDING;
        }
        path.setFillType(fillType2);
        lk4 lk4Var = list2.isEmpty() ? tj4.c : (lk4) list2.get(0);
        int size = list2.size();
        float f11 = 0.0f;
        int i = 0;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        while (i < size) {
            lk4 lk4Var2 = (lk4) list2.get(i);
            if (lk4Var2 instanceof tj4) {
                path.close();
                path = path;
                size = size;
                f11 = f11;
                i = i;
                lk4Var2 = lk4Var2;
                f12 = f16;
                f14 = f12;
                f13 = f17;
                f15 = f13;
            } else {
                if (lk4Var2 instanceof fk4) {
                    fk4 fk4Var = (fk4) lk4Var2;
                    float f18 = fk4Var.c;
                    f14 += f18;
                    float f19 = fk4Var.d;
                    f15 += f19;
                    path.rMoveTo(f18, f19);
                    path = path;
                    f16 = f14;
                    f17 = f15;
                } else if (lk4Var2 instanceof xj4) {
                    xj4 xj4Var = (xj4) lk4Var2;
                    float f20 = xj4Var.c;
                    float f21 = xj4Var.d;
                    path.moveTo(f20, f21);
                    f15 = f21;
                    f17 = f15;
                    f14 = f20;
                    f16 = f14;
                } else if (lk4Var2 instanceof ek4) {
                    ek4 ek4Var = (ek4) lk4Var2;
                    float f22 = ek4Var.d;
                    float f23 = ek4Var.c;
                    path.rLineTo(f23, f22);
                    f14 += f23;
                    f15 += f22;
                } else if (lk4Var2 instanceof wj4) {
                    wj4 wj4Var = (wj4) lk4Var2;
                    float f24 = wj4Var.d;
                    float f25 = wj4Var.c;
                    path.lineTo(f25, f24);
                    f14 = f25;
                    f15 = f24;
                } else if (lk4Var2 instanceof dk4) {
                    float f26 = ((dk4) lk4Var2).c;
                    path.rLineTo(f26, f11);
                    f14 += f26;
                } else if (lk4Var2 instanceof vj4) {
                    float f27 = ((vj4) lk4Var2).c;
                    path.lineTo(f27, f15);
                    f14 = f27;
                } else if (lk4Var2 instanceof jk4) {
                    float f28 = ((jk4) lk4Var2).c;
                    path.rLineTo(f11, f28);
                    f15 += f28;
                } else if (lk4Var2 instanceof kk4) {
                    float f29 = ((kk4) lk4Var2).c;
                    path.lineTo(f14, f29);
                    f15 = f29;
                } else {
                    if (lk4Var2 instanceof ck4) {
                        ck4 ck4Var = (ck4) lk4Var2;
                        path.rCubicTo(ck4Var.c, ck4Var.d, ck4Var.e, ck4Var.f, ck4Var.g, ck4Var.h);
                        f3 = ck4Var.e + f14;
                        f4 = ck4Var.f + f15;
                        f14 += ck4Var.g;
                        f10 = ck4Var.h;
                    } else {
                        if (lk4Var2 instanceof uj4) {
                            uj4 uj4Var = (uj4) lk4Var2;
                            path.cubicTo(uj4Var.c, uj4Var.d, uj4Var.e, uj4Var.f, uj4Var.g, uj4Var.h);
                            f3 = uj4Var.e;
                            f5 = uj4Var.f;
                            f6 = uj4Var.g;
                            f7 = uj4Var.h;
                        } else if (lk4Var2 instanceof hk4) {
                            if (lk4Var.a) {
                                f8 = f14 - f12;
                                f9 = f15 - f13;
                            } else {
                                f8 = f11;
                                f9 = f8;
                            }
                            hk4 hk4Var = (hk4) lk4Var2;
                            path.rCubicTo(f8, f9, hk4Var.c, hk4Var.d, hk4Var.e, hk4Var.f);
                            f3 = hk4Var.c + f14;
                            f4 = hk4Var.d + f15;
                            f14 += hk4Var.e;
                            f10 = hk4Var.f;
                        } else if (lk4Var2 instanceof zj4) {
                            if (lk4Var.a) {
                                f14 = (f14 * 2.0f) - f12;
                                f15 = (2.0f * f15) - f13;
                            }
                            zj4 zj4Var = (zj4) lk4Var2;
                            path.cubicTo(f14, f15, zj4Var.c, zj4Var.d, zj4Var.e, zj4Var.f);
                            f3 = zj4Var.c;
                            f5 = zj4Var.d;
                            f6 = zj4Var.e;
                            f7 = zj4Var.f;
                        } else if (lk4Var2 instanceof gk4) {
                            gk4 gk4Var = (gk4) lk4Var2;
                            float f30 = gk4Var.f;
                            float f31 = gk4Var.e;
                            float f32 = gk4Var.d;
                            float f33 = gk4Var.c;
                            path.rQuadTo(f33, f32, f31, f30);
                            float f34 = f33 + f14;
                            float f35 = f32 + f15;
                            f14 += f31;
                            f15 += f30;
                            f12 = f34;
                            f13 = f35;
                        } else if (lk4Var2 instanceof yj4) {
                            yj4 yj4Var = (yj4) lk4Var2;
                            float f36 = yj4Var.f;
                            float f37 = yj4Var.e;
                            float f38 = yj4Var.d;
                            f3 = yj4Var.c;
                            path.quadTo(f3, f38, f37, f36);
                            f15 = f36;
                            f14 = f37;
                            f13 = f38;
                            f12 = f3;
                        } else if (lk4Var2 instanceof ik4) {
                            if (lk4Var.b) {
                                f = f14 - f12;
                                f2 = f15 - f13;
                            } else {
                                f = f11;
                                f2 = f;
                            }
                            ik4 ik4Var = (ik4) lk4Var2;
                            float f39 = ik4Var.d;
                            float f40 = ik4Var.c;
                            path.rQuadTo(f, f2, f40, f39);
                            f3 = f + f14;
                            f4 = f2 + f15;
                            f14 += f40;
                            f15 += f39;
                            f13 = f4;
                            f12 = f3;
                        } else if (lk4Var2 instanceof ak4) {
                            if (lk4Var.b) {
                                f14 = (f14 * 2.0f) - f12;
                                f15 = (2.0f * f15) - f13;
                            }
                            ak4 ak4Var = (ak4) lk4Var2;
                            float f41 = ak4Var.d;
                            float f42 = ak4Var.c;
                            path.quadTo(f14, f15, f42, f41);
                            path = path;
                            size = size;
                            f11 = f11;
                            i = i;
                            f13 = f15;
                            lk4Var2 = lk4Var2;
                            f15 = f41;
                            f12 = f14;
                            f14 = f42;
                        } else if (lk4Var2 instanceof bk4) {
                            bk4 bk4Var = (bk4) lk4Var2;
                            float f43 = bk4Var.h + f14;
                            float f44 = bk4Var.i + f15;
                            size = size;
                            f11 = 0.0f;
                            path = path;
                            i = i;
                            a(ghVar, f14, f15, f43, f44, bk4Var.c, bk4Var.d, bk4Var.e, bk4Var.f, bk4Var.g);
                            f12 = f43;
                            f14 = f12;
                            f13 = f44;
                            f15 = f13;
                            lk4Var2 = lk4Var2;
                        } else {
                            path = path;
                            size = size;
                            f11 = f11;
                            i = i;
                            if (!(lk4Var2 instanceof sj4)) {
                                bv1.p();
                                return;
                            }
                            sj4 sj4Var = (sj4) lk4Var2;
                            float f45 = sj4Var.i;
                            float f46 = sj4Var.h;
                            lk4Var2 = lk4Var2;
                            a(ghVar, f14, f15, f46, f45, sj4Var.c, sj4Var.d, sj4Var.e, sj4Var.f, sj4Var.g);
                            f13 = f45;
                            f15 = f13;
                            f12 = f46;
                            f14 = f12;
                        }
                        path = path;
                        f14 = f6;
                        f15 = f7;
                        f13 = f5;
                        f12 = f3;
                    }
                    f15 += f10;
                    f13 = f4;
                    f12 = f3;
                }
                lk4Var2 = lk4Var2;
            }
            i++;
            list2 = list;
            size = size;
            path = path;
            lk4Var = lk4Var2;
            f11 = f11;
        }
    }
}
