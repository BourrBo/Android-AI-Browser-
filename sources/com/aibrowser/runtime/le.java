package com.aibrowser.runtime;

import android.app.Notification;
import android.content.Context;
import android.graphics.Path;
import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.DisplayCutout;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import android.widget.EdgeEffect;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class le {
    public static EdgeEffect a(Context context) {
        try {
            return new EdgeEffect(context, null);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    public static void b(ne neVar, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        pm5 pm5Var;
        nm5 nm5Var;
        k82 k82Var;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            long jKeyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse viewTranslationResponseN = de.n(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseN != null && (value = viewTranslationResponseN.getValue("android:text")) != null && (text = value.getText()) != null && (pm5Var = (pm5) neVar.d().b((int) jKeyAt)) != null && (nm5Var = pm5Var.a) != null) {
                Object objG = nm5Var.d.k.g(gm5.l);
                if (objG == null) {
                    objG = null;
                }
                q2 q2Var = (q2) objG;
                if (q2Var != null && (k82Var = (k82) q2Var.b) != null) {
                }
            }
        }
    }

    public static Path c(DisplayCutout displayCutout) {
        return displayCutout.getCutoutPath();
    }

    public static float d(EdgeEffect edgeEffect) {
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public static void e(ne neVar, long[] jArr, Consumer consumer) {
        nm5 nm5Var;
        for (long j : jArr) {
            pm5 pm5Var = (pm5) neVar.d().b((int) j);
            if (pm5Var != null && (nm5Var = pm5Var.a) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(neVar.k.getAutofillId(), nm5Var.f);
                Object objG = nm5Var.d.k.g(rm5.C);
                if (objG == null) {
                    objG = null;
                }
                List list = (List) objG;
                if (list != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new an(bg3.a(list, "\n", null, 62))));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    public static float f(EdgeEffect edgeEffect, float f, float f2) {
        try {
            return edgeEffect.onPullDistance(f, f2);
        } catch (Throwable unused) {
            edgeEffect.onPull(f, f2);
            return 0.0f;
        }
    }

    public static void g(ne neVar, LongSparseArray longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (qp2.o(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            b(neVar, longSparseArray);
        } else {
            neVar.k.post(new ke(neVar, longSparseArray, (byte) 0));
        }
    }

    public static void h(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }
}
