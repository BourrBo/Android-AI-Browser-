package com.aibrowser.runtime;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yc1 implements xc1, zw6 {
    public static final yc1 k = new yc1();
    public static final yc1 l = new yc1();

    @Override // com.aibrowser.runtime.zw6
    public vw6 a(ContextWrapper contextWrapper, xc1 xc1Var) {
        WindowManager windowManager = contextWrapper.isUiContext() ? (WindowManager) contextWrapper.getSystemService(WindowManager.class) : (WindowManager) contextWrapper.getApplicationContext().getSystemService(WindowManager.class);
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return new vw6(bounds, windowManager.getCurrentWindowMetrics().getDensity());
    }

    @Override // com.aibrowser.runtime.xc1
    public float b(Context context) {
        return ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getDensity();
    }
}
