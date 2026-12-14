package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qc4 extends u84 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r20v4, types: [com.aibrowser.runtime.k94] */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7, types: [com.aibrowser.runtime.k94] */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r27v0, types: [com.aibrowser.runtime.b94] */
    /* JADX WARN: Type inference failed for: r27v1, types: [com.aibrowser.runtime.b94] */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v5 */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r27v9 */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aibrowser.runtime.b94, com.aibrowser.runtime.x84] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.aibrowser.runtime.b94] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.aibrowser.runtime.vc4] */
    /* JADX WARN: Type inference failed for: r6v17, types: [float] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v22, types: [com.aibrowser.runtime.k94] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    @Override // com.aibrowser.runtime.u84
    public final void g() throws Throwable {
        ?? r20;
        ?? r21;
        ?? r27;
        boolean z;
        boolean z2;
        float f;
        ?? r28;
        float f2;
        float f3;
        ?? r29;
        ?? r2 = (b94) this.a;
        ?? K = r2.k();
        if (K == 0) {
            return;
        }
        th0 th0VarL0 = r2.k.l0(ci0.i5);
        float[] fArrN0 = th0VarL0 instanceof rh0 ? ((rh0) th0VarL0).n0() : null;
        if (fArrN0 == null) {
            return;
        }
        char c = 4;
        if (fArrN0.length < 4) {
            return;
        }
        en enVarA = en.a(r2, r2.p());
        w94 w94VarG = r2.g(ci0.g0);
        if (w94VarG == null || w94VarG.a().length == 0 || Float.compare(enVarA.b, 0.0f) == 0) {
            return;
        }
        float fMax = Float.MIN_VALUE;
        boolean z3 = false;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        int i = 0;
        float fMax2 = Float.MIN_VALUE;
        while (i < fArrN0.length / 2) {
            int i2 = i * 2;
            char c2 = c;
            float f4 = fArrN0[i2];
            float f5 = fArrN0[i2 + 1];
            fMin = Math.min(fMin, f4);
            fMin2 = Math.min(fMin2, f5);
            fMax = Math.max(fMax, f4);
            fMax2 = Math.max(fMax2, f5);
            i++;
            c = c2;
        }
        K.k(Math.min(fMin - (enVarA.b * 10.0f), K.e()));
        K.l(Math.min(fMin2 - (enVarA.b * 10.0f), K.f()));
        K.n(Math.max((enVarA.b * 10.0f) + fMax, K.g()));
        ?? Max = Math.max((enVarA.b * 10.0f) + fMax2, K.h());
        K.o(Max);
        r2.n(K);
        try {
            try {
                Max = i(false);
                try {
                    boolean zM0 = Max.m0(r2.u());
                    u84.l(Max, r2.q());
                    boolean zO0 = Max.o0(w94VarG);
                    float[] fArr = enVarA.a;
                    if (fArr != null) {
                        try {
                            Max.f0(fArr);
                        } catch (IOException e) {
                            e = e;
                            Log.e("PdfBox-Android", e.getMessage(), e);
                            wk8.b(Max);
                            return;
                        }
                    }
                    Max.h0(enVarA.b);
                    int i3 = 0;
                    ?? r3 = r2;
                    while (i3 < fArrN0.length / 2) {
                        int i4 = i3 * 2;
                        float f6 = fArrN0[i4];
                        float f7 = fArrN0[i4 + 1];
                        Set set = u84.c;
                        if (i3 == 0) {
                            if (set.contains(r3.y())) {
                                float f8 = fArrN0[2];
                                float f9 = fArrN0[3];
                                z = z3;
                                r29 = r3;
                                f2 = f7;
                                float fSqrt = (float) Math.sqrt(Math.pow(f6 - f8, 2.0d) + Math.pow(f7 - f9, 2.0d));
                                if (Float.compare(fSqrt, 0.0f) != 0) {
                                    r28 = r29;
                                    float f10 = enVarA.b;
                                    f6 += ((f8 - f6) / fSqrt) * f10;
                                    f3 = (((f9 - f2) / fSqrt) * f10) + f2;
                                    r27 = r29;
                                }
                                Max.J(f6, f3);
                                z2 = false;
                            } else {
                                r28 = r3;
                                f2 = f7;
                                z = z3;
                            }
                            r28 = r29;
                            f3 = f2;
                            r27 = r28;
                            Max.J(f6, f3);
                            z2 = false;
                        } else {
                            r27 = r3;
                            z = z3;
                            if (i3 == (fArrN0.length / 2) - 1 && set.contains(r27.r())) {
                                float f11 = fArrN0[fArrN0.length - 4];
                                float f12 = fArrN0[fArrN0.length - 3];
                                float fSqrt2 = (float) Math.sqrt(Math.pow(f11 - f6, 2.0d) + Math.pow(f12 - f7, 2.0d));
                                z2 = false;
                                if (Float.compare(fSqrt2, 0.0f) != 0) {
                                    float f13 = enVarA.b;
                                    f6 -= ((f6 - f11) / fSqrt2) * f13;
                                    f = f7 - (((f7 - f12) / fSqrt2) * f13);
                                }
                                Max.H(f6, f);
                            } else {
                                z2 = false;
                            }
                            f = f7;
                            Max.H(f6, f);
                        }
                        i3++;
                        z3 = z;
                        r3 = r27;
                    }
                    ?? r210 = r3;
                    boolean z4 = z3;
                    Max.q0();
                    boolean zEquals = "None".equals(r210.y());
                    Set set2 = u84.f;
                    if (!zEquals) {
                        float f14 = fArrN0[2];
                        float f15 = fArrN0[3];
                        float f16 = fArrN0[z4 ? 1 : 0];
                        float f17 = fArrN0[1];
                        Max.S();
                        if (set2.contains(r210.y())) {
                            Max.r0(sl3.e(Math.atan2(f15 - f17, f14 - f16), f16, f17));
                        } else {
                            Max.r0(sl3.i(f16, f17));
                        }
                        r21 = Max;
                        try {
                            u84.f(r210.y(), r21, 0.0f, 0.0f, enVarA.b, zO0, zM0, false);
                            Max.P();
                        } catch (IOException e2) {
                            e = e2;
                            Max = r21;
                            Log.e("PdfBox-Android", e.getMessage(), e);
                            wk8.b(Max);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            Max = r21;
                            wk8.b(Max);
                            throw th;
                        }
                    }
                    if ("None".equals(r210.r())) {
                        r20 = Max;
                    } else {
                        float f18 = fArrN0[fArrN0.length - 4];
                        float f19 = fArrN0[fArrN0.length - 3];
                        float f20 = fArrN0[fArrN0.length - 2];
                        float f21 = fArrN0[fArrN0.length - 1];
                        if (set2.contains(r210.r())) {
                            Max.r0(sl3.e(Math.atan2(f21 - f19, f20 - f18), f20, f21));
                        } else {
                            Max.r0(sl3.i(f20, f21));
                        }
                        r21 = Max;
                        u84.f(r210.r(), r21, 0.0f, 0.0f, enVarA.b, zO0, zM0, true);
                        r20 = r21;
                    }
                    wk8.b(r20);
                } catch (IOException e3) {
                    e = e3;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e4) {
            e = e4;
            Max = 0;
        } catch (Throwable th4) {
            th = th4;
            Max = 0;
        }
    }
}
