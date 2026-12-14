package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jd4 extends u84 {
    @Override // com.aibrowser.runtime.u84
    public final void g() {
        float[] fArrC;
        g94 g94Var = (g94) this.a;
        vc4 vc4VarK = g94Var.k();
        if (vc4VarK == null || (fArrC = g94Var.C()) == null) {
            return;
        }
        en enVarA = en.a(g94Var, g94Var.p());
        w94 w94VarG = g94Var.g(ci0.g0);
        if (w94VarG == null || w94VarG.a().length == 0) {
            return;
        }
        if (Float.compare(enVarA.b, 0.0f) == 0) {
            enVarA.b = 1.5f;
        }
        float fMax = Float.MIN_VALUE;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        float fMax2 = Float.MIN_VALUE;
        for (int i = 0; i < fArrC.length / 2; i++) {
            int i2 = i * 2;
            float f = fArrC[i2];
            float f2 = fArrC[i2 + 1];
            fMin = Math.min(fMin, f);
            fMin2 = Math.min(fMin2, f2);
            fMax = Math.max(fMax, f);
            fMax2 = Math.max(fMax2, f2);
        }
        vc4VarK.k(Math.min(fMin - (enVarA.b / 2.0f), vc4VarK.e()));
        vc4VarK.l(Math.min(fMin2 - (enVarA.b / 2.0f), vc4VarK.f()));
        vc4VarK.n(Math.max((enVarA.b / 2.0f) + fMax, vc4VarK.g()));
        vc4VarK.o(Math.max((enVarA.b / 2.0f) + fMax2, vc4VarK.h()));
        g94Var.n(vc4VarK);
        k94 k94VarI = null;
        try {
            k94VarI = i(false);
            u84.l(k94VarI, g94Var.q());
            k94VarI.n0(w94VarG);
            float[] fArr = enVarA.a;
            if (fArr != null) {
                k94VarI.f0(fArr);
            }
            k94VarI.h0(enVarA.b);
            for (int i3 = 0; i3 < fArrC.length / 8; i3++) {
                int i4 = i3 * 8;
                int i5 = i4 + 4;
                int i6 = i4 + 1;
                int i7 = i4 + 5;
                float fSqrt = (float) Math.sqrt(Math.pow(fArrC[i4] - fArrC[i5], 2.0d) + Math.pow(fArrC[i6] - fArrC[i7], 2.0d));
                float f3 = fArrC[i5];
                float f4 = fArrC[i7];
                if (Float.compare(fSqrt, 0.0f) != 0) {
                    float f5 = (fArrC[i4] - fArrC[i5]) / fSqrt;
                    float f6 = (fSqrt / 2.0f) - enVarA.b;
                    f3 += f5 * f6;
                    f4 += ((fArrC[i6] - fArrC[i7]) / fSqrt) * f6;
                }
                int i8 = i4 + 2;
                int i9 = i4 + 6;
                int i10 = i4 + 3;
                int i11 = i4 + 7;
                float fSqrt2 = (float) Math.sqrt(Math.pow(fArrC[i8] - fArrC[i9], 2.0d) + Math.pow(fArrC[i10] - fArrC[i11], 2.0d));
                float f7 = fArrC[i9];
                float f8 = fArrC[i11];
                if (Float.compare(fSqrt2, 0.0f) != 0) {
                    float f9 = (fArrC[i8] - fArrC[i9]) / fSqrt2;
                    float f10 = (fSqrt2 / 2.0f) - enVarA.b;
                    f7 += f9 * f10;
                    f8 += ((fArrC[i10] - fArrC[i11]) / fSqrt2) * f10;
                }
                k94VarI.J(f3, f4);
                k94VarI.H(f7, f8);
            }
            k94VarI.q0();
        } catch (IOException e) {
            Log.e("PdfBox-Android", e.getMessage(), e);
        } finally {
            wk8.b(k94VarI);
        }
    }
}
