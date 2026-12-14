package com.aibrowser.runtime;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xm4 extends ReplacementSpan {
    public Paint.FontMetricsInt k;
    public boolean l;

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.k;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        qp2.m0("fontMetrics");
        throw null;
    }

    public final int b() {
        if (this.l) {
            return 0;
        }
        sl2.b("PlaceholderSpan is not laid out yet.");
        return 0;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        this.l = true;
        paint.getTextSize();
        this.k = paint.getFontMetricsInt();
        if (!(a().descent > a().ascent)) {
            sl2.a("Invalid fontMetrics: line height can not be negative.");
        }
        throw null;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }
}
