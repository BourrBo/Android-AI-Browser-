package com.aibrowser.runtime;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import java.io.EOFException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bd4 extends ad4 {
    public final /* synthetic */ byte t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bd4(vh0 vh0Var, byte b) {
        super(vh0Var, (byte) 0);
        this.t = b;
    }

    @Override // com.aibrowser.runtime.ad4, com.aibrowser.runtime.xc4
    public final RectF c(g6 g6Var, sl3 sl3Var) {
        switch (this.t) {
            case 0:
                return i(g6Var, sl3Var, 12);
            default:
                return i(g6Var, sl3Var, 16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v7 */
    /* JADX WARN: Type inference failed for: r24v8 */
    /* JADX WARN: Type inference failed for: r24v9 */
    public final RectF i(g6 g6Var, sl3 sl3Var, int i) throws Throwable {
        RectF rectF;
        char c;
        ?? r24;
        List list;
        zm3 zm3Var;
        boolean z;
        boolean z2;
        int i2;
        char c2;
        byte bC;
        PointF[] pointFArr;
        float[][] fArrC;
        this = this;
        vh0 vh0Var = this.k;
        char c3 = 2;
        if (vh0Var instanceof ki0) {
            uc4 uc4VarE = this.e(0);
            uc4 uc4VarE2 = this.e(1);
            if (Float.compare(uc4VarE.d(), uc4VarE.c()) == 0 || Float.compare(uc4VarE2.d(), uc4VarE2.c()) == 0) {
                rectF = null;
                c = 2;
                r24 = 0;
                list = Collections.EMPTY_LIST;
            } else {
                int iR0 = vh0Var.r0(ci0.X, null, -1);
                int iF = this.f();
                uc4[] uc4VarArr = new uc4[iF];
                for (int i3 = 0; i3 < iF; i3++) {
                    uc4 uc4VarE3 = this.e(i3 + 2);
                    uc4VarArr[i3] = uc4VarE3;
                    if (uc4VarE3 == null) {
                        lw.u("Range missing in shading /Decode entry");
                        return null;
                    }
                }
                ArrayList arrayList = new ArrayList();
                boolean z3 = true;
                long jPow = ((long) Math.pow(2.0d, this.d())) - 1;
                boolean z4 = false;
                String str = "PdfBox-Android";
                long jPow2 = ((long) Math.pow(2.0d, this.S())) - 1;
                zm3 zm3Var2 = new zm3(((ki0) vh0Var).F0(o91.b));
                try {
                    PointF[] pointFArr2 = new PointF[4];
                    float[][] fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 2, iF);
                    try {
                        try {
                            byte bC2 = (byte) (zm3Var2.c(iR0) & 3);
                            boolean z5 = false;
                            while (true) {
                                if (z5) {
                                    zm3Var2 = zm3Var2;
                                    c = c3;
                                    arrayList = arrayList;
                                    z = z4;
                                    rectF = null;
                                    break;
                                }
                                int i4 = iR0;
                                if (bC2 == 0) {
                                    z2 = z3;
                                    z4 = z4;
                                    zm3Var2 = zm3Var2;
                                    rectF = null;
                                } else {
                                    boolean z6 = z4;
                                    z4 = z6 ? 1 : 0;
                                    zm3Var2 = zm3Var2;
                                    rectF = null;
                                    z2 = z6;
                                }
                                arrayList = arrayList;
                                long j = jPow2;
                                jPow = jPow;
                                try {
                                    q11 q11VarK = this.k(zm3Var2, z2, pointFArr2, fArr, jPow, j, uc4VarE, uc4VarE2, uc4VarArr, sl3Var, g6Var, i);
                                    if (q11VarK == null) {
                                        c = 2;
                                        z = z4;
                                        break;
                                    }
                                    arrayList.add(q11VarK);
                                    i2 = i4;
                                    try {
                                        bC = (byte) (zm3Var2.c(i2) & 3);
                                        if (bC != 0) {
                                            if (bC != 1) {
                                                c2 = 2;
                                                if (bC == 2) {
                                                    str = str;
                                                    PointF[] pointFArrF = q11VarK.f();
                                                    fArrC = q11VarK.e();
                                                    pointFArr = pointFArrF;
                                                } else if (bC != 3) {
                                                    try {
                                                        str = str;
                                                        try {
                                                            Log.w(str, "bad flag: " + ((int) bC));
                                                        } catch (EOFException unused) {
                                                            pointFArr2 = pointFArr2;
                                                            iR0 = i2;
                                                            str = str;
                                                            z3 = true;
                                                            z5 = true;
                                                            fArr = fArr;
                                                            c3 = c2;
                                                            bC2 = bC;
                                                            jPow2 = j;
                                                        }
                                                    } catch (EOFException unused2) {
                                                        str = str;
                                                    }
                                                } else {
                                                    str = str;
                                                    PointF[] pointFArrH = q11VarK.h();
                                                    fArrC = q11VarK.g();
                                                    pointFArr = pointFArrH;
                                                }
                                            } else {
                                                str = str;
                                                c2 = 2;
                                                PointF[] pointFArrD = q11VarK.d();
                                                fArrC = q11VarK.c();
                                                pointFArr = pointFArrD;
                                            }
                                            pointFArr2 = pointFArr;
                                            c3 = c2;
                                            str = str;
                                            z3 = true;
                                            float[][] fArr2 = fArrC;
                                            iR0 = i2;
                                            fArr = fArr2;
                                            bC2 = bC;
                                            jPow2 = j;
                                        } else {
                                            str = str;
                                            c2 = 2;
                                        }
                                        fArrC = fArr;
                                        pointFArr = pointFArr2;
                                        pointFArr2 = pointFArr;
                                        c3 = c2;
                                        str = str;
                                        z3 = true;
                                        float[][] fArr3 = fArrC;
                                        iR0 = i2;
                                        fArr = fArr3;
                                        bC2 = bC;
                                        jPow2 = j;
                                    } catch (EOFException unused3) {
                                        c2 = 2;
                                        bC = bC2;
                                    }
                                } catch (EOFException unused4) {
                                    i2 = i4;
                                }
                                c2 = 2;
                                bC = bC2;
                                pointFArr2 = pointFArr2;
                                iR0 = i2;
                                str = str;
                                z3 = true;
                                z5 = true;
                                fArr = fArr;
                                c3 = c2;
                                bC2 = bC;
                                jPow2 = j;
                            }
                        } catch (EOFException e) {
                            zm3Var2 = zm3Var2;
                            c = 2;
                            arrayList = arrayList;
                            z = false;
                            rectF = null;
                            Log.e(str, e.getMessage(), e);
                        }
                        zm3Var2.close();
                        list = arrayList;
                        r24 = z;
                    } catch (Throwable th) {
                        th = th;
                        zm3Var = pointFArr2;
                        zm3Var.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    zm3Var = zm3Var2;
                }
            }
        } else {
            list = Collections.EMPTY_LIST;
            rectF = null;
            c = 2;
            r24 = 0;
        }
        Iterator it = list.iterator();
        RectF rectF2 = rectF;
        while (it.hasNext()) {
            for (vp5 vp5Var : ((q11) it.next()).d) {
                if (rectF2 == null) {
                    PointF pointF = vp5Var.a[r24];
                    rectF2 = new RectF(pointF.x, pointF.y, 0.0f, 0.0f);
                }
                PointF[] pointFArr3 = vp5Var.a;
                PointF pointF2 = pointFArr3[r24];
                rectF2.union(pointF2.x, pointF2.y);
                PointF pointF3 = pointFArr3[1];
                rectF2.union(pointF3.x, pointF3.y);
                PointF pointF4 = pointFArr3[c];
                rectF2.union(pointF4.x, pointF4.y);
            }
        }
        return rectF2;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x03ee  */
    public final q11 k(zm3 zm3Var, boolean z, PointF[] pointFArr, float[][] fArr, long j, long j2, uc4 uc4Var, uc4 uc4Var2, uc4[] uc4VarArr, sl3 sl3Var, g6 g6Var, int i) {
        int i2;
        int i3;
        q11 q11Var;
        int i4;
        char c;
        char c2;
        int iF = f();
        byte b = 0;
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 4, iF);
        PointF[] pointFArr2 = new PointF[i];
        if (z) {
            i3 = 0;
            i2 = 0;
        } else {
            pointFArr2[0] = pointFArr[0];
            pointFArr2[1] = pointFArr[1];
            pointFArr2[2] = pointFArr[2];
            pointFArr2[3] = pointFArr[3];
            for (int i5 = 0; i5 < iF; i5++) {
                fArr2[0][i5] = fArr[0][i5];
                fArr2[1][i5] = fArr[1][i5];
            }
            i2 = 2;
            i3 = 4;
        }
        while (i3 < i) {
            try {
                byte b2 = b;
                int i6 = i3;
                PointF pointFQ = sl3Var.q(ad4.g(zm3Var.c(d()), uc4Var.d(), uc4Var.c(), j), ad4.g(zm3Var.c(d()), uc4Var2.d(), uc4Var2.c(), j));
                g6Var.h(pointFQ, pointFQ);
                pointFArr2[i6] = pointFQ;
                i3 = i6 + 1;
                b = b2;
            } catch (EOFException e) {
                Log.d("PdfBox-Android", "EOF", e);
                return null;
            }
        }
        byte b3 = b;
        while (i2 < 4) {
            for (int i7 = b3; i7 < iF; i7++) {
                fArr2[i2][i7] = ad4.g(zm3Var.c(S()), uc4VarArr[i7].d(), uc4VarArr[i7].c(), j2);
            }
            i2++;
        }
        switch (this.t) {
            case 0:
                q11Var = new q11(fArr2, b3);
                int[] iArr = new int[2];
                iArr[1] = 4;
                iArr[b3] = 4;
                PointF[][] pointFArr3 = (PointF[][]) Array.newInstance((Class<?>) PointF.class, iArr);
                PointF pointF = pointFArr2[b3];
                PointF pointF2 = pointFArr2[1];
                PointF pointF3 = pointFArr2[2];
                PointF pointF4 = pointFArr2[3];
                pointFArr3[2] = new PointF[]{pointF, pointF2, pointF3, pointF4};
                PointF pointF5 = pointFArr2[4];
                PointF pointF6 = pointFArr2[5];
                PointF pointF7 = pointFArr2[6];
                pointFArr3[1] = new PointF[]{pointF4, pointF5, pointF6, pointF7};
                PointF pointF8 = pointFArr2[9];
                pointFArr3[3] = new PointF[]{pointF8, pointFArr2[8], pointFArr2[7], pointF7};
                PointF[] pointFArr4 = {pointF, pointFArr2[11], pointFArr2[10], pointF8};
                pointFArr3[0] = pointFArr4;
                q11Var.a = pointFArr3;
                int[] iArr2 = {4, 4};
                if (q11.k(pointFArr4) && q11.k(q11Var.a[1])) {
                    PointF[] pointFArr5 = q11Var.a[0];
                    double dI = q11.i(pointFArr5[0], pointFArr5[3]);
                    PointF[] pointFArr6 = q11Var.a[1];
                    double dI2 = q11.i(pointFArr6[0], pointFArr6[3]);
                    if (dI > 800.0d || dI2 > 800.0d) {
                        i4 = 2;
                        c = 3;
                    } else if (dI > 400.0d || dI2 > 400.0d) {
                        i4 = 2;
                        c = 3;
                        iArr2[0] = 3;
                    } else {
                        if (dI > 200.0d) {
                            c2 = 0;
                            i4 = 2;
                        } else if (dI2 > 200.0d) {
                            i4 = 2;
                            c2 = 0;
                        } else {
                            iArr2[0] = 1;
                            i4 = 2;
                            c = 3;
                        }
                        iArr2[c2] = i4;
                        c = 3;
                    }
                } else {
                    i4 = 2;
                    c = 3;
                }
                if (q11.k(q11Var.a[i4]) && q11.k(q11Var.a[c])) {
                    PointF[] pointFArr7 = q11Var.a[i4];
                    double dI3 = q11.i(pointFArr7[0], pointFArr7[c]);
                    PointF[] pointFArr8 = q11Var.a[c];
                    double dI4 = q11.i(pointFArr8[0], pointFArr8[c]);
                    if (dI3 <= 800.0d && dI4 <= 800.0d) {
                        if (dI3 > 400.0d || dI4 > 400.0d) {
                            iArr2[1] = 3;
                        } else if (dI3 > 200.0d || dI4 > 200.0d) {
                            iArr2[1] = 2;
                        } else {
                            iArr2[1] = 1;
                        }
                    }
                }
                q11Var.c = iArr2;
                q11Var.d = q11.j(new r11[0][]);
                return q11Var;
            default:
                q11Var = new q11(fArr2, (byte) 1);
                int[] iArr3 = new int[2];
                iArr3[1] = 4;
                iArr3[b3] = 4;
                PointF[][] pointFArr9 = (PointF[][]) Array.newInstance((Class<?>) PointF.class, iArr3);
                for (int i8 = b3; i8 <= 3; i8++) {
                    pointFArr9[b3][i8] = pointFArr2[i8];
                    pointFArr9[3][i8] = pointFArr2[9 - i8];
                }
                for (int i9 = 1; i9 <= 2; i9++) {
                    pointFArr9[i9][b3] = pointFArr2[12 - i9];
                    pointFArr9[i9][2] = pointFArr2[i9 + 12];
                    pointFArr9[i9][3] = pointFArr2[i9 + 3];
                }
                pointFArr9[1][1] = pointFArr2[12];
                pointFArr9[2][1] = pointFArr2[15];
                q11Var.a = pointFArr9;
                int[] iArr4 = new int[2];
                iArr4[b3] = 4;
                iArr4[1] = 4;
                PointF[] pointFArr10 = new PointF[4];
                PointF[] pointFArr11 = new PointF[4];
                for (int i10 = b3; i10 < 4; i10++) {
                    PointF[][] pointFArr12 = q11Var.a;
                    pointFArr10[i10] = pointFArr12[i10][b3];
                    pointFArr11[i10] = pointFArr12[i10][3];
                }
                if (q11.k(pointFArr10) && q11.k(pointFArr11) && !q11Var.l(q11Var.a[1][1]) && !q11Var.l(q11Var.a[1][2]) && !q11Var.l(q11Var.a[2][1]) && !q11Var.l(q11Var.a[2][2])) {
                    double dI5 = q11.i(pointFArr10[b3], pointFArr10[3]);
                    double dI6 = q11.i(pointFArr11[b3], pointFArr11[3]);
                    if (dI5 <= 800.0d && dI6 <= 800.0d) {
                        if (dI5 > 400.0d || dI6 > 400.0d) {
                            iArr4[b3] = 3;
                        } else if (dI5 > 200.0d || dI6 > 200.0d) {
                            iArr4[b3] = 2;
                        } else {
                            iArr4[b3] = 1;
                        }
                    }
                }
                if (q11.k(q11Var.a[b3]) && q11.k(q11Var.a[3]) && !q11Var.m(q11Var.a[1][1]) && !q11Var.m(q11Var.a[1][2]) && !q11Var.m(q11Var.a[2][1]) && !q11Var.m(q11Var.a[2][2])) {
                    PointF[] pointFArr13 = q11Var.a[b3];
                    double dI7 = q11.i(pointFArr13[b3], pointFArr13[3]);
                    PointF[] pointFArr14 = q11Var.a[3];
                    double dI8 = q11.i(pointFArr14[b3], pointFArr14[3]);
                    if (dI7 <= 800.0d && dI8 <= 800.0d) {
                        if (dI7 > 400.0d || dI8 > 400.0d) {
                            iArr4[1] = 3;
                        } else if (dI7 > 200.0d || dI8 > 200.0d) {
                            iArr4[1] = 2;
                        } else {
                            iArr4[1] = 1;
                        }
                    }
                }
                q11Var.c = iArr4;
                float[][] fArr3 = q11Var.b;
                int length = fArr3[b3].length;
                double[][] dArrB = q11.b(iArr4[b3]);
                int length2 = dArrB[b3].length;
                double[][] dArrB2 = q11.b(q11Var.c[1]);
                int length3 = dArrB2[b3].length;
                int[] iArr5 = new int[2];
                iArr5[1] = length2;
                iArr5[b3] = length3;
                r11[][] r11VarArr = (r11[][]) Array.newInstance((Class<?>) r11.class, iArr5);
                double d = 1.0d / ((double) (length2 - 1));
                double d2 = 1.0d / ((double) (length3 - 1));
                char c3 = 2;
                double d3 = -d2;
                int i11 = b3;
                while (i11 < length3) {
                    d3 += d2;
                    r11[][] r11VarArr2 = r11VarArr;
                    double d4 = -d;
                    char c4 = c3;
                    int i12 = b3;
                    while (i12 < length2) {
                        float[][] fArr4 = fArr3;
                        double[][] dArr = dArrB;
                        double d5 = d3;
                        int i13 = b3;
                        double d6 = 0.0d;
                        int i14 = length2;
                        int i15 = i11;
                        double d7 = 0.0d;
                        while (true) {
                            if (i13 < 4) {
                                int i16 = i13;
                                int i17 = b3;
                                for (int i18 = 4; i17 < i18; i18 = 4) {
                                    PointF pointF9 = q11Var.a[i16][i17];
                                    int i19 = i17;
                                    double d8 = d7;
                                    double d9 = pointF9.x;
                                    double d10 = dArr[i16][i12];
                                    double d11 = dArrB2[i19][i15];
                                    d6 += ((double) pointF9.y) * d10 * d11;
                                    i17 = i19 + 1;
                                    d7 = (d9 * d10 * d11) + d8;
                                }
                                i13 = i16 + 1;
                            } else {
                                PointF pointF10 = new PointF((float) d7, (float) d6);
                                d4 += d;
                                float[] fArr5 = new float[length];
                                int i20 = b3;
                                while (i20 < length) {
                                    double d12 = 1.0d - d4;
                                    int i21 = i20;
                                    fArr5[i21] = (float) ((((((double) fArr4[c4][i21]) * d4) + (d12 * ((double) fArr4[1][i21]))) * d5) + (((((double) fArr4[3][i21]) * d4) + (((double) fArr4[b3][i20]) * d12)) * (1.0d - d5)));
                                    i20 = i21 + 1;
                                }
                                r11VarArr2[i15][i12] = new r11(pointF10, fArr5);
                                i12++;
                                fArr3 = fArr4;
                                dArrB = dArr;
                                d3 = d5;
                                length2 = i14;
                                i11 = i15;
                            }
                        }
                    }
                    i11++;
                    r11VarArr = r11VarArr2;
                    c3 = c4;
                }
                q11Var.d = q11.j(r11VarArr);
                return q11Var;
        }
    }
}
