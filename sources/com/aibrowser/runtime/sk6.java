package com.aibrowser.runtime;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sk6 extends ReplacementSpan {
    public final rk6 l;
    public TextPaint o;
    public final Paint.FontMetricsInt k = new Paint.FontMetricsInt();
    public short m = -1;
    public float n = 1.0f;

    public sk6(rk6 rk6Var) {
        et2.l("rasterizer cannot be null", rk6Var);
        this.l = rk6Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.o;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.o = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            characterStyle.updateDrawState(textPaint);
                        }
                    }
                } else if (paint instanceof TextPaint) {
                    textPaint = (TextPaint) paint;
                }
            } else if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f, i3, f + this.m, i5, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        fp1.a().getClass();
        float f2 = i4;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        rk6 rk6Var = this.l;
        u51 u51Var = rk6Var.b;
        Typeface typeface = (Typeface) u51Var.n;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) u51Var.l, rk6Var.a * 2, 2, f, f2, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.k;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        rk6 rk6Var = this.l;
        ro3 ro3VarB = rk6Var.b();
        int iA = ro3VarB.a(14);
        this.n = fAbs / (iA != 0 ? ((ByteBuffer) ro3VarB.n).getShort(iA + ro3VarB.k) : (short) 0);
        ro3 ro3VarB2 = rk6Var.b();
        int iA2 = ro3VarB2.a(14);
        if (iA2 != 0) {
            ((ByteBuffer) ro3VarB2.n).getShort(iA2 + ro3VarB2.k);
        }
        ro3 ro3VarB3 = rk6Var.b();
        int iA3 = ro3VarB3.a(12);
        short s = (short) ((iA3 != 0 ? ((ByteBuffer) ro3VarB3.n).getShort(iA3 + ro3VarB3.k) : (short) 0) * this.n);
        this.m = s;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}
