package com.aibrowser.runtime;

import android.view.DisplayCutout;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cg8 {
    public static List a(DisplayCutout displayCutout) {
        return displayCutout.getBoundingRects();
    }

    public static int b(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    public static int c(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    public static int d(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    public static int e(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }
}
