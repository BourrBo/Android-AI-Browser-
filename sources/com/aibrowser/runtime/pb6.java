package com.aibrowser.runtime;

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pb6 {
    public final ob6 a;
    public final hs3 b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public pb6(ob6 ob6Var, hs3 hs3Var, long j) {
        float lineBaseline;
        this.a = ob6Var;
        this.b = hs3Var;
        this.c = j;
        ArrayList arrayList = hs3Var.h;
        float fH = 0.0f;
        if (arrayList.isEmpty()) {
            lineBaseline = 0.0f;
        } else {
            nb6 nb6Var = ((ih4) arrayList.get(0)).a.d;
            Paint.FontMetricsInt fontMetricsInt = nb6Var.l;
            lineBaseline = nb6Var.h + ((nb6Var.g + (-1) != 0 || fontMetricsInt == null) ? nb6Var.f.getLineBaseline(0) : nb6Var.h(0) - fontMetricsInt.ascent) + 0.0f;
        }
        this.d = lineBaseline;
        if (!arrayList.isEmpty()) {
            ih4 ih4Var = (ih4) is0.N0(arrayList);
            nb6 nb6Var2 = ih4Var.a.d;
            int i = nb6Var2.g - 1;
            Paint.FontMetricsInt fontMetricsInt2 = nb6Var2.l;
            fH = nb6Var2.h + (fontMetricsInt2 != null ? nb6Var2.h(i) - fontMetricsInt2.ascent : nb6Var2.f.getLineBaseline(i)) + 0.0f + ih4Var.f;
        }
        this.e = fH;
        this.f = hs3Var.g;
    }

    public final i55 a(int i) {
        hs3 hs3Var = this.b;
        hs3Var.k(i);
        int length = ((an) hs3Var.a.a).l.length();
        ArrayList arrayList = hs3Var.h;
        ih4 ih4Var = (ih4) arrayList.get(i == length ? arrayList.size() - 1 : hq2.q(i, arrayList));
        return ih4Var.a.d.f.isRtlCharAt(ih4Var.d(i)) ? i55.l : i55.k;
    }

    public final c15 b(int i) {
        float fJ;
        float fJ2;
        float fI;
        float fI2;
        hs3 hs3Var = this.b;
        hs3Var.j(i);
        ArrayList arrayList = hs3Var.h;
        ih4 ih4Var = (ih4) arrayList.get(hq2.q(i, arrayList));
        bh bhVar = ih4Var.a;
        int iD = ih4Var.d(i);
        CharSequence charSequence = bhVar.e;
        if (iD < 0 || iD >= charSequence.length()) {
            sl2.a("offset(" + iD + ") is out of bounds [0," + charSequence.length() + ")");
        }
        nb6 nb6Var = bhVar.d;
        int iF = nb6Var.f(iD);
        float fH = nb6Var.h(iF);
        float fD = nb6Var.d(iF);
        Layout layout = nb6Var.f;
        boolean z = layout.getParagraphDirection(iF) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iD);
        if (!z || zIsRtlCharAt) {
            if (z && zIsRtlCharAt) {
                fI = nb6Var.j(iD, false);
                fI2 = nb6Var.j(iD + 1, true);
            } else if (zIsRtlCharAt) {
                fI = nb6Var.i(iD, false);
                fI2 = nb6Var.i(iD + 1, true);
            } else {
                fJ = nb6Var.j(iD, false);
                fJ2 = nb6Var.j(iD + 1, true);
            }
            float f = fI;
            fJ = fI2;
            fJ2 = f;
        } else {
            fJ = nb6Var.i(iD, false);
            fJ2 = nb6Var.i(iD + 1, true);
        }
        RectF rectF = new RectF(fJ, fH, fJ2, fD);
        return ih4Var.a(new c15(rectF.left, rectF.top + 0.0f, rectF.right, rectF.bottom + 0.0f));
    }

    public final c15 c(int i) {
        hs3 hs3Var = this.b;
        hs3Var.k(i);
        int length = ((an) hs3Var.a.a).l.length();
        ArrayList arrayList = hs3Var.h;
        ih4 ih4Var = (ih4) arrayList.get(i == length ? arrayList.size() - 1 : hq2.q(i, arrayList));
        bh bhVar = ih4Var.a;
        int iD = ih4Var.d(i);
        CharSequence charSequence = bhVar.e;
        nb6 nb6Var = bhVar.d;
        if (iD < 0 || iD > charSequence.length()) {
            sl2.a("offset(" + iD + ") is out of bounds [0," + charSequence.length() + "]");
        }
        float fI = nb6Var.i(iD, false);
        int iF = nb6Var.f(iD);
        return ih4Var.a(new c15(fI, nb6Var.h(iF) + 0.0f, fI, nb6Var.d(iF) + 0.0f));
    }

    public final boolean d() {
        long j = this.c;
        float f = (int) (j >> 32);
        hs3 hs3Var = this.b;
        return f < hs3Var.d || hs3Var.c || ((float) ((int) (j & 4294967295L))) < hs3Var.e;
    }

    public final float e(int i, boolean z) {
        hs3 hs3Var = this.b;
        hs3Var.k(i);
        int length = ((an) hs3Var.a.a).l.length();
        ArrayList arrayList = hs3Var.h;
        ih4 ih4Var = (ih4) arrayList.get(i == length ? arrayList.size() - 1 : hq2.q(i, arrayList));
        bh bhVar = ih4Var.a;
        int iD = ih4Var.d(i);
        nb6 nb6Var = bhVar.d;
        return z ? nb6Var.i(iD, false) : nb6Var.j(iD, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pb6) {
            pb6 pb6Var = (pb6) obj;
            if (this.a.equals(pb6Var.a) && this.b == pb6Var.b && eo2.a(this.c, pb6Var.c) && this.d == pb6Var.d && this.e == pb6Var.e && this.f.equals(pb6Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final float f(int i) {
        hs3 hs3Var = this.b;
        hs3Var.l(i);
        ArrayList arrayList = hs3Var.h;
        ih4 ih4Var = (ih4) arrayList.get(hq2.r(i, arrayList));
        bh bhVar = ih4Var.a;
        int i2 = i - ih4Var.d;
        nb6 nb6Var = bhVar.d;
        return nb6Var.f.getLineLeft(i2) + (i2 == nb6Var.g + (-1) ? nb6Var.j : 0.0f);
    }

    public final float g(int i) {
        hs3 hs3Var = this.b;
        hs3Var.l(i);
        ArrayList arrayList = hs3Var.h;
        ih4 ih4Var = (ih4) arrayList.get(hq2.r(i, arrayList));
        bh bhVar = ih4Var.a;
        int i2 = i - ih4Var.d;
        nb6 nb6Var = bhVar.d;
        return nb6Var.f.getLineRight(i2) + (i2 == nb6Var.g + (-1) ? nb6Var.k : 0.0f);
    }

    public final int h(int i) {
        hs3 hs3Var = this.b;
        hs3Var.l(i);
        ArrayList arrayList = hs3Var.h;
        ih4 ih4Var = (ih4) arrayList.get(hq2.r(i, arrayList));
        bh bhVar = ih4Var.a;
        return bhVar.d.f.getLineStart(i - ih4Var.d) + ih4Var.b;
    }

    public final int hashCode() {
        return this.f.hashCode() + l8.b(this.e, l8.b(this.d, gt2.g(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31), 31);
    }

    public final i55 i(int i) {
        hs3 hs3Var = this.b;
        hs3Var.k(i);
        int length = ((an) hs3Var.a.a).l.length();
        ArrayList arrayList = hs3Var.h;
        ih4 ih4Var = (ih4) arrayList.get(i == length ? arrayList.size() - 1 : hq2.q(i, arrayList));
        bh bhVar = ih4Var.a;
        int iD = ih4Var.d(i);
        nb6 nb6Var = bhVar.d;
        return nb6Var.f.getParagraphDirection(nb6Var.f(iD)) == 1 ? i55.k : i55.l;
    }

    public final gh j(int i, int i2) {
        hs3 hs3Var = this.b;
        an anVar = (an) hs3Var.a.a;
        if (i < 0 || i > i2 || i2 > anVar.l.length()) {
            int length = anVar.l.length();
            StringBuilder sbQ = ps4.q("Start(", i, ") or End(", i2, ") is out of range [0..");
            sbQ.append(length);
            sbQ.append("), or start > end!");
            sl2.a(sbQ.toString());
        }
        if (i == i2) {
            return ih.a();
        }
        gh ghVarA = ih.a();
        hq2.t(hs3Var.h, fo2.d(i, i2), new wm2(ghVarA, i, i2, (byte) 1));
        return ghVarA;
    }

    public final long k(int i) {
        hs3 hs3Var = this.b;
        hs3Var.k(i);
        int length = ((an) hs3Var.a.a).l.length();
        ArrayList arrayList = hs3Var.h;
        ih4 ih4Var = (ih4) arrayList.get(i == length ? arrayList.size() - 1 : hq2.q(i, arrayList));
        bh bhVar = ih4Var.a;
        int iD = ih4Var.d(i);
        uq uqVarK = bhVar.d.k();
        return ih4Var.b(fo2.d(ac8.c(iD, uqVarK), ac8.b(iD, uqVarK)), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + eo2.b(this.c) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ")";
    }
}
