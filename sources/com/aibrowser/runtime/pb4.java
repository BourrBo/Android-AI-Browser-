package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pb4 extends u84 {
    @Override // com.aibrowser.runtime.u84
    public final void g() {
        b94 b94Var = (b94) this.a;
        w94 w94VarG = b94Var.g(ci0.g0);
        if (w94VarG == null || w94VarG.a().length == 0) {
            return;
        }
        en enVarA = en.a(b94Var, b94Var.p());
        if (Float.compare(enVarA.b, 0.0f) == 0) {
            return;
        }
        float fMax = Float.MIN_VALUE;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        float fMax2 = Float.MIN_VALUE;
        for (float[] fArr : b94Var.s()) {
            int length = fArr.length / 2;
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                float f = fArr[i2];
                float f2 = fArr[i2 + 1];
                fMin = Math.min(fMin, f);
                fMin2 = Math.min(fMin2, f2);
                fMax = Math.max(fMax, f);
                fMax2 = Math.max(fMax2, f2);
            }
        }
        vc4 vc4VarK = b94Var.k();
        if (vc4VarK == null) {
            return;
        }
        vc4VarK.k(Math.min(fMin - (enVarA.b * 2.0f), vc4VarK.e()));
        vc4VarK.l(Math.min(fMin2 - (enVarA.b * 2.0f), vc4VarK.f()));
        vc4VarK.n(Math.max((enVarA.b * 2.0f) + fMax, vc4VarK.g()));
        vc4VarK.o(Math.max((enVarA.b * 2.0f) + fMax2, vc4VarK.h()));
        b94Var.n(vc4VarK);
        k94 k94VarI = null;
        try {
            k94VarI = i(false);
            u84.l(k94VarI, b94Var.q());
            k94VarI.n0(w94VarG);
            float[] fArr2 = enVarA.a;
            if (fArr2 != null) {
                k94VarI.f0(fArr2);
            }
            k94VarI.h0(enVarA.b);
            for (float[] fArr3 : b94Var.s()) {
                int length2 = fArr3.length / 2;
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i3 * 2;
                    float f3 = fArr3[i4];
                    float f4 = fArr3[i4 + 1];
                    if (i3 == 0) {
                        k94VarI.J(f3, f4);
                    } else {
                        k94VarI.H(f3, f4);
                    }
                }
                k94VarI.q0();
            }
        } catch (IOException e) {
            Log.e("PdfBox-Android", e.getMessage(), e);
        } finally {
            wk8.b(k94VarI);
        }
    }
}
