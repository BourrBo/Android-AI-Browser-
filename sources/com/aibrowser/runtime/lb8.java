package com.aibrowser.runtime;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.text.MeasuredText;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lb8 {
    public static hj2 a;

    public static void a(Canvas canvas) {
        canvas.disableZ();
    }

    public static void b(Canvas canvas, int i, BlendMode blendMode) {
        canvas.drawColor(i, blendMode);
    }

    public static void c(Canvas canvas, long j) {
        canvas.drawColor(j);
    }

    public static void d(Canvas canvas, long j, BlendMode blendMode) {
        canvas.drawColor(j, blendMode);
    }

    public static void e(Canvas canvas, RectF rectF, float f, float f2, RectF rectF2, float f3, float f4, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, f, f2, rectF2, f3, f4, paint);
    }

    public static void f(Canvas canvas, RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        canvas.drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
    }

    public static void g(Canvas canvas, RenderNode renderNode) {
        canvas.drawRenderNode(renderNode);
    }

    public static void h(Canvas canvas, MeasuredText measuredText, int i, int i2, int i3, int i4, float f, float f2, boolean z, Paint paint) {
        canvas.drawTextRun(measuredText, i, i2, i3, i4, f, f2, z, paint);
    }

    public static void i(Canvas canvas) {
        canvas.enableZ();
    }

    public static final hj2 j() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.VisibilityOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(12.0f, 6.0f);
        zvVar.d(3.79f, 0.0f, 7.17f, 2.13f, 8.82f, 5.5f);
        zvVar.d(-0.59f, 1.22f, -1.42f, 2.27f, -2.41f, 3.12f);
        zvVar.h(1.41f, 1.41f);
        zvVar.d(1.39f, -1.23f, 2.49f, -2.77f, 3.18f, -4.53f);
        zvVar.c(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
        zvVar.d(-1.27f, 0.0f, -2.49f, 0.2f, -3.64f, 0.57f);
        zvVar.h(1.65f, 1.65f);
        zvVar.c(10.66f, 6.09f, 11.32f, 6.0f, 12.0f, 6.0f);
        zvVar.b();
        zvVar.i(10.93f, 7.14f);
        zvVar.g(13.0f, 9.21f);
        zvVar.d(0.57f, 0.25f, 1.03f, 0.71f, 1.28f, 1.28f);
        zvVar.h(2.07f, 2.07f);
        zvVar.d(0.08f, -0.34f, 0.14f, -0.7f, 0.14f, -1.07f);
        zvVar.c(16.5f, 9.01f, 14.48f, 7.0f, 12.0f, 7.0f);
        zvVar.d(-0.37f, 0.0f, -0.72f, 0.05f, -1.07f, 0.14f);
        zvVar.b();
        zvVar.i(2.01f, 3.87f);
        zvVar.h(2.68f, 2.68f);
        zvVar.c(3.06f, 7.83f, 1.77f, 9.53f, 1.0f, 11.5f);
        zvVar.c(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
        zvVar.d(1.52f, 0.0f, 2.98f, -0.29f, 4.32f, -0.82f);
        zvVar.h(3.42f, 3.42f);
        zvVar.h(1.41f, -1.41f);
        zvVar.g(3.42f, 2.45f);
        zvVar.g(2.01f, 3.87f);
        zvVar.b();
        zvVar.i(9.51f, 11.37f);
        zvVar.h(2.61f, 2.61f);
        zvVar.d(-0.04f, 0.01f, -0.08f, 0.02f, -0.12f, 0.02f);
        zvVar.d(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
        zvVar.d(0.0f, -0.05f, 0.01f, -0.08f, 0.01f, -0.13f);
        zvVar.b();
        zvVar.i(6.11f, 7.97f);
        zvVar.h(1.75f, 1.75f);
        zvVar.d(-0.23f, 0.55f, -0.36f, 1.15f, -0.36f, 1.78f);
        zvVar.d(0.0f, 2.48f, 2.02f, 4.5f, 4.5f, 4.5f);
        zvVar.d(0.63f, 0.0f, 1.23f, -0.13f, 1.77f, -0.36f);
        zvVar.h(0.98f, 0.98f);
        zvVar.d(-0.88f, 0.24f, -1.8f, 0.38f, -2.75f, 0.38f);
        zvVar.d(-3.79f, 0.0f, -7.17f, -2.13f, -8.82f, -5.5f);
        zvVar.d(0.7f, -1.43f, 1.72f, -2.61f, 2.93f, -3.53f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }
}
