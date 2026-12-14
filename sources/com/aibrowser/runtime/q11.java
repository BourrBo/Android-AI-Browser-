package com.aibrowser.runtime;

import android.graphics.PointF;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q11 {
    public PointF[][] a;
    public final float[][] b;
    public int[] c;
    public ArrayList d;
    public final /* synthetic */ byte e;

    public q11(float[][] fArr, byte b) {
        this.e = b;
        this.b = (float[][]) fArr.clone();
    }

    public static double a(PointF pointF, PointF pointF2, PointF pointF3) {
        float f = pointF3.y;
        float f2 = pointF2.y;
        float f3 = pointF.x;
        float f4 = pointF2.x;
        return ((f3 - f4) * (f - f2)) - ((pointF.y - f2) * (pointF3.x - f4));
    }

    public static double[][] b(int i) {
        int i2 = 1 << i;
        int i3 = i2 + 1;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, 4, i3);
        double d = 1.0d / ((double) i2);
        double d2 = -d;
        for (int i4 = 0; i4 < i3; i4++) {
            d2 += d;
            double d3 = 1.0d - d2;
            dArr[0][i4] = d3 * d3 * d3;
            double d4 = 3.0d * d2;
            dArr[1][i4] = d4 * d3 * d3;
            dArr[2][i4] = d4 * d2 * d3;
            dArr[3][i4] = d2 * d2 * d2;
        }
        return dArr;
    }

    public static double i(PointF pointF, PointF pointF2) {
        double d = pointF2.x - pointF.x;
        double d2 = pointF2.y - pointF.y;
        return Math.sqrt((d2 * d2) + (d * d));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0063  */
    public static ArrayList j(r11[][] r11VarArr) {
        ArrayList arrayList = new ArrayList();
        int length = r11VarArr.length;
        int length2 = r11VarArr[0].length;
        for (int i = 1; i < length; i++) {
            for (int i2 = 1; i2 < length2; i2++) {
                int i3 = i - 1;
                r11[] r11VarArr2 = r11VarArr[i3];
                int i4 = i2 - 1;
                PointF pointF = r11VarArr2[i4].a;
                PointF pointF2 = r11VarArr2[i2].a;
                r11[] r11VarArr3 = r11VarArr[i];
                PointF pointF3 = r11VarArr3[i2].a;
                PointF pointF4 = r11VarArr3[i4].a;
                if (n(pointF, pointF2) || n(pointF, pointF4)) {
                    r11[] r11VarArr4 = r11VarArr[i];
                    arrayList.add(new vp5(new PointF[]{pointF4, pointF2, pointF3}, new float[][]{r11VarArr4[i4].b, r11VarArr[i3][i2].b, r11VarArr4[i2].b}));
                } else {
                    r11[] r11VarArr5 = r11VarArr[i3];
                    arrayList.add(new vp5(new PointF[]{pointF, pointF2, pointF4}, new float[][]{r11VarArr5[i4].b, r11VarArr5[i2].b, r11VarArr[i][i4].b}));
                    if (!n(pointF3, pointF2) && !n(pointF3, pointF4)) {
                        r11[] r11VarArr6 = r11VarArr[i];
                        arrayList.add(new vp5(new PointF[]{pointF4, pointF2, pointF3}, new float[][]{r11VarArr6[i4].b, r11VarArr[i3][i2].b, r11VarArr6[i2].b}));
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean k(PointF[] pointFArr) {
        double dAbs = Math.abs(a(pointFArr[1], pointFArr[0], pointFArr[3]));
        double dAbs2 = Math.abs(a(pointFArr[2], pointFArr[0], pointFArr[3]));
        double dAbs3 = Math.abs(pointFArr[0].x - pointFArr[3].x);
        double dAbs4 = Math.abs(pointFArr[0].y - pointFArr[3].y);
        return (dAbs <= dAbs3 && dAbs2 <= dAbs3) || (dAbs <= dAbs4 && dAbs2 <= dAbs4);
    }

    public static boolean n(PointF pointF, PointF pointF2) {
        return ((double) Math.abs(pointF.x - pointF2.x)) < 0.001d && ((double) Math.abs(pointF.y - pointF2.y)) < 0.001d;
    }

    public final float[][] c() {
        float[][] fArr = this.b;
        int length = fArr[0].length;
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 2, length);
        for (int i = 0; i < length; i++) {
            fArr2[0][i] = fArr[1][i];
            fArr2[1][i] = fArr[2][i];
        }
        return fArr2;
    }

    public final PointF[] d() {
        switch (this.e) {
            case 0:
                return (PointF[]) this.a[1].clone();
            default:
                PointF[] pointFArr = new PointF[4];
                for (int i = 0; i < 4; i++) {
                    pointFArr[i] = this.a[i][3];
                }
                return pointFArr;
        }
    }

    public final float[][] e() {
        float[][] fArr = this.b;
        int length = fArr[0].length;
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 2, length);
        for (int i = 0; i < length; i++) {
            fArr2[0][i] = fArr[2][i];
            fArr2[1][i] = fArr[3][i];
        }
        return fArr2;
    }

    public final PointF[] f() {
        switch (this.e) {
            case 0:
                PointF[] pointFArr = this.a[3];
                return new PointF[]{pointFArr[3], pointFArr[2], pointFArr[1], pointFArr[0]};
            default:
                PointF[] pointFArr2 = new PointF[4];
                for (int i = 0; i < 4; i++) {
                    pointFArr2[i] = this.a[3][3 - i];
                }
                return pointFArr2;
        }
    }

    public final float[][] g() {
        float[][] fArr = this.b;
        int length = fArr[0].length;
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 2, length);
        for (int i = 0; i < length; i++) {
            fArr2[0][i] = fArr[3][i];
            fArr2[1][i] = fArr[0][i];
        }
        return fArr2;
    }

    public final PointF[] h() {
        switch (this.e) {
            case 0:
                PointF[] pointFArr = this.a[0];
                return new PointF[]{pointFArr[3], pointFArr[2], pointFArr[1], pointFArr[0]};
            default:
                PointF[] pointFArr2 = new PointF[4];
                for (int i = 0; i < 4; i++) {
                    pointFArr2[i] = this.a[3 - i][0];
                }
                return pointFArr2;
        }
    }

    public boolean l(PointF pointF) {
        PointF[][] pointFArr = this.a;
        double dA = a(pointF, pointFArr[0][0], pointFArr[3][0]);
        PointF[][] pointFArr2 = this.a;
        return a(pointF, pointFArr2[0][3], pointFArr2[3][3]) * dA > 0.0d;
    }

    public boolean m(PointF pointF) {
        PointF[] pointFArr = this.a[0];
        double dA = a(pointF, pointFArr[0], pointFArr[3]);
        PointF[] pointFArr2 = this.a[3];
        return a(pointF, pointFArr2[0], pointFArr2[3]) * dA > 0.0d;
    }
}
