package com.aibrowser.runtime;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class me3 implements LineHeightSpan {
    public final float k;
    public final int l;
    public final boolean m;
    public final boolean n;
    public final float o;
    public final int p;
    public int q = Integer.MIN_VALUE;
    public int r = Integer.MIN_VALUE;
    public int s = Integer.MIN_VALUE;
    public int t = Integer.MIN_VALUE;
    public int u;
    public int v;

    public me3(float f, int i, boolean z, boolean z2, float f2, int i2) {
        this.k = f;
        this.l = i;
        this.m = z;
        this.n = z2;
        this.o = f2;
        this.p = i2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            sl2.b("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        double dCeil;
        int i5 = fontMetricsInt.descent;
        int i6 = fontMetricsInt.ascent;
        if (i5 - i6 <= 0) {
            return;
        }
        boolean z = i == 0;
        boolean z2 = i2 == this.l;
        int i7 = this.p;
        boolean z3 = this.n;
        boolean z4 = this.m;
        if (z && z2 && z4 && z3 && i7 != 2) {
            return;
        }
        if (this.q == Integer.MIN_VALUE) {
            int i8 = i5 - i6;
            int iCeil = (int) Math.ceil(this.k);
            int i9 = iCeil - i8;
            if (i7 != 1 || i9 > 0) {
                float fAbs = this.o;
                if (fAbs == -1.0f) {
                    fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                }
                if (i9 <= 0) {
                    dCeil = Math.ceil(i9 * fAbs);
                } else {
                    dCeil = Math.ceil((1.0f - fAbs) * i9);
                }
                int i10 = (int) dCeil;
                int i11 = fontMetricsInt.descent;
                int i12 = i10 + i11;
                this.s = i12;
                int i13 = i12 - iCeil;
                this.r = i13;
                if (i7 == 0 || i9 >= 0) {
                    if (z4) {
                        i13 = fontMetricsInt.ascent;
                    }
                    this.q = i13;
                    if (z3) {
                        i12 = i11;
                    }
                    this.t = i12;
                    this.u = fontMetricsInt.ascent - i13;
                    this.v = i12 - i11;
                } else if (i7 == 2) {
                    int i14 = fontMetricsInt.ascent;
                    this.q = z4 ? Math.max(i14, i13) : Math.min(i14, i13);
                    int i15 = fontMetricsInt.descent;
                    int i16 = this.s;
                    this.t = z3 ? Math.min(i15, i16) : Math.max(i15, i16);
                    this.u = 0;
                    this.v = 0;
                }
            } else {
                int i17 = fontMetricsInt.ascent;
                this.r = i17;
                int i18 = fontMetricsInt.descent;
                this.s = i18;
                this.q = i17;
                this.t = i18;
                this.u = 0;
                this.v = 0;
            }
        }
        fontMetricsInt.ascent = z ? this.q : this.r;
        fontMetricsInt.descent = z2 ? this.t : this.s;
    }
}
