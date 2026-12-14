package com.aibrowser.runtime;

import android.graphics.RectF;
import android.text.GraphemeClusterSegmentFinder;
import android.text.Layout;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u2 {
    public static float a(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getAxisVelocity(i);
    }

    public static int[] b(nb6 nb6Var, RectF rectF, int i, final ik3 ik3Var) {
        return nb6Var.f.getRangeForRect(rectF, i == 1 ? new no(new wx6(nb6Var.f.getText(), nb6Var.k())) : new GraphemeClusterSegmentFinder(nb6Var.f.getText(), nb6Var.a), new Layout.TextInclusionStrategy() { // from class: com.aibrowser.runtime.jg
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) ik3Var.invoke(rectF2, rectF3)).booleanValue();
            }
        });
    }

    public static int c(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i, i2, i3);
    }

    public static int d(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i, i2, i3);
    }

    public static void e(AccessibilityEvent accessibilityEvent, boolean z) {
        accessibilityEvent.setAccessibilityDataSensitive(z);
    }

    public static void f(TextView textView, int i, float f) {
        textView.setLineHeight(i, f);
    }
}
