package com.aibrowser.runtime;

import android.graphics.Point;
import android.graphics.PointF;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vp5 {
    public final PointF[] a;
    public final float[][] b;

    /* JADX WARN: Code duplicated, block: B:12:0x00b6  */
    public vp5(PointF[] pointFArr, float[][] fArr) {
        this.a = (PointF[]) pointFArr.clone();
        this.b = (float[][]) fArr.clone();
        PointF pointF = pointFArr[0];
        PointF pointF2 = pointFArr[1];
        PointF pointF3 = pointFArr[2];
        float f = pointF3.x;
        float f2 = f - pointF2.x;
        float f3 = pointF3.y;
        Math.abs(((f3 - pointF.y) * f2) - ((f3 - pointF2.y) * (f - pointF.x)));
        HashSet hashSet = new HashSet();
        for (PointF pointF4 : pointFArr) {
            hashSet.add(new Point(Math.round(pointF4.x * 1000.0f), Math.round(pointF4.y * 1000.0f)));
        }
        if (hashSet.size() == 2) {
            PointF[] pointFArr2 = this.a;
            if (b(pointFArr2[1], pointFArr2[2])) {
                PointF[] pointFArr3 = this.a;
                if (b(pointFArr3[0], pointFArr3[2])) {
                    Point point = new Point(Math.round(this.a[1].x), Math.round(this.a[1].y));
                    Point point2 = new Point(Math.round(this.a[2].x), Math.round(this.a[2].y));
                    float[][] fArr2 = this.b;
                    new qe0(point, point2, fArr2[1], fArr2[2]);
                } else {
                    Point point3 = new Point(Math.round(this.a[0].x), Math.round(this.a[0].y));
                    Point point4 = new Point(Math.round(this.a[2].x), Math.round(this.a[2].y));
                    float[][] fArr3 = this.b;
                    new qe0(point3, point4, fArr3[0], fArr3[2]);
                }
            } else {
                Point point5 = new Point(Math.round(this.a[1].x), Math.round(this.a[1].y));
                Point point6 = new Point(Math.round(this.a[2].x), Math.round(this.a[2].y));
                float[][] fArr4 = this.b;
                new qe0(point5, point6, fArr4[1], fArr4[2]);
            }
        }
        a(pointFArr[0], pointFArr[1], pointFArr[2]);
        a(pointFArr[1], pointFArr[2], pointFArr[0]);
        a(pointFArr[2], pointFArr[0], pointFArr[1]);
    }

    public static void a(PointF pointF, PointF pointF2, PointF pointF3) {
        float f = pointF3.y;
        float f2 = pointF2.y;
        float f3 = pointF.x;
    }

    public static boolean b(PointF pointF, PointF pointF2) {
        return ((double) Math.abs(pointF.x - pointF2.x)) < 0.001d && ((double) Math.abs(pointF.y - pointF2.y)) < 0.001d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        PointF[] pointFArr = this.a;
        sb.append(pointFArr[0]);
        sb.append(" ");
        sb.append(pointFArr[1]);
        sb.append(" ");
        sb.append(pointFArr[2]);
        return sb.toString();
    }
}
