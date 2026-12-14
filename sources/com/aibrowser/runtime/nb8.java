package com.aibrowser.runtime;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nb8 {
    public static hj2 a;

    public static final hj2 a() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("AutoMirrored.Outlined.VolumeUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(3.0f, 9.0f);
        zvVar.m(6.0f);
        zvVar.f(4.0f);
        zvVar.h(5.0f, 5.0f);
        zvVar.g(12.0f, 4.0f);
        zvVar.g(7.0f, 9.0f);
        zvVar.g(3.0f, 9.0f);
        zvVar.b();
        zvVar.i(10.0f, 8.83f);
        zvVar.m(6.34f);
        zvVar.g(7.83f, 13.0f);
        zvVar.g(5.0f, 13.0f);
        zvVar.m(-2.0f);
        zvVar.f(2.83f);
        zvVar.g(10.0f, 8.83f);
        zvVar.b();
        zvVar.i(16.5f, 12.0f);
        zvVar.d(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        zvVar.m(8.05f);
        zvVar.d(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        zvVar.b();
        zvVar.i(14.0f, 3.23f);
        zvVar.m(2.06f);
        zvVar.d(2.89f, 0.86f, 5.0f, 3.54f, 5.0f, 6.71f);
        zvVar.k(-2.11f, 5.85f, -5.0f, 6.71f);
        zvVar.m(2.06f);
        zvVar.d(4.01f, -0.91f, 7.0f, -4.49f, 7.0f, -8.77f);
        zvVar.d(0.0f, -4.28f, -2.99f, -7.86f, -7.0f, -8.77f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }

    public static boolean b(Canvas canvas, float f, float f2, float f3, float f4) {
        return canvas.quickReject(f, f2, f3, f4);
    }

    public static boolean c(Canvas canvas, Path path) {
        return canvas.quickReject(path);
    }

    public static boolean d(Canvas canvas, RectF rectF) {
        return canvas.quickReject(rectF);
    }
}
