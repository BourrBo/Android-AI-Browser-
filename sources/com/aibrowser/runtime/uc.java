package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class uc implements pl0 {
    public Canvas a = vc.a;
    public Rect b;
    public Rect c;

    @Override // com.aibrowser.runtime.pl0
    public final void a(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // com.aibrowser.runtime.pl0
    public final void b(xf xfVar, long j, long j2, long j3, zg zgVar) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap bitmapA = y68.a(xfVar);
        Rect rect = this.b;
        rect.getClass();
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        rect2.getClass();
        rect2.left = 0;
        rect2.top = 0;
        rect2.right = (int) (j3 >> 32);
        rect2.bottom = (int) (j3 & 4294967295L);
        canvas.drawBitmap(bitmapA, rect, rect2, (Paint) zgVar.c);
    }

    @Override // com.aibrowser.runtime.pl0
    public final void c(float f) {
        this.a.rotate(f);
    }

    @Override // com.aibrowser.runtime.pl0
    public final void d(xf xfVar, zg zgVar) {
        this.a.drawBitmap(y68.a(xfVar), Float.intBitsToFloat(0), Float.intBitsToFloat(0), (Paint) zgVar.c);
    }

    @Override // com.aibrowser.runtime.pl0
    public final void e() {
        this.a.save();
    }

    @Override // com.aibrowser.runtime.pl0
    public final void f(gh ghVar) {
        Canvas canvas = this.a;
        if (ghVar instanceof gh) {
            canvas.clipPath(ghVar.e(), ad8.a(1) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
        } else {
            lw.w("Unable to obtain android.graphics.Path");
        }
    }

    @Override // com.aibrowser.runtime.pl0
    public final void g() {
        rb8.a(this.a, false);
    }

    @Override // com.aibrowser.runtime.pl0
    public final void i(float f, float f2, float f3, float f4, zg zgVar) {
        this.a.drawRect(f, f2, f3, f4, pj6.e0(zgVar));
    }

    @Override // com.aibrowser.runtime.pl0
    public final void j(float[] fArr) {
        if (hw2.r(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        y75.M(matrix, fArr);
        this.a.concat(matrix);
    }

    @Override // com.aibrowser.runtime.pl0
    public final void k(float f, long j, zg zgVar) {
        this.a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, (Paint) zgVar.c);
    }

    @Override // com.aibrowser.runtime.pl0
    public final void l(float f, float f2, float f3, float f4, float f5, float f6, zg zgVar) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, (Paint) zgVar.c);
    }

    @Override // com.aibrowser.runtime.pl0
    public final void m(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, ad8.a(i) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // com.aibrowser.runtime.pl0
    public final void n(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // com.aibrowser.runtime.pl0
    public final void o(long j, long j2, zg zgVar) {
        this.a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), (Paint) zgVar.c);
    }

    @Override // com.aibrowser.runtime.pl0
    public final void p() {
        this.a.restore();
    }

    @Override // com.aibrowser.runtime.pl0
    public final void q(c15 c15Var, zg zgVar) {
        this.a.saveLayer(c15Var.a, c15Var.b, c15Var.c, c15Var.d, (Paint) zgVar.c, 31);
    }

    @Override // com.aibrowser.runtime.pl0
    public final void r(gh ghVar, zg zgVar) {
        Canvas canvas = this.a;
        if (ghVar instanceof gh) {
            canvas.drawPath(ghVar.e(), pj6.e0(zgVar));
        } else {
            lw.w("Unable to obtain android.graphics.Path");
        }
    }

    @Override // com.aibrowser.runtime.pl0
    public final void s(float f, float f2, float f3, float f4, float f5, float f6, zg zgVar) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, false, (Paint) zgVar.c);
    }

    @Override // com.aibrowser.runtime.pl0
    public final void t() {
        rb8.a(this.a, true);
    }
}
