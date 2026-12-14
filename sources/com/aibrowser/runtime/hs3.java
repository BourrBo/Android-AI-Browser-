package com.aibrowser.runtime;

import android.text.Layout;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hs3 {
    public final s00 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    public hs3(s00 s00Var, long j, int i, int i2) {
        boolean z;
        int iG;
        this.a = s00Var;
        this.b = i;
        if (tz0.j(j) != 0 || tz0.i(j) != 0) {
            sl2.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) s00Var.e;
        int size = arrayList2.size();
        int i3 = 0;
        float f = 0.0f;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                z = false;
                break;
            }
            jh4 jh4Var = (jh4) arrayList2.get(i4);
            fh fhVar = jh4Var.a;
            int iH = tz0.h(j);
            if (tz0.c(j)) {
                iG = tz0.g(j) - ((int) Math.ceil(f));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                iG = tz0.g(j);
            }
            bh bhVarA = tk7.a(fhVar, uz0.b(0, iH, 0, iG, 5), this.b - i3, i2);
            nb6 nb6Var = bhVarA.d;
            float f2 = f + bhVarA.f;
            int i5 = i3 + nb6Var.g;
            arrayList.add(new ih4(bhVarA, jh4Var.b, jh4Var.c, i3, i5, f, f2));
            if (nb6Var.d || (i5 == this.b && i4 != qp2.Q((ArrayList) this.a.e))) {
                z = true;
                i3 = i5;
                f = f2;
                break;
            } else {
                i4++;
                i3 = i5;
                f = f2;
            }
        }
        this.e = f;
        this.f = i3;
        this.c = z;
        this.h = arrayList;
        this.d = tz0.h(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            ih4 ih4Var = (ih4) arrayList.get(i6);
            List list = ih4Var.a.g;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i7 = 0; i7 < size3; i7++) {
                c15 c15Var = (c15) list.get(i7);
                arrayList4.add(c15Var != null ? ih4Var.a(c15Var) : null);
            }
            ns0.s0(arrayList3, arrayList4);
        }
        if (arrayList3.size() < ((List) this.a.b).size()) {
            int size4 = ((List) this.a.b).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i8 = 0; i8 < size4; i8++) {
                arrayList5.add(null);
            }
            arrayList3 = is0.T0(arrayList3, arrayList5);
        }
        this.g = arrayList3;
    }

    public static void i(hs3 hs3Var, pl0 pl0Var, long j, yp5 yp5Var, d76 d76Var, an1 an1Var) {
        pl0Var.e();
        ArrayList arrayList = hs3Var.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ih4 ih4Var = (ih4) arrayList.get(i);
            ih4Var.a.e(pl0Var, j, yp5Var, d76Var, an1Var);
            pl0Var.n(0.0f, ih4Var.a.f);
        }
        pl0Var.p();
    }

    public final void a(long j, float[] fArr) {
        j(zb6.g(j));
        k(zb6.f(j));
        k15 k15Var = new k15();
        k15Var.k = 0;
        hq2.t(this.h, j, new k60(j, fArr, k15Var, new j15()));
    }

    public final float b(int i) {
        l(i);
        ArrayList arrayList = this.h;
        ih4 ih4Var = (ih4) arrayList.get(hq2.r(i, arrayList));
        bh bhVar = ih4Var.a;
        return bhVar.d.d(i - ih4Var.d) + ih4Var.f;
    }

    public final int c(int i, boolean z) {
        int iE;
        l(i);
        ArrayList arrayList = this.h;
        ih4 ih4Var = (ih4) arrayList.get(hq2.r(i, arrayList));
        bh bhVar = ih4Var.a;
        int i2 = i - ih4Var.d;
        nb6 nb6Var = bhVar.d;
        if (z) {
            Layout layout = nb6Var.f;
            ThreadLocal threadLocal = sb6.a;
            if (layout.getEllipsisCount(i2) <= 0 || nb6Var.b != TextUtils.TruncateAt.END) {
                s00 s00VarC = nb6Var.c();
                Layout layout2 = (Layout) s00VarC.a;
                iE = s00VarC.k(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                iE = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            iE = nb6Var.e(i2);
        }
        return iE + ih4Var.b;
    }

    public final int d(int i) {
        int iQ;
        int length = ((an) this.a.a).l.length();
        ArrayList arrayList = this.h;
        if (i >= length) {
            iQ = arrayList.size() - 1;
        } else {
            iQ = i < 0 ? 0 : hq2.q(i, arrayList);
        }
        ih4 ih4Var = (ih4) arrayList.get(iQ);
        return ih4Var.a.d.f(ih4Var.d(i)) + ih4Var.d;
    }

    public final int e(float f) {
        int lineForVertical;
        ArrayList arrayList = this.h;
        ih4 ih4Var = (ih4) arrayList.get(hq2.s(arrayList, f));
        int i = ih4Var.c - ih4Var.b;
        int i2 = ih4Var.d;
        if (i == 0) {
            return i2;
        }
        bh bhVar = ih4Var.a;
        float f2 = f - ih4Var.f;
        nb6 nb6Var = bhVar.d;
        int i3 = (int) (f2 - 0.0f);
        int i4 = nb6Var.g;
        if (i4 <= 0) {
            lineForVertical = 0;
        } else {
            lineForVertical = nb6Var.f.getLineForVertical(i3 - nb6Var.h);
            int i5 = i4 - 1;
            if (lineForVertical > i5) {
                lineForVertical = i5;
            }
        }
        return lineForVertical + i2;
    }

    public final float f(int i) {
        l(i);
        ArrayList arrayList = this.h;
        ih4 ih4Var = (ih4) arrayList.get(hq2.r(i, arrayList));
        bh bhVar = ih4Var.a;
        return bhVar.d.h(i - ih4Var.d) + ih4Var.f;
    }

    public final int g(long j) {
        int offsetForHorizontal;
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        ArrayList arrayList = this.h;
        ih4 ih4Var = (ih4) arrayList.get(hq2.s(arrayList, fIntBitsToFloat));
        int i2 = ih4Var.c;
        int i3 = ih4Var.b;
        if (i2 - i3 == 0) {
            return i3;
        }
        bh bhVar = ih4Var.a;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat(i) - ih4Var.f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        nb6 nb6Var = bhVar.d;
        int iIntBitsToFloat = (int) (Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits)) - 0.0f);
        Layout layout = nb6Var.f;
        int lineForVertical = layout.getLineForVertical(iIntBitsToFloat - nb6Var.h);
        if (lineForVertical >= nb6Var.g) {
            offsetForHorizontal = layout.getText().length();
        } else {
            offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, (nb6Var.b(lineForVertical) * (-1.0f)) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
        }
        return offsetForHorizontal + i3;
    }

    public final long h(c15 c15Var, int i, b35 b35Var) {
        long jB;
        long j;
        float f = c15Var.b;
        ArrayList arrayList = this.h;
        int iS = hq2.s(arrayList, f);
        float f2 = ((ih4) arrayList.get(iS)).g;
        float f3 = c15Var.d;
        if (f2 >= f3 || iS == arrayList.size() - 1) {
            ih4 ih4Var = (ih4) arrayList.get(iS);
            return ih4Var.b(ih4Var.a.b(ih4Var.c(c15Var), i, b35Var), true);
        }
        int iS2 = hq2.s(arrayList, f3);
        long jB2 = zb6.b;
        while (true) {
            jB = zb6.b;
            if (!zb6.c(jB2, jB) || iS > iS2) {
                break;
            }
            ih4 ih4Var2 = (ih4) arrayList.get(iS);
            jB2 = ih4Var2.b(ih4Var2.a.b(ih4Var2.c(c15Var), i, b35Var), true);
            iS++;
        }
        if (zb6.c(jB2, jB)) {
            return jB;
        }
        while (true) {
            j = zb6.b;
            if (!zb6.c(jB, j) || iS > iS2) {
                break;
            }
            ih4 ih4Var3 = (ih4) arrayList.get(iS2);
            jB = ih4Var3.b(ih4Var3.a.b(ih4Var3.c(c15Var), i, b35Var), true);
            iS2--;
        }
        return zb6.c(jB, j) ? jB2 : fo2.d((int) (jB2 >> 32), (int) (4294967295L & jB));
    }

    public final void j(int i) {
        an anVar = (an) this.a.a;
        if (i < 0 || i >= anVar.l.length()) {
            sl2.a("offset(" + i + ") is out of bounds [0, " + anVar.l.length() + ")");
        }
    }

    public final void k(int i) {
        an anVar = (an) this.a.a;
        if (i < 0 || i > anVar.l.length()) {
            sl2.a("offset(" + i + ") is out of bounds [0, " + anVar.l.length() + "]");
        }
    }

    public final void l(int i) {
        boolean z = false;
        int i2 = this.f;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        sl2.a("lineIndex(" + i + ") is out of bounds [0, " + i2 + ")");
    }
}
