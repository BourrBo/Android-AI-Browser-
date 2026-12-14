package com.aibrowser.runtime;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class he8 {
    public static final CursorAnchorInfo a(CursorAnchorInfo.Builder builder, bb6 bb6Var, k34 k34Var, pb6 pb6Var, Matrix matrix, c15 c15Var, c15 c15Var2, boolean z, boolean z2, boolean z3, boolean z4) {
        builder.reset();
        builder.setMatrix(matrix);
        long j = bb6Var.b;
        zb6 zb6Var = bb6Var.c;
        int iG = zb6.g(j);
        builder.setSelectionRange(iG, zb6.f(bb6Var.b));
        i55 i55Var = i55.l;
        if (z && iG >= 0) {
            int i = k34Var.i(iG);
            c15 c15VarC = pb6Var.c(i);
            float fN = et2.n(c15VarC.a, 0.0f, (int) (pb6Var.c >> 32));
            boolean zB = b(c15Var, fN, c15VarC.b);
            boolean zB2 = b(c15Var, fN, c15VarC.d);
            boolean z5 = pb6Var.a(i) == i55Var;
            int i2 = (zB || zB2) ? 1 : 0;
            if (!zB || !zB2) {
                i2 |= 2;
            }
            if (z5) {
                i2 |= 4;
            }
            float f = c15VarC.b;
            float f2 = c15VarC.d;
            builder.setInsertionMarkerLocation(fN, f, f2, f2, i2);
        }
        if (z2) {
            int iG2 = zb6Var != null ? zb6.g(zb6Var.a) : -1;
            int iF = zb6Var != null ? zb6.f(zb6Var.a) : -1;
            if (iG2 >= 0 && iG2 < iF) {
                builder.setComposingText(iG2, bb6Var.a.l.subSequence(iG2, iF));
                int i3 = k34Var.i(iG2);
                int i4 = k34Var.i(iF);
                float[] fArr = new float[(i4 - i3) * 4];
                pb6Var.b.a(fo2.d(i3, i4), fArr);
                for (int i5 = iG2; i5 < iF; i5++) {
                    int i6 = k34Var.i(i5);
                    int i7 = (i6 - i3) * 4;
                    float f3 = fArr[i7];
                    float f4 = fArr[i7 + 1];
                    float f5 = fArr[i7 + 2];
                    float f6 = fArr[i7 + 3];
                    int i8 = (c15Var.a < f5 ? 1 : 0) & (f3 < c15Var.c ? 1 : 0) & (c15Var.b < f6 ? 1 : 0) & (f4 < c15Var.d ? 1 : 0);
                    if (!b(c15Var, f3, f4) || !b(c15Var, f5, f6)) {
                        i8 |= 2;
                    }
                    if (pb6Var.a(i6) == i55Var) {
                        i8 |= 4;
                    }
                    builder.addCharacterBounds(i5, f3, f4, f5, f6, i8);
                }
            }
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 33 && z3) {
            g3.i(builder, c15Var2);
        }
        if (i9 >= 34 && z4 && !c15Var.h()) {
            hs3 hs3Var = pb6Var.b;
            int i10 = hs3Var.f - 1;
            if (i10 < 0) {
                i10 = 0;
            }
            int iO = et2.o(hs3Var.e(c15Var.b), 0, i10);
            int iO2 = et2.o(hs3Var.e(c15Var.d), 0, i10);
            if (iO <= iO2) {
                while (true) {
                    builder.addVisibleLineBounds(pb6Var.f(iO), hs3Var.f(iO), pb6Var.g(iO), hs3Var.b(iO));
                    if (iO == iO2) {
                        break;
                    }
                    iO++;
                }
            }
        }
        return builder.build();
    }

    public static final boolean b(c15 c15Var, float f, float f2) {
        float f3 = c15Var.a;
        if (f > c15Var.c || f3 > f) {
            return false;
        }
        return f2 <= c15Var.d && c15Var.b <= f2;
    }
}
