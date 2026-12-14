package com.aibrowser.runtime;

import android.text.Layout;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k60 implements k82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ long l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Serializable n;
    public final /* synthetic */ Object o;

    public /* synthetic */ k60(long j, float[] fArr, k15 k15Var, j15 j15Var) {
        this.l = j;
        this.m = fArr;
        this.n = k15Var;
        this.o = j15Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        long j;
        nm6 nm6Var;
        int i;
        boolean z;
        float fA;
        float fA2;
        byte b = this.k;
        nm6 nm6Var2 = nm6.a;
        Object obj2 = this.o;
        Serializable serializable = this.n;
        Object obj3 = this.m;
        switch (b) {
            case 0:
                c15 c15Var = (c15) obj3;
                m15 m15Var = (m15) serializable;
                long j2 = this.l;
                g50 g50Var = (g50) obj2;
                k63 k63Var = (k63) obj;
                k63Var.b();
                float f = c15Var.a;
                float f2 = c15Var.b;
                rl0 rl0Var = k63Var.k;
                ((d45) rl0Var.l.l).v(f, f2);
                try {
                    zm1.c0(k63Var, (xf) m15Var.k, j2, 0L, 0.0f, g50Var, 0, 890);
                    return nm6Var2;
                } finally {
                    ((d45) rl0Var.l.l).v(-f, -f2);
                }
            default:
                float[] fArr = (float[]) obj3;
                k15 k15Var = (k15) serializable;
                j15 j15Var = (j15) obj2;
                ih4 ih4Var = (ih4) obj;
                int i2 = ih4Var.b;
                bh bhVar = ih4Var.a;
                int iF = ih4Var.c;
                long j3 = this.l;
                int iG = i2 > zb6.g(j3) ? ih4Var.b : zb6.g(j3);
                if (iF >= zb6.f(j3)) {
                    iF = zb6.f(j3);
                }
                long jD = fo2.d(ih4Var.d(iG), ih4Var.d(iF));
                int i3 = k15Var.k;
                nb6 nb6Var = bhVar.d;
                int iG2 = zb6.g(jD);
                int iF2 = zb6.f(jD);
                Layout layout = nb6Var.f;
                int length = layout.getText().length();
                if (iG2 < 0) {
                    sl2.a("startOffset must be > 0");
                }
                if (iG2 >= length) {
                    sl2.a("startOffset must be less than text length");
                }
                if (iF2 <= iG2) {
                    sl2.a("endOffset must be greater than startOffset");
                }
                if (iF2 > length) {
                    sl2.a("endOffset must be smaller or equal to text length");
                }
                if (fArr.length - i3 < (iF2 - iG2) * 4) {
                    sl2.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int iF3 = nb6Var.f(iG2);
                int iF4 = nb6Var.f(iF2 - 1);
                ig2 ig2Var = new ig2(nb6Var);
                if (iF3 <= iF4) {
                    while (true) {
                        int lineStart = layout.getLineStart(iF3);
                        j = jD;
                        int iE = nb6Var.e(iF3);
                        int iMax = Math.max(iG2, lineStart);
                        int iMin = Math.min(iF2, iE);
                        float fH = nb6Var.h(iF3);
                        float fD = nb6Var.d(iF3);
                        nm6Var = nm6Var2;
                        boolean z2 = layout.getParagraphDirection(iF3) == 1;
                        int i4 = i3;
                        int i5 = iMax;
                        while (i5 < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(i5);
                            if (!z2 || zIsRtlCharAt) {
                                i = iMin;
                                if (z2 && zIsRtlCharAt) {
                                    float fA3 = ig2Var.a(i5, false, false, false);
                                    z = z2;
                                    fA = ig2Var.a(i5 + 1, true, true, false);
                                    fA2 = fA3;
                                } else {
                                    z = z2;
                                    if (z || !zIsRtlCharAt) {
                                        fA = ig2Var.a(i5, false, false, false);
                                        fA2 = ig2Var.a(i5 + 1, true, true, false);
                                    } else {
                                        fA2 = ig2Var.a(i5, false, false, true);
                                        fA = ig2Var.a(i5 + 1, true, true, true);
                                    }
                                }
                                fArr[i4] = fA;
                                fArr[i4 + 1] = fH;
                                fArr[i4 + 2] = fA2;
                                fArr[i4 + 3] = fD;
                                i4 += 4;
                                i5++;
                                iMin = i;
                                z2 = z;
                            } else {
                                i = iMin;
                                fA = ig2Var.a(i5, false, false, true);
                                z = z2;
                                fA2 = ig2Var.a(i5 + 1, true, true, true);
                            }
                            fArr[i4] = fA;
                            fArr[i4 + 1] = fH;
                            fArr[i4 + 2] = fA2;
                            fArr[i4 + 3] = fD;
                            i4 += 4;
                            i5++;
                            iMin = i;
                            z2 = z;
                        }
                        if (iF3 != iF4) {
                            iF3++;
                            jD = j;
                            i3 = i4;
                            nm6Var2 = nm6Var;
                        }
                    }
                } else {
                    j = jD;
                    nm6Var = nm6Var2;
                }
                int iE2 = (zb6.e(j) * 4) + k15Var.k;
                for (int i6 = k15Var.k; i6 < iE2; i6 += 4) {
                    int i7 = i6 + 1;
                    float f3 = fArr[i7];
                    float f4 = j15Var.k;
                    fArr[i7] = f3 + f4;
                    int i8 = i6 + 3;
                    fArr[i8] = fArr[i8] + f4;
                }
                k15Var.k = iE2;
                j15Var.k += bhVar.f;
                return nm6Var;
        }
    }

    public /* synthetic */ k60(c15 c15Var, m15 m15Var, long j, g50 g50Var) {
        this.m = c15Var;
        this.n = m15Var;
        this.l = j;
        this.o = g50Var;
    }
}
