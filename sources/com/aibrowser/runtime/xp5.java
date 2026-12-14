package com.aibrowser.runtime;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xp5 extends CharacterStyle implements UpdateAppearance {
    public final wp5 k;
    public final float l;
    public final hi4 m = ip2.A(new kt5(9205357640488583168L));
    public final pd1 n = zv5.b(new p73(this, (byte) 18));

    public xp5(wp5 wp5Var, float f) {
        this.k = wp5Var;
        this.l = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        i78.b(textPaint, this.l);
        textPaint.setShader((Shader) this.n.getValue());
    }
}
