package com.aibrowser.runtime;

import android.graphics.RectF;
import android.text.Layout;
import java.text.Bidi;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e78 {
    public static final float a(int i, int i2, float[] fArr) {
        return fArr[((i - i2) * 2) + 1];
    }

    public static final int[] b(nb6 nb6Var, Layout layout, s00 s00Var, RectF rectF, int i, ik3 ik3Var) {
        int i2;
        zj5 wx6Var = i == 1 ? new wx6(nb6Var.f.getText(), nb6Var.k()) : new ba1(nb6Var.f.getText(), nb6Var.a, (byte) 23);
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > nb6Var.d(lineForVertical) && (lineForVertical = lineForVertical + 1) >= nb6Var.g) {
            return null;
        }
        int i3 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < nb6Var.h(0)) {
            return null;
        }
        int iC = c(nb6Var, layout, s00Var, i3, rectF, wx6Var, ik3Var, true);
        while (true) {
            i2 = i3;
            if (iC != -1 || i2 >= lineForVertical2) {
                break;
            }
            i3 = i2 + 1;
            iC = c(nb6Var, layout, s00Var, i3, rectF, wx6Var, ik3Var, true);
        }
        if (iC == -1) {
            return null;
        }
        int iC2 = c(nb6Var, layout, s00Var, lineForVertical2, rectF, wx6Var, ik3Var, false);
        while (iC2 == -1 && i2 < lineForVertical2) {
            int i4 = lineForVertical2 - 1;
            iC2 = c(nb6Var, layout, s00Var, i4, rectF, wx6Var, ik3Var, false);
            lineForVertical2 = i4;
        }
        if (iC2 == -1) {
            return null;
        }
        return new int[]{wx6Var.h(iC + 1), wx6Var.i(iC2 - 1)};
    }

    /* JADX WARN: Code duplicated, block: B:144:0x025e A[EDGE_INSN: B:144:0x025e->B:171:0x02ba BREAK  A[LOOP:5: B:154:0x027a->B:206:0x027a]] */
    /* JADX WARN: Code duplicated, block: B:86:0x01a6  */
    public static final int c(nb6 nb6Var, Layout layout, s00 s00Var, int i, RectF rectF, zj5 zj5Var, ik3 ik3Var, boolean z) {
        r53[] r53VarArr;
        r53[] r53VarArr2;
        int i2;
        int i3;
        int i4;
        int i5;
        int iH;
        Bidi bidiCreateLineBidi;
        float fA;
        float fA2;
        float fA3;
        int lineTop = layout.getLineTop(i);
        int lineBottom = layout.getLineBottom(i);
        int lineStart = layout.getLineStart(i);
        int lineEnd = layout.getLineEnd(i);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i6 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i6];
        Layout layout2 = nb6Var.f;
        int lineStart2 = layout2.getLineStart(i);
        int iE = nb6Var.e(i);
        if (i6 < (iE - lineStart2) * 2) {
            sl2.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        ig2 ig2Var = new ig2(nb6Var);
        boolean z2 = false;
        boolean z3 = layout2.getParagraphDirection(i) == 1;
        int i7 = 0;
        while (lineStart2 < iE) {
            boolean zIsRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z3 && !zIsRtlCharAt) {
                fA = ig2Var.a(lineStart2, z2, z2, true);
                fA3 = ig2Var.a(lineStart2 + 1, true, true, true);
            } else if (z3 && zIsRtlCharAt) {
                fA3 = ig2Var.a(lineStart2, false, false, false);
                fA = ig2Var.a(lineStart2 + 1, true, true, false);
            } else {
                if (zIsRtlCharAt) {
                    fA2 = ig2Var.a(lineStart2, false, false, true);
                    fA = ig2Var.a(lineStart2 + 1, true, true, true);
                } else {
                    fA = ig2Var.a(lineStart2, false, false, false);
                    fA2 = ig2Var.a(lineStart2 + 1, true, true, false);
                }
                fA3 = fA2;
            }
            fArr[i7] = fA;
            fArr[i7 + 1] = fA3;
            i7 += 2;
            lineStart2++;
            z3 = z3;
            z2 = false;
        }
        Layout layout3 = (Layout) s00Var.a;
        int lineStart3 = layout3.getLineStart(i);
        int lineEnd2 = layout3.getLineEnd(i);
        int i8 = s00Var.i(lineStart3, false);
        int iJ = s00Var.j(i8);
        int i9 = lineStart3 - iJ;
        int i10 = lineEnd2 - iJ;
        Bidi bidiE = s00Var.e(i8);
        if (bidiE == null || (bidiCreateLineBidi = bidiE.createLineBidi(i9, i10)) == null) {
            r53VarArr = new r53[]{new r53(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = bidiCreateLineBidi.getRunCount();
            r53VarArr = new r53[runCount];
            int i11 = 0;
            while (i11 < runCount) {
                int i12 = runCount;
                r53VarArr[i11] = new r53(bidiCreateLineBidi.getRunStart(i11) + lineStart3, bidiCreateLineBidi.getRunLimit(i11) + lineStart3, bidiCreateLineBidi.getRunLevel(i11) % 2 == 1);
                i11++;
                runCount = i12;
            }
        }
        wn2 yn2Var = z ? new yn2(0, r53VarArr.length - 1, 1) : new wn2(r53VarArr.length - 1, 0, -1);
        int i13 = yn2Var.k;
        int i14 = yn2Var.l;
        int i15 = yn2Var.m;
        if ((i15 <= 0 || i13 > i14) && (i15 >= 0 || i14 > i13)) {
            return -1;
        }
        while (true) {
            r53 r53Var = r53VarArr[i13];
            boolean z4 = r53Var.c;
            int iB = r53Var.a;
            int iF = r53Var.b;
            float f = z4 ? fArr[((iF - 1) - lineStart) * 2] : fArr[(iB - lineStart) * 2];
            float fA4 = z4 ? a(iB, lineStart, fArr) : a(iF - 1, lineStart, fArr);
            float f2 = rectF.left;
            int i16 = i15;
            if (!z) {
                r53VarArr2 = r53VarArr;
                if (fA4 < f2) {
                    iF = -1;
                    break;
                }
                float f3 = rectF.right;
                if (f <= f3) {
                    if ((z4 || f3 < fA4) && (!z4 || f2 > f)) {
                        int i17 = iF;
                        int i18 = iB;
                        while (i17 - i18 > 1) {
                            int i19 = (i17 + i18) / 2;
                            float f4 = fArr[(i19 - lineStart) * 2];
                            int i20 = i17;
                            if ((z4 || f4 <= rectF.right) && (!z4 || f4 >= rectF.left)) {
                                i17 = i20;
                                i18 = i19;
                            } else {
                                i17 = i19;
                            }
                        }
                        i2 = z4 ? i17 : i18;
                    } else {
                        i2 = iF - 1;
                    }
                    int iH2 = zj5Var.h(i2 + 1);
                    if (iH2 == -1 || (i3 = zj5Var.i(iH2)) <= iB) {
                        iF = -1;
                        break;
                    }
                    if (iH2 < iB) {
                        iH2 = iB;
                    }
                    if (i3 <= iF) {
                        iF = i3;
                    }
                    RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                    int iH3 = iH2;
                    while (true) {
                        rectF2.left = z4 ? fArr[((iF - 1) - lineStart) * 2] : fArr[(iH3 - lineStart) * 2];
                        rectF2.right = z4 ? a(iH3, lineStart, fArr) : a(iF - 1, lineStart, fArr);
                        if (((Boolean) ik3Var.invoke(rectF2, rectF)).booleanValue()) {
                            break;
                        }
                        iF = zj5Var.f(iF);
                        if (iF == -1 || iF <= iB) {
                            iF = -1;
                            break;
                        }
                        iH3 = zj5Var.h(iF);
                        if (iH3 < iB) {
                            iH3 = iB;
                        }
                    }
                } else {
                    iF = -1;
                    break;
                }
                iB = iF;
            } else {
                if (fA4 < f2) {
                    r53VarArr2 = r53VarArr;
                    iB = -1;
                    break;
                }
                float f5 = rectF.right;
                if (f <= f5) {
                    if ((z4 || f2 > f) && (!z4 || f5 < fA4)) {
                        int i21 = iF;
                        int i22 = iB;
                        while (true) {
                            i4 = i21;
                            if (i21 - i22 <= 1) {
                                break;
                            }
                            int i23 = (i4 + i22) / 2;
                            float f6 = fArr[(i23 - lineStart) * 2];
                            if ((z4 || f6 <= rectF.left) && (!z4 || f6 >= rectF.right)) {
                                i21 = i4;
                                i22 = i23;
                            } else {
                                i21 = i23;
                            }
                        }
                        i5 = z4 ? i4 : i22;
                    } else {
                        i5 = iB;
                    }
                    int i24 = zj5Var.i(i5);
                    if (i24 != -1 && (iH = zj5Var.h(i24)) < iF) {
                        if (iH >= iB) {
                            iB = iH;
                        }
                        if (i24 > iF) {
                            i24 = iF;
                        }
                        r53VarArr2 = r53VarArr;
                        RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                        int i25 = i24;
                        while (true) {
                            rectF3.left = z4 ? fArr[((i25 - 1) - lineStart) * 2] : fArr[(iB - lineStart) * 2];
                            rectF3.right = z4 ? a(iB, lineStart, fArr) : a(i25 - 1, lineStart, fArr);
                            if (((Boolean) ik3Var.invoke(rectF3, rectF)).booleanValue()) {
                                break;
                            }
                            iB = zj5Var.b(iB);
                            if (iB != -1 && iB < iF) {
                                i25 = zj5Var.i(iB);
                                if (i25 > iF) {
                                    i25 = iF;
                                }
                            }
                        }
                    } else {
                        r53VarArr2 = r53VarArr;
                    }
                    iB = -1;
                    break;
                } else {
                    r53VarArr2 = r53VarArr;
                    iB = -1;
                    break;
                }
            }
            if (iB >= 0) {
                return iB;
            }
            if (i13 == i14) {
                return -1;
            }
            i13 += i16;
            i15 = i16;
            r53VarArr = r53VarArr2;
        }
    }

    public static void d() {
        int i = jh.c;
    }

    public static void e() {
        int i = jh.c;
    }
}
