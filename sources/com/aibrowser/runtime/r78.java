package com.aibrowser.runtime;

import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r78 {
    public static final h56 a(nm nmVar, ji6 ji6Var, Object obj, Object obj2, Object obj3) {
        return new h56(nmVar, ji6Var, obj, obj2, (tm) ji6Var.a.A(obj3));
    }

    public static final long b(h56 h56Var) {
        return h56Var.b() / 1000000;
    }

    public static void c(TextView textView, int i) {
        if (i < 0) {
            zu3.m();
            return;
        }
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }
}
