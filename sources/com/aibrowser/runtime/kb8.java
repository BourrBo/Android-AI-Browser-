package com.aibrowser.runtime;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kb8 {
    public static boolean a(Canvas canvas, Path path) {
        return canvas.clipOutPath(path);
    }

    public static boolean b(Canvas canvas, float f, float f2, float f3, float f4) {
        return canvas.clipOutRect(f, f2, f3, f4);
    }

    public static boolean c(Canvas canvas, int i, int i2, int i3, int i4) {
        return canvas.clipOutRect(i, i2, i3, i4);
    }

    public static boolean d(Canvas canvas, Rect rect) {
        return canvas.clipOutRect(rect);
    }

    public static boolean e(Canvas canvas, RectF rectF) {
        return canvas.clipOutRect(rectF);
    }

    public static final zs6 f(View view) {
        zs6 zs6Var;
        Object tag = view.getTag(R.id.coil3_request_manager);
        zs6 zs6Var2 = tag instanceof zs6 ? (zs6) tag : null;
        if (zs6Var2 != null) {
            return zs6Var2;
        }
        synchronized (view) {
            try {
                Object tag2 = view.getTag(R.id.coil3_request_manager);
                zs6Var = tag2 instanceof zs6 ? (zs6) tag2 : null;
                if (zs6Var == null) {
                    zs6Var = new zs6();
                    view.addOnAttachStateChangeListener(zs6Var);
                    view.setTag(R.id.coil3_request_manager, zs6Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zs6Var;
    }
}
