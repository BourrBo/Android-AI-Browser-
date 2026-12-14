package com.aibrowser.runtime;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gh {
    public final Path a;
    public RectF b;
    public float[] c;
    public Matrix d;

    public gh(Path path) {
        this.a = path;
    }

    public static void a(gh ghVar, gh ghVar2) {
        Path path = ghVar.a;
        if (ghVar2 instanceof gh) {
            path.addPath(ghVar2.a, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
        } else {
            lw.w("Unable to obtain android.graphics.Path");
        }
    }

    public static void b(gh ghVar, c15 c15Var) {
        float f = c15Var.a;
        float f2 = c15Var.d;
        float f3 = c15Var.c;
        float f4 = c15Var.b;
        if (Float.isNaN(f) || Float.isNaN(f4) || Float.isNaN(f3) || Float.isNaN(f2)) {
            ih.c("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = ghVar.b;
        if (rectF == null) {
            rectF = new RectF();
            ghVar.b = rectF;
        }
        rectF.set(f, f4, f3, f2);
        Path path = ghVar.a;
        RectF rectF2 = ghVar.b;
        rectF2.getClass();
        path.addRect(rectF2, Path.Direction.CCW);
    }

    public static void c(gh ghVar, y95 y95Var) {
        RectF rectF = ghVar.b;
        if (rectF == null) {
            rectF = new RectF();
            ghVar.b = rectF;
        }
        float f = y95Var.a;
        long j = y95Var.h;
        long j2 = y95Var.g;
        long j3 = y95Var.f;
        long j4 = y95Var.e;
        rectF.set(f, y95Var.b, y95Var.c, y95Var.d);
        float[] fArr = ghVar.c;
        if (fArr == null) {
            fArr = new float[8];
            ghVar.c = fArr;
        }
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = ghVar.a;
        RectF rectF2 = ghVar.b;
        rectF2.getClass();
        float[] fArr2 = ghVar.c;
        fArr2.getClass();
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    public final c15 d() {
        RectF rectF = this.b;
        if (rectF == null) {
            rectF = new RectF();
            this.b = rectF;
        }
        this.a.computeBounds(rectF, true);
        return new c15(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final Path e() {
        return this.a;
    }

    public final boolean f(gh ghVar, gh ghVar2, int i) {
        Path.Op op;
        if (i == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i == 1) {
            op = Path.Op.INTERSECT;
        } else if (i == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(ghVar instanceof gh)) {
            lw.w("Unable to obtain android.graphics.Path");
            return false;
        }
        Path path = ghVar.a;
        if (ghVar2 instanceof gh) {
            return this.a.op(path, ghVar2.a, op);
        }
        lw.w("Unable to obtain android.graphics.Path");
        return false;
    }

    public final void g() {
        this.a.reset();
    }

    public final void h() {
        this.a.rewind();
    }
}
