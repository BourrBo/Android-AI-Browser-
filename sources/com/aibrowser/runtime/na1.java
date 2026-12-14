package com.aibrowser.runtime;

import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class na1 {
    public static final ThreadLocal b = new ThreadLocal();
    public final TextPaint a;

    public na1() {
        TextPaint textPaint = new TextPaint();
        this.a = textPaint;
        textPaint.setTextSize(10.0f);
    }
}
