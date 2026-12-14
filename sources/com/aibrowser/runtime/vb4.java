package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vb4 extends u84 {
    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    @Override // com.aibrowser.runtime.u84
    public final void g() {
        float fF0;
        char c;
        boolean zEquals;
        j94 j94VarO;
        x84 x84Var = this.a;
        a94 a94Var = (a94) x84Var;
        vc4 vc4VarK = a94Var.k();
        if (vc4VarK == null) {
            return;
        }
        j94 j94VarO2 = a94Var.o();
        char c2 = 3;
        if (j94VarO2 != null) {
            fF0 = j94VarO2.k();
        } else {
            rh0 rh0VarF = a94Var.f();
            if (rh0VarF.k.size() >= 3) {
                th0 th0VarJ0 = rh0VarF.j0(2);
                if (th0VarJ0 instanceof ei0) {
                    fF0 = ((ei0) th0VarJ0).f0();
                } else {
                    fF0 = 1.0f;
                }
            } else {
                fF0 = 1.0f;
            }
        }
        k94 k94Var = null;
        float[] fArr = null;
        k94Var = null;
        try {
            try {
                k94 k94VarI = i(false);
                try {
                    w94 w94VarG = a94Var.g(ci0.g0);
                    if (w94VarG == null) {
                        w94VarG = new w94(new float[]{0.0f}, da4.l);
                    }
                    boolean zO0 = k94VarI.o0(w94VarG);
                    k94VarI.T(fF0, a94Var.o(), a94Var.f());
                    vc4 vc4VarJ = u84.j(x84Var.k(), fF0 / 2.0f);
                    th0 th0VarL0 = a94Var.k.l0(ci0.d4);
                    float[] fArrN0 = th0VarL0 instanceof rh0 ? ((rh0) th0VarL0).n0() : null;
                    if (fArrN0 == null) {
                        c = c2;
                        fArr = fArrN0;
                        break;
                    }
                    int i = 0;
                    while (true) {
                        if (i >= fArrN0.length / 2) {
                            c = c2;
                            fArr = fArrN0;
                            break;
                        }
                        int i2 = i * 2;
                        int i3 = i2 + 1;
                        c = c2;
                        if (!vc4VarK.c(fArrN0[i2], fArrN0[i3])) {
                            Log.w("PdfBox-Android", "At least one /QuadPoints entry (" + fArrN0[i2] + ";" + fArrN0[i3] + ") is outside of rectangle, " + vc4VarK + ", /QuadPoints are ignored and /Rect is used instead");
                            break;
                        }
                        i++;
                        c2 = c;
                    }
                    if (fArr == null) {
                        float fE = vc4VarJ.e();
                        float f = vc4VarJ.f();
                        float fG = vc4VarJ.g();
                        float f2 = vc4VarJ.f();
                        float fG2 = vc4VarJ.g();
                        float fH = vc4VarJ.h();
                        float fE2 = vc4VarJ.e();
                        float fH2 = vc4VarJ.h();
                        float[] fArr2 = new float[8];
                        fArr2[0] = fE;
                        fArr2[1] = f;
                        fArr2[2] = fG;
                        fArr2[c] = f2;
                        fArr2[4] = fG2;
                        fArr2[5] = fH;
                        fArr2[6] = fE2;
                        fArr2[7] = fH2;
                        fArr = fArr2;
                    }
                    if (fArr.length < 8 || (j94VarO = a94Var.o()) == null) {
                        zEquals = false;
                    } else {
                        vh0 vh0Var = j94VarO.l;
                        ci0 ci0Var = ci0.t4;
                        String str = o94.l;
                        String strU0 = vh0Var.u0(ci0Var);
                        if (strU0 != null) {
                            str = strU0;
                        }
                        zEquals = "U".equals(str);
                    }
                    int i4 = 0;
                    while (true) {
                        int i5 = i4 + 7;
                        if (i5 >= fArr.length) {
                            k94VarI.w(fF0, zO0, false);
                            wk8.b(k94VarI);
                            return;
                        }
                        k94VarI.J(fArr[i4], fArr[i4 + 1]);
                        k94VarI.H(fArr[i4 + 2], fArr[i4 + 3]);
                        if (!zEquals) {
                            k94VarI.H(fArr[i4 + 4], fArr[i4 + 5]);
                            k94VarI.H(fArr[i4 + 6], fArr[i5]);
                            k94VarI.j();
                        }
                        i4 += 8;
                    }
                } catch (IOException e) {
                    e = e;
                    k94Var = k94VarI;
                    Log.e("PdfBox-Android", e.getMessage(), e);
                    wk8.b(k94Var);
                } catch (Throwable th) {
                    th = th;
                    k94Var = k94VarI;
                    wk8.b(k94Var);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }
}
