package com.aibrowser.runtime;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nb6 {
    public final TextPaint a;
    public final TextUtils.TruncateAt b;
    public final boolean c;
    public final boolean d;
    public uq e;
    public final Layout f;
    public final int g;
    public final int h;
    public final int i;
    public final float j;
    public final float k;
    public final Paint.FontMetricsInt l;
    public final int m;
    public final me3[] n;
    public final Rect o = new Rect();
    public s00 p;

    /* JADX WARN: Code duplicated, block: B:114:0x020a  */
    /* JADX WARN: Code duplicated, block: B:115:0x020c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0211  */
    /* JADX WARN: Code duplicated, block: B:118:0x0213  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r25v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public nb6(CharSequence charSequence, float f, lj ljVar, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, u53 u53Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        int i9;
        Layout layoutO;
        boolean z2;
        int i10;
        me3[] me3VarArr;
        int i11;
        int i12;
        long jA;
        int i13;
        long j;
        char c;
        int i14;
        long jA2;
        int i15;
        int i16;
        long jA3;
        ?? r9;
        boolean zIsFallbackLineSpacingEnabled;
        int topPadding;
        boolean zIsFallbackLineSpacingEnabled2;
        int i17;
        Paint.FontMetricsInt fontMetricsInt;
        boolean z3;
        ?? r12;
        me3 me3Var;
        me3 me3Var2;
        int i18;
        this.a = ljVar;
        this.b = truncateAt;
        this.c = z;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicB = sb6.b(i2);
        Layout.Alignment alignment = c66.a;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : c66.b : c66.a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z4 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, x10.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        boolean z5 = z4;
        try {
            BoringLayout.Metrics metricsA = u53Var.a();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            if (metricsA == null || u53Var.c() > f || z5) {
                textDirectionHeuristic = textDirectionHeuristicB;
                i9 = i3;
                layoutO = qu2.o(charSequence, ljVar, iCeil, charSequence.length(), textDirectionHeuristic, alignment2, i9, truncateAt, (int) Math.ceil(d), i8, z, i4, i5, i6, i7);
                z2 = false;
            } else {
                if (iCeil < 0) {
                    sl2.a("negative width");
                }
                if (iCeil < 0) {
                    sl2.a("negative ellipsized width");
                }
                layoutO = Build.VERSION.SDK_INT >= 33 ? b5.b(charSequence, ljVar, iCeil, alignment2, metricsA, z, truncateAt, iCeil) : s98.b(charSequence, ljVar, iCeil, alignment2, metricsA, z, truncateAt, iCeil);
                textDirectionHeuristic = textDirectionHeuristicB;
                i9 = i3;
                z2 = true;
            }
            this.f = layoutO;
            Trace.endSection();
            int iMin = Math.min(layoutO.getLineCount(), i9);
            this.g = iMin;
            int i19 = iMin - 1;
            this.d = iMin >= i9 && (layoutO.getEllipsisCount(i19) > 0 || layoutO.getLineEnd(i19) != charSequence.length());
            if (layoutO.getText() instanceof Spanned) {
                CharSequence text = layoutO.getText();
                text.getClass();
                if (et2.C((Spanned) text, me3.class) || layoutO.getText().length() <= 0) {
                    CharSequence text2 = layoutO.getText();
                    text2.getClass();
                    i10 = 0;
                    me3VarArr = (me3[]) ((Spanned) text2).getSpans(0, layoutO.getText().length(), me3.class);
                } else {
                    me3VarArr = null;
                    i10 = 0;
                }
            } else {
                me3VarArr = null;
                i10 = 0;
            }
            this.n = me3VarArr;
            if (me3VarArr == null || (me3Var2 = (me3) ix.K0(me3VarArr)) == null) {
                i11 = 2;
                i12 = i10;
            } else {
                if (me3Var2.m) {
                    i11 = 2;
                    i18 = me3Var2.p == 2 ? 1 : i18;
                    i12 = i18;
                } else {
                    i11 = 2;
                }
                i18 = i10;
                i12 = i18;
            }
            int i20 = (me3VarArr == null || (me3Var = (me3) ix.K0(me3VarArr)) == null || !me3Var.n || me3Var.p != i11) ? i10 : 1;
            if (i12 == 0 || i20 == 0) {
                jA = sb6.b;
                if (z) {
                    i13 = 33;
                } else {
                    if (z2) {
                        BoringLayout boringLayout = (BoringLayout) layoutO;
                        i13 = 33;
                        if (Build.VERSION.SDK_INT >= 33) {
                            zIsFallbackLineSpacingEnabled2 = boringLayout.isFallbackLineSpacingEnabled();
                        } else {
                            r9 = i10;
                        }
                    } else {
                        i13 = 33;
                        StaticLayout staticLayout = (StaticLayout) layoutO;
                        if (Build.VERSION.SDK_INT >= 33) {
                            zIsFallbackLineSpacingEnabled = staticLayout.isFallbackLineSpacingEnabled();
                        } else {
                            r9 = 1;
                        }
                    }
                    if (r9 == 0) {
                        r9 = zIsFallbackLineSpacingEnabled;
                        TextPaint paint = layoutO.getPaint();
                        CharSequence text3 = layoutO.getText();
                        c = ' ';
                        j = 4294967295L;
                        Rect rectA = ok7.a(paint, text3, layoutO.getLineStart(i10), layoutO.getLineEnd(i10));
                        int lineAscent = layoutO.getLineAscent(i10);
                        int i21 = rectA.top;
                        if (i21 < lineAscent) {
                            r9 = zIsFallbackLineSpacingEnabled2;
                            topPadding = lineAscent - i21;
                        } else {
                            r9 = zIsFallbackLineSpacingEnabled2;
                            topPadding = layoutO.getTopPadding();
                        }
                        i14 = 1;
                        rectA = iMin != 1 ? ok7.a(paint, text3, layoutO.getLineStart(i19), layoutO.getLineEnd(i19)) : rectA;
                        int lineDescent = layoutO.getLineDescent(i19);
                        int i22 = rectA.bottom;
                        int bottomPadding = i22 > lineDescent ? i22 - lineDescent : layoutO.getBottomPadding();
                        jA2 = (topPadding == 0 && bottomPadding == 0) ? jA2 : sb6.a(topPadding, bottomPadding);
                        if (i12 != 0) {
                            i15 = i10;
                        } else {
                            i15 = (int) (jA2 >> c);
                        }
                        if (i20 != 0) {
                            i16 = i10;
                        } else {
                            i16 = (int) (jA2 & j);
                        }
                        jA3 = sb6.a(i15, i16);
                    }
                    jA2 = jA;
                    if (i12 != 0) {
                        i15 = i10;
                    } else {
                        i15 = (int) (jA2 >> c);
                    }
                    if (i20 != 0) {
                        i16 = i10;
                    } else {
                        i16 = (int) (jA2 & j);
                    }
                    jA3 = sb6.a(i15, i16);
                }
                r9 = zIsFallbackLineSpacingEnabled;
                r9 = zIsFallbackLineSpacingEnabled2;
                c = ' ';
                j = 4294967295L;
                i14 = 1;
                jA2 = jA;
                if (i12 != 0) {
                    i15 = i10;
                } else {
                    i15 = (int) (jA2 >> c);
                }
                if (i20 != 0) {
                    i16 = i10;
                } else {
                    i16 = (int) (jA2 & j);
                }
                jA3 = sb6.a(i15, i16);
            } else {
                jA3 = sb6.b;
                jA = jA3;
                c = ' ';
                j = 4294967295L;
                i13 = 33;
                i14 = 1;
            }
            if (me3VarArr != null) {
                int length2 = me3VarArr.length;
                int iMax = i10;
                int iMax2 = iMax;
                for (int i23 = iMax2; i23 < length2; i23++) {
                    me3 me3Var3 = me3VarArr[i23];
                    int i24 = me3Var3.u;
                    iMax = i24 < 0 ? Math.max(iMax, Math.abs(i24)) : iMax;
                    int i25 = me3Var3.v;
                    if (i25 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i25));
                    }
                }
                jA = (iMax == 0 && iMax2 == 0) ? sb6.b : sb6.a(iMax, iMax2);
            }
            this.h = Math.max((int) (jA3 >> c), (int) (jA >> c));
            this.i = Math.max((int) (jA3 & j), (int) (jA & j));
            TextPaint textPaint = this.a;
            me3[] me3VarArr2 = this.n;
            int i26 = this.g - i14;
            Layout layout = this.f;
            if (layout.getLineStart(i26) != layout.getLineEnd(i26) || me3VarArr2 == null || me3VarArr2.length == 0) {
                i17 = i10;
                fontMetricsInt = null;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                me3 me3Var4 = (me3) ix.J0(me3VarArr2);
                int length3 = spannableString.length();
                if (i26 == 0 || !(z3 = me3Var4.n)) {
                    boolean z6 = me3Var4.n;
                    z3 = z6 ? 1 : 0;
                    r12 = z6;
                } else {
                    r12 = i10;
                }
                spannableString.setSpan(new me3(me3Var4.k, length3, r12, z3, me3Var4.o, me3Var4.p), i10, spannableString.length(), i13);
                i17 = i10;
                StaticLayout staticLayoutO = qu2.o(spannableString, textPaint, Integer.MAX_VALUE, spannableString.length(), textDirectionHeuristic, n53.a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.c, 0, 0, 0, 0);
                fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutO.getLineAscent(i17);
                fontMetricsInt.descent = staticLayoutO.getLineDescent(i17);
                fontMetricsInt.top = staticLayoutO.getLineTop(i17);
                fontMetricsInt.bottom = staticLayoutO.getLineBottom(i17);
            }
            this.m = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) g(i19)) : i17;
            this.l = fontMetricsInt;
            Layout layout2 = this.f;
            this.j = qp2.N(layout2, i19, layout2.getPaint());
            Layout layout3 = this.f;
            this.k = qp2.O(layout3, i19, layout3.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z = this.d;
        Layout layout = this.f;
        return (z ? layout.getLineBottom(this.g - 1) : layout.getHeight()) + this.h + this.i + this.m;
    }

    public final float b(int i) {
        if (i == this.g - 1) {
            return this.j + this.k;
        }
        return 0.0f;
    }

    public final s00 c() {
        s00 s00Var = this.p;
        if (s00Var != null) {
            return s00Var;
        }
        s00 s00Var2 = new s00(this.f);
        this.p = s00Var2;
        return s00Var2;
    }

    public final float d(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.g;
        int i3 = i2 - 1;
        Layout layout = this.f;
        if (i != i3 || (fontMetricsInt = this.l) == null) {
            return this.h + layout.getLineBottom(i) + (i == i2 + (-1) ? this.i : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    public final int e(int i) {
        ThreadLocal threadLocal = sb6.a;
        Layout layout = this.f;
        return (layout.getEllipsisCount(i) <= 0 || this.b != TextUtils.TruncateAt.END) ? layout.getLineEnd(i) : layout.getText().length();
    }

    public final int f(int i) {
        int i2 = this.g;
        if (i2 <= 0) {
            return 0;
        }
        int lineForOffset = this.f.getLineForOffset(i);
        int i3 = i2 - 1;
        return lineForOffset > i3 ? i3 : lineForOffset;
    }

    public final float g(int i) {
        return d(i) - h(i);
    }

    public final float h(int i) {
        return this.f.getLineTop(i) + (i == 0 ? 0 : this.h);
    }

    public final float i(int i, boolean z) {
        return b(f(i)) + c().h(i, true, z);
    }

    public final float j(int i, boolean z) {
        return b(f(i)) + c().h(i, false, z);
    }

    public final uq k() {
        uq uqVar = this.e;
        if (uqVar != null) {
            return uqVar;
        }
        Layout layout = this.f;
        uq uqVar2 = new uq(layout.getText(), layout.getText().length(), this.a.getTextLocale());
        this.e = uqVar2;
        return uqVar2;
    }
}
