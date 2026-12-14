package com.aibrowser.runtime;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.Log;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ad4 extends xc4 {
    public rh0 o;
    public int p;
    public int q;
    public int r;
    public final /* synthetic */ byte s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad4(vh0 vh0Var, byte b) {
        super(vh0Var);
        this.s = b;
        this.o = null;
        this.p = -1;
        this.q = -1;
        this.r = -1;
    }

    public static float g(float f, float f2, float f3, long j) {
        return (((f3 - f2) * f) / j) + f2;
    }

    public final int S() {
        if (this.q == -1) {
            this.q = this.k.r0(ci0.V, null, -1);
            Log.d("PdfBox-Android", "bitsPerColorComponent: " + this.q);
        }
        return this.q;
    }

    @Override // com.aibrowser.runtime.xc4
    public RectF c(g6 g6Var, sl3 sl3Var) throws Throwable {
        List<vp5> list;
        long j;
        byte bC;
        String str;
        ArrayList arrayList;
        PointF[] pointFArr;
        PointF pointF;
        char c;
        ad4 ad4Var = this;
        byte b = ad4Var.s;
        vh0 vh0Var = ad4Var.k;
        boolean z = true;
        switch (b) {
            case 0:
                String str2 = "PdfBox-Android";
                int iR0 = vh0Var.r0(ci0.X, null, -1);
                if (!(vh0Var instanceof ki0)) {
                    list = Collections.EMPTY_LIST;
                } else {
                    uc4 uc4VarE = ad4Var.e(0);
                    uc4 uc4VarE2 = ad4Var.e(1);
                    if (uc4VarE == null || uc4VarE2 == null || Float.compare(uc4VarE.d(), uc4VarE.c()) == 0 || Float.compare(uc4VarE2.d(), uc4VarE2.c()) == 0) {
                        list = Collections.EMPTY_LIST;
                    } else {
                        int iF = ad4Var.f();
                        uc4[] uc4VarArr = new uc4[iF];
                        int i = 0;
                        while (true) {
                            if (i < iF) {
                                uc4 uc4VarE3 = ad4Var.e(i + 2);
                                uc4VarArr[i] = uc4VarE3;
                                if (uc4VarE3 == null) {
                                    lw.u("Range missing in shading /Decode entry");
                                    list = null;
                                } else {
                                    i++;
                                }
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                long jPow = ((long) Math.pow(2.0d, ad4Var.d())) - 1;
                                long jPow2 = ((long) Math.pow(2.0d, ad4Var.S())) - 1;
                                zm3 zm3Var = new zm3(((ki0) vh0Var).F0(o91.b));
                                try {
                                    try {
                                        j = 3;
                                        bC = (byte) (zm3Var.c(iR0) & 3);
                                    } catch (EOFException e) {
                                        j = 3;
                                        Log.e("PdfBox-Android", e.getMessage(), e);
                                        bC = 0;
                                    }
                                    boolean z2 = false;
                                    while (!z2) {
                                        if (bC != 0) {
                                            if (bC == 1 || bC == 2) {
                                                try {
                                                    int size = arrayList2.size() - 1;
                                                    if (size < 0) {
                                                        Log.e(str2, "broken data stream: " + arrayList2.size());
                                                        arrayList = arrayList2;
                                                        zm3Var = zm3Var;
                                                        jPow = jPow;
                                                        str = str2;
                                                    } else {
                                                        vp5 vp5Var = (vp5) arrayList2.get(size);
                                                        String str3 = str2;
                                                        ArrayList arrayList3 = arrayList2;
                                                        zm3Var = zm3Var;
                                                        jPow = jPow;
                                                        try {
                                                            try {
                                                                gr6 gr6VarH = ad4Var.h(zm3Var, jPow, jPow2, uc4VarE, uc4VarE2, uc4VarArr, sl3Var, g6Var);
                                                                if (bC == 1) {
                                                                    pointFArr = vp5Var.a;
                                                                    pointF = pointFArr[1];
                                                                } else {
                                                                    pointFArr = vp5Var.a;
                                                                    pointF = pointFArr[0];
                                                                }
                                                                PointF[] pointFArr2 = {pointF, pointFArr[2], gr6VarH.a};
                                                                float[][] fArr = vp5Var.b;
                                                                arrayList3.add(new vp5(pointFArr2, new float[][]{bC == 1 ? fArr[1] : fArr[0], fArr[2], gr6VarH.b}));
                                                                bC = (byte) (zm3Var.c(iR0) & j);
                                                                arrayList = arrayList3;
                                                                str = str3;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                zm3Var.close();
                                                                throw th;
                                                            }
                                                        } catch (EOFException unused) {
                                                            arrayList = arrayList3;
                                                            str = str3;
                                                            jPow = jPow;
                                                            str2 = str;
                                                            z2 = true;
                                                        }
                                                    }
                                                } catch (EOFException unused2) {
                                                    arrayList = arrayList2;
                                                    str = str2;
                                                    jPow = jPow;
                                                    str2 = str;
                                                    z2 = true;
                                                    zm3Var = zm3Var;
                                                    arrayList2 = arrayList;
                                                    ad4Var = this;
                                                }
                                            } else {
                                                try {
                                                    Log.w(str2, "bad flag: " + ((int) bC));
                                                    arrayList = arrayList2;
                                                    zm3Var = zm3Var;
                                                    jPow = jPow;
                                                    str = str2;
                                                } catch (EOFException unused3) {
                                                    arrayList = arrayList2;
                                                    str = str2;
                                                    jPow = jPow;
                                                    str2 = str;
                                                    z2 = true;
                                                }
                                            }
                                            jPow = jPow;
                                            str2 = str;
                                            z2 = z2;
                                        } else {
                                            String str4 = str2;
                                            ArrayList arrayList4 = arrayList2;
                                            zm3Var = zm3Var;
                                            jPow = jPow;
                                            gr6 gr6VarH2 = ad4Var.h(zm3Var, jPow, jPow2, uc4VarE, uc4VarE2, uc4VarArr, sl3Var, g6Var);
                                            bC = (byte) (zm3Var.c(iR0) & j);
                                            if (bC != 0) {
                                                try {
                                                    Log.e(str4, "bad triangle: " + ((int) bC));
                                                    str = str4;
                                                } catch (EOFException unused4) {
                                                    arrayList = arrayList4;
                                                    str = str4;
                                                    jPow = jPow;
                                                    str2 = str;
                                                    z2 = true;
                                                    zm3Var = zm3Var;
                                                    arrayList2 = arrayList;
                                                    ad4Var = this;
                                                }
                                            } else {
                                                str = str4;
                                            }
                                            try {
                                                gr6 gr6VarH3 = h(zm3Var, jPow, jPow2, uc4VarE, uc4VarE2, uc4VarArr, sl3Var, g6Var);
                                                zm3Var.c(iR0);
                                                if (bC != 0) {
                                                    try {
                                                        Log.e(str, "bad triangle: " + ((int) bC));
                                                    } catch (EOFException unused5) {
                                                        arrayList = arrayList4;
                                                        jPow = jPow;
                                                        str2 = str;
                                                        z2 = true;
                                                        zm3Var = zm3Var;
                                                        arrayList2 = arrayList;
                                                        ad4Var = this;
                                                    }
                                                }
                                                gr6 gr6VarH4 = h(zm3Var, jPow, jPow2, uc4VarE, uc4VarE2, uc4VarArr, sl3Var, g6Var);
                                                try {
                                                    arrayList = arrayList4;
                                                    try {
                                                        arrayList.add(new vp5(new PointF[]{gr6VarH2.a, gr6VarH3.a, gr6VarH4.a}, new float[][]{gr6VarH2.b, gr6VarH3.b, gr6VarH4.b}));
                                                        bC = (byte) (zm3Var.c(iR0) & j);
                                                        jPow = jPow;
                                                        str2 = str;
                                                        z2 = z2;
                                                    } catch (EOFException unused6) {
                                                        bC = bC;
                                                        jPow = jPow;
                                                        str2 = str;
                                                        z2 = true;
                                                    }
                                                } catch (EOFException unused7) {
                                                    arrayList = arrayList4;
                                                }
                                                break;
                                            } catch (EOFException unused8) {
                                            }
                                        }
                                        zm3Var = zm3Var;
                                        arrayList2 = arrayList;
                                        ad4Var = this;
                                    }
                                    zm3Var.close();
                                    list = arrayList2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    zm3Var = zm3Var;
                                    zm3Var.close();
                                    throw th;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                if (vh0Var instanceof ki0) {
                    uc4 uc4VarE4 = ad4Var.e(0);
                    uc4 uc4VarE5 = ad4Var.e(1);
                    if (uc4VarE4 == null || uc4VarE5 == null || Float.compare(uc4VarE4.d(), uc4VarE4.c()) == 0 || Float.compare(uc4VarE5.d(), uc4VarE5.c()) == 0) {
                        list = Collections.EMPTY_LIST;
                    } else {
                        int iR1 = vh0Var.r0(ci0.j5, null, -1);
                        int iF2 = ad4Var.f();
                        uc4[] uc4VarArr2 = new uc4[iF2];
                        int i2 = 0;
                        while (true) {
                            if (i2 >= iF2) {
                                ArrayList arrayList5 = new ArrayList();
                                long jPow3 = ((long) Math.pow(2.0d, ad4Var.d())) - 1;
                                long jPow4 = ((long) Math.pow(2.0d, ad4Var.S())) - 1;
                                ArrayList arrayList6 = arrayList5;
                                zm3 zm3Var2 = new zm3(((ki0) vh0Var).F0(o91.b));
                                boolean z3 = false;
                                while (!z3) {
                                    arrayList6 = arrayList6;
                                    jPow3 = jPow3;
                                    boolean z4 = z;
                                    try {
                                        arrayList6.add(ad4Var.h(zm3Var2, jPow3, jPow4, uc4VarE4, uc4VarE5, uc4VarArr2, sl3Var, g6Var));
                                        z = z4;
                                    } catch (EOFException unused9) {
                                        z = z4;
                                        z3 = z;
                                    } catch (Throwable th3) {
                                        zm3Var2.close();
                                        throw th3;
                                    }
                                }
                                ArrayList arrayList7 = arrayList6;
                                boolean z5 = z;
                                zm3Var2.close();
                                int size2 = arrayList7.size() / iR1;
                                if (size2 < 2) {
                                    list = Collections.EMPTY_LIST;
                                } else {
                                    int[] iArr = new int[2];
                                    iArr[z5 ? 1 : 0] = iR1;
                                    iArr[0] = size2;
                                    gr6[][] gr6VarArr = (gr6[][]) Array.newInstance((Class<?>) gr6.class, iArr);
                                    for (int i3 = 0; i3 < size2; i3++) {
                                        for (int i4 = 0; i4 < iR1; i4++) {
                                            gr6VarArr[i3][i4] = (gr6) arrayList7.get((i3 * iR1) + i4);
                                        }
                                    }
                                    PointF[] pointFArr3 = new PointF[3];
                                    float[][] fArr2 = new float[3][];
                                    ArrayList arrayList8 = new ArrayList();
                                    for (int i5 = 0; i5 < size2 - 1; i5++) {
                                        int i6 = 0;
                                        while (i6 < iR1 - 1) {
                                            pointFArr3[0] = gr6VarArr[i5][i6].a;
                                            int i7 = i6 + 1;
                                            pointFArr3[z5 ? 1 : 0] = gr6VarArr[i5][i7].a;
                                            int i8 = i5 + 1;
                                            pointFArr3[2] = gr6VarArr[i8][i6].a;
                                            fArr2[0] = gr6VarArr[i5][i6].b;
                                            fArr2[z5 ? 1 : 0] = gr6VarArr[i5][i7].b;
                                            fArr2[2] = gr6VarArr[i8][i6].b;
                                            arrayList8.add(new vp5(pointFArr3, fArr2));
                                            pointFArr3[0] = gr6VarArr[i5][i7].a;
                                            pointFArr3[z5 ? 1 : 0] = gr6VarArr[i8][i6].a;
                                            pointFArr3[2] = gr6VarArr[i8][i7].a;
                                            fArr2[0] = gr6VarArr[i5][i7].b;
                                            fArr2[z5 ? 1 : 0] = gr6VarArr[i8][i6].b;
                                            fArr2[2] = gr6VarArr[i8][i7].b;
                                            arrayList8.add(new vp5(pointFArr3, fArr2));
                                            i6 = i7;
                                        }
                                    }
                                    list = arrayList8;
                                }
                            } else {
                                uc4 uc4VarE6 = ad4Var.e(i2 + 2);
                                uc4VarArr2[i2] = uc4VarE6;
                                if (uc4VarE6 == null) {
                                    lw.u("Range missing in shading /Decode entry");
                                    list = null;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                } else {
                    list = Collections.EMPTY_LIST;
                }
                break;
        }
        RectF rectF = null;
        for (vp5 vp5Var2 : list) {
            if (rectF == null) {
                c = 0;
                PointF pointF2 = vp5Var2.a[0];
                rectF = new RectF(pointF2.x, pointF2.y, 0.0f, 0.0f);
            } else {
                c = 0;
            }
            PointF[] pointFArr4 = vp5Var2.a;
            PointF pointF3 = pointFArr4[c];
            rectF.union(pointF3.x, pointF3.y);
            PointF pointF4 = pointFArr4[1];
            rectF.union(pointF4.x, pointF4.y);
            PointF pointF5 = pointFArr4[2];
            rectF.union(pointF5.x, pointF5.y);
        }
        return rectF == null ? new RectF() : rectF;
    }

    public final int d() {
        if (this.p == -1) {
            this.p = this.k.r0(ci0.W, null, -1);
            Log.d("PdfBox-Android", "bitsPerCoordinate: " + (Math.pow(2.0d, this.p) - 1.0d));
        }
        return this.p;
    }

    public final uc4 e(int i) {
        rh0 rh0Var = this.o;
        if (rh0Var == null) {
            rh0Var = (rh0) this.k.l0(ci0.X0);
            this.o = rh0Var;
        }
        if (rh0Var == null || rh0Var.k.size() < (i * 2) + 1) {
            return null;
        }
        return new uc4(rh0Var, i);
    }

    public final int f() {
        int iG;
        th0 th0VarL0;
        if (this.r == -1) {
            eb4 eb4Var = this.n;
            vh0 vh0Var = this.k;
            if (eb4Var == null && (th0VarL0 = vh0Var.l0(ci0.Z1)) != null) {
                this.n = eb4.e(th0VarL0);
            }
            if (this.n != null) {
                iG = 1;
            } else {
                x94 x94VarC = this.m;
                if (x94VarC == null) {
                    x94VarC = x94.c(vh0Var.m0(ci0.R0, ci0.H0), null, false);
                    this.m = x94VarC;
                }
                iG = x94VarC.g();
            }
            this.r = iG;
            Log.d("PdfBox-Android", "numberOfColorComponents: " + this.r);
        }
        return this.r;
    }

    public final gr6 h(zm3 zm3Var, long j, long j2, uc4 uc4Var, uc4 uc4Var2, uc4[] uc4VarArr, sl3 sl3Var, g6 g6Var) throws IOException {
        float[] fArr = new float[this.r];
        long jC = zm3Var.c(this.p);
        long jC2 = zm3Var.c(this.p);
        float fG = g(jC, uc4Var.d(), uc4Var.c(), j);
        float fG2 = g(jC2, uc4Var2.d(), uc4Var2.c(), j);
        Log.d("PdfBox-Android", "coord: ".concat(String.format("[%06X,%06X] -> [%f,%f]", Long.valueOf(jC), Long.valueOf(jC2), Float.valueOf(fG), Float.valueOf(fG2))));
        PointF pointFQ = sl3Var.q(fG, fG2);
        g6Var.h(pointFQ, pointFQ);
        for (int i = 0; i < this.r; i++) {
            int iC = (int) zm3Var.c(this.q);
            fArr[i] = g(iC, uc4VarArr[i].d(), uc4VarArr[i].c(), j2);
            StringBuilder sbQ = ps4.q("color[", i, "]: ", iC, "/");
            sbQ.append(String.format("%02x", Integer.valueOf(iC)));
            sbQ.append("-> color[");
            sbQ.append(i);
            sbQ.append("]: ");
            sbQ.append(fArr[i]);
            Log.d("PdfBox-Android", sbQ.toString());
        }
        zm3Var.a();
        int i2 = zm3Var.n;
        if (i2 != 0) {
            zm3Var.c(8 - i2);
        }
        gr6 gr6Var = new gr6();
        gr6Var.a = pointFQ;
        gr6Var.b = (float[]) fArr.clone();
        return gr6Var;
    }
}
