package com.aibrowser.runtime;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bn1 extends CharacterStyle implements UpdateAppearance {
    public final an1 k;

    public bn1(an1 an1Var) {
        this.k = an1Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            yy1 yy1Var = yy1.a;
            an1 an1Var = this.k;
            if (qp2.o(an1Var, yy1Var)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(an1Var instanceof r06)) {
                bv1.p();
                return;
            }
            textPaint.setStyle(Paint.Style.STROKE);
            r06 r06Var = (r06) an1Var;
            textPaint.setStrokeWidth(r06Var.a);
            textPaint.setStrokeMiter(r06Var.b);
            int i = r06Var.d;
            if (i == 0) {
                join = Paint.Join.MITER;
            } else if (i == 1) {
                join = Paint.Join.ROUND;
            } else {
                join = i == 2 ? Paint.Join.BEVEL : Paint.Join.MITER;
            }
            textPaint.setStrokeJoin(join);
            int i2 = r06Var.c;
            if (i2 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i2 == 1) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = i2 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
            }
            textPaint.setStrokeCap(cap);
            textPaint.setPathEffect(null);
        }
    }
}
