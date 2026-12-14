package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gd4 extends u84 {
    @Override // com.aibrowser.runtime.u84
    public final void g() throws Throwable {
        float[] fArrC;
        byte b;
        k94 k94Var;
        k94 k94Var2;
        k94 k94Var3;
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
        int i = 0;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        int i2 = 0;
        float fMax2 = Float.MIN_VALUE;
        while (true) {
            b = 1;
            if (i2 >= fArrC.length / 2) {
                break;
            }
            int i3 = i2 * 2;
            float f = fArrC[i3];
            float f2 = fArrC[i3 + 1];
            fMin = Math.min(fMin, f);
            fMin2 = Math.min(fMin2, f2);
            fMax = Math.max(fMax, f);
            fMax2 = Math.max(fMax2, f2);
            i2++;
        }
        vc4VarK.k(Math.min(fMin - (enVarA.b / 2.0f), vc4VarK.e()));
        vc4VarK.l(Math.min(fMin2 - (enVarA.b / 2.0f), vc4VarK.f()));
        vc4VarK.n(Math.max((enVarA.b / 2.0f) + fMax, vc4VarK.g()));
        vc4VarK.o(Math.max((enVarA.b / 2.0f) + fMax2, vc4VarK.h()));
        g94Var.n(vc4VarK);
        try {
            k94 k94VarI = i(false);
            try {
                u84.l(k94VarI, g94Var.q());
                k94VarI.n0(w94VarG);
                while (i < fArrC.length / 8) {
                    int i4 = i * 8;
                    float f3 = fArrC[i4 + 1];
                    float f4 = fArrC[i4 + 5];
                    float f5 = f3 - f4;
                    float f6 = f5 / 40.0f;
                    k94VarI.r0(new sl3(f6, 0.0f, 0.0f, f6 / 1.8f, fArrC[i4 + 4], f4));
                    bb4 bb4Var = new bb4(b());
                    int i5 = i4 + 2;
                    bb4Var.h(new vc4(-0.5f, -0.5f, (((fArrC[i5] - fArrC[i4]) / f5) * 40.0f) + 0.5f, 13.0f));
                    new HashMap();
                    vh0 vh0Var = new vh0();
                    ki0 ki0Var = (ki0) bb4Var.k.l;
                    ci0 ci0Var = ci0.k4;
                    ki0Var.getClass();
                    ki0Var.z0(ci0Var, vh0Var);
                    float[] fArr = fArrC;
                    bb4Var.i(g6.e(0.5d, 0.5d));
                    k94VarI.t(bb4Var);
                    try {
                        k94Var2 = new k94(bb4Var);
                        try {
                            id4 id4Var = new id4(b);
                            ki0 ki0Var2 = (ki0) id4Var.l;
                            ki0Var2.z0(ci0.R, new vc4(0.0f, 0.0f, 10.0f, 12.0f).k);
                            ki0Var2.x0(ci0.p5, 10.0f);
                            ki0Var2.x0(ci0.u5, 13.0f);
                            ki0Var2.y0(ci0.Q4, 3);
                            ki0Var2.y0(ci0.N3, 2);
                            try {
                                k94Var3 = new k94(ki0Var2.G0(null), id4Var.f());
                                try {
                                    k94Var3.c0(1);
                                    k94Var3.g0(1);
                                    k94Var3.h0(1.0f);
                                    k94Var3.i0(10.0f);
                                    k94Var3.J(0.0f, 1.0f);
                                    k94Var3.H(5.0f, 11.0f);
                                    k94Var3.H(10.0f, 1.0f);
                                    k94Var3.q0();
                                    wk8.b(k94Var3);
                                    wc4 wc4VarF = bb4Var.f();
                                    wc4VarF.getClass();
                                    wc4VarF.c(ci0.T3, "p", id4Var);
                                    k94Var2.a(0.0f, 0.0f, ((fArr[i5] - fArr[i4]) / f5) * 40.0f, 12.0f);
                                    k94Var2.D();
                                    wk8.b(k94Var2);
                                    i++;
                                    fArrC = fArr;
                                    b = 1;
                                } catch (Throwable th) {
                                    th = th;
                                    wk8.b(k94Var3);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                k94Var3 = null;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            wk8.b(k94Var2);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        k94Var2 = null;
                    }
                }
                wk8.b(k94VarI);
            } catch (IOException e) {
                e = e;
                k94Var = k94VarI;
                try {
                    Log.e("PdfBox-Android", e.getMessage(), e);
                    wk8.b(k94Var);
                } catch (Throwable th5) {
                    th = th5;
                    wk8.b(k94Var);
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                k94Var = k94VarI;
                wk8.b(k94Var);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            k94Var = null;
        } catch (Throwable th7) {
            th = th7;
            k94Var = null;
        }
    }
}
