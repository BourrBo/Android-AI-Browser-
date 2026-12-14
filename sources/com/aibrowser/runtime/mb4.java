package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mb4 extends u84 {
    /* JADX WARN: Code duplicated, block: B:43:0x01a2 A[Catch: all -> 0x019e, TryCatch #9 {all -> 0x019e, blocks: (B:28:0x015b, B:29:0x015e, B:31:0x0163, B:33:0x016f, B:35:0x017d, B:37:0x018b, B:39:0x0197, B:40:0x019b, B:53:0x01da, B:43:0x01a2, B:45:0x01b0, B:47:0x01bc, B:49:0x01c8, B:51:0x01d4), top: B:123:0x015b }] */
    /* JADX WARN: Code duplicated, block: B:45:0x01b0 A[Catch: all -> 0x019e, TryCatch #9 {all -> 0x019e, blocks: (B:28:0x015b, B:29:0x015e, B:31:0x0163, B:33:0x016f, B:35:0x017d, B:37:0x018b, B:39:0x0197, B:40:0x019b, B:53:0x01da, B:43:0x01a2, B:45:0x01b0, B:47:0x01bc, B:49:0x01c8, B:51:0x01d4), top: B:123:0x015b }] */
    @Override // com.aibrowser.runtime.u84
    public final void g() throws Throwable {
        w94 w94VarG;
        vc4 vc4VarK;
        float f;
        float f2;
        float f3;
        k94 k94Var;
        k94 k94Var2;
        g94 g94Var = (g94) this.a;
        float[] fArrC = g94Var.C();
        if (fArrC == null || (w94VarG = g94Var.g(ci0.g0)) == null || w94VarG.a().length == 0 || (vc4VarK = g94Var.k()) == null) {
            return;
        }
        en enVarA = en.a(g94Var, g94Var.p());
        float fMax = Float.MIN_VALUE;
        int i = 0;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        float fMax2 = Float.MIN_VALUE;
        for (int i2 = 0; i2 < fArrC.length / 2; i2++) {
            int i3 = i2 * 2;
            float f4 = fArrC[i3];
            float f5 = fArrC[i3 + 1];
            fMin = Math.min(fMin, f4);
            fMin2 = Math.min(fMin2, f5);
            fMax = Math.max(fMax, f4);
            fMax2 = Math.max(fMax2, f5);
        }
        int i4 = 0;
        float fMax3 = 0.0f;
        while (i4 < fArrC.length / 8) {
            int i5 = i4 + 1;
            fMax3 = Math.max(Math.max((fArrC[i4] - fArrC[i4 + 4]) / 4.0f, (fArrC[i5] - fArrC[i4 + 5]) / 4.0f), fMax3);
            i4 = i5;
        }
        vc4VarK.k(Math.min((fMin - (enVarA.b / 2.0f)) - fMax3, vc4VarK.e()));
        vc4VarK.l(Math.min((fMin2 - (enVarA.b / 2.0f)) - fMax3, vc4VarK.f()));
        vc4VarK.n(Math.max(fMax + enVarA.b + fMax3, vc4VarK.g()));
        vc4VarK.o(Math.max(fMax2 + enVarA.b + fMax3, vc4VarK.h()));
        g94Var.n(vc4VarK);
        k94 k94Var3 = null;
        try {
            try {
                k94 k94VarI = i(false);
                try {
                    ja4 ja4Var = new ja4();
                    ja4 ja4Var2 = new ja4();
                    ja4Var.e();
                    ja4Var.h(Float.valueOf(g94Var.q()));
                    ja4Var.g(Float.valueOf(g94Var.q()));
                    ja4Var2.e();
                    ja4Var2.f(b04.b);
                    k94VarI.b0(ja4Var);
                    k94VarI.b0(ja4Var2);
                    bb4 bb4Var = new bb4(b());
                    id4 id4Var = bb4Var.k;
                    bb4 bb4Var2 = new bb4(b());
                    new HashMap();
                    vh0 vh0Var = new vh0();
                    ki0 ki0Var = (ki0) id4Var.l;
                    ci0 ci0Var = ci0.k4;
                    ki0Var.getClass();
                    ki0Var.z0(ci0Var, vh0Var);
                    try {
                        k94 k94Var4 = new k94(bb4Var);
                        try {
                            k94Var4.t(bb4Var2);
                            wk8.b(k94Var4);
                            bb4Var.h(g94Var.k());
                            vh0 vh0Var2 = new vh0();
                            vh0Var2.z0(ci0.t4, ci0.W4);
                            ((ki0) id4Var.l).z0(ci0.d2, vh0Var2);
                            k94VarI.t(bb4Var);
                            bb4Var2.h(g94Var.k());
                            try {
                                k94 k94Var5 = new k94(bb4Var2);
                                try {
                                    k94Var5.k0(w94VarG);
                                    while (true) {
                                        int i6 = i + 7;
                                        if (i6 >= fArrC.length) {
                                            wk8.b(k94Var5);
                                            wk8.b(k94VarI);
                                            return;
                                        }
                                        int i7 = i + 4;
                                        if (Float.compare(fArrC[i], fArrC[i7]) == 0) {
                                            int i8 = i + 1;
                                            if (Float.compare(fArrC[i8], fArrC[i + 3]) == 0 && Float.compare(fArrC[i + 2], fArrC[i + 6]) == 0) {
                                                int i9 = i + 5;
                                                if (Float.compare(fArrC[i9], fArrC[i6]) == 0) {
                                                    f2 = fArrC[i8];
                                                    f3 = fArrC[i9];
                                                } else {
                                                    if (Float.compare(fArrC[i + 1], fArrC[i + 5]) != 0) {
                                                    }
                                                    f = 0.0f;
                                                }
                                                f = (f2 - f3) / 4.0f;
                                            } else if (Float.compare(fArrC[i + 1], fArrC[i + 5]) != 0 && Float.compare(fArrC[i], fArrC[i + 2]) == 0 && Float.compare(fArrC[i + 3], fArrC[i6]) == 0 && Float.compare(fArrC[i7], fArrC[i + 6]) == 0) {
                                                f2 = fArrC[i];
                                                f3 = fArrC[i7];
                                                f = (f2 - f3) / 4.0f;
                                            } else {
                                                f = 0.0f;
                                            }
                                        } else {
                                            if (Float.compare(fArrC[i + 1], fArrC[i + 5]) != 0) {
                                            }
                                            f = 0.0f;
                                        }
                                        int i10 = i + 5;
                                        k94Var5.J(fArrC[i7], fArrC[i10]);
                                        if (Float.compare(fArrC[i], fArrC[i7]) == 0) {
                                            try {
                                                float f6 = fArrC[i7] - f;
                                                float f7 = fArrC[i10] + f;
                                                float f8 = fArrC[i];
                                                float f9 = f8 - f;
                                                float f10 = fArrC[i + 1];
                                                k94Var = k94Var5;
                                                try {
                                                    k94Var.m(f6, f7, f9, f10 - f, f8, f10);
                                                    k94Var3 = k94Var;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    k94Var3 = k94Var;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                k94Var = k94Var5;
                                            }
                                        } else {
                                            k94 k94Var6 = k94Var5;
                                            int i11 = i + 1;
                                            if (Float.compare(fArrC[i10], fArrC[i11]) == 0) {
                                                float f11 = fArrC[i7] + f;
                                                float f12 = fArrC[i10] + f;
                                                float f13 = fArrC[i];
                                                float f14 = fArrC[i11];
                                                k94Var6.m(f11, f12, f13 - f, f14 + f, f13, f14);
                                                k94Var3 = k94Var6;
                                            } else {
                                                k94Var3 = k94Var6;
                                                k94Var3.H(fArrC[i], fArrC[i11]);
                                            }
                                        }
                                        int i12 = i + 2;
                                        int i13 = i + 3;
                                        k94Var3.H(fArrC[i12], fArrC[i13]);
                                        int i14 = i + 6;
                                        if (Float.compare(fArrC[i12], fArrC[i14]) == 0) {
                                            try {
                                                float f15 = fArrC[i12] + f;
                                                float f16 = fArrC[i13] - f;
                                                float f17 = fArrC[i14];
                                                float f18 = f17 + f;
                                                float f19 = fArrC[i6];
                                                k94 k94Var7 = k94Var3;
                                                k94Var7.m(f15, f16, f18, f19 + f, f17, f19);
                                                k94Var2 = k94Var7;
                                            } catch (Throwable th3) {
                                                th = th3;
                                            }
                                        } else {
                                            k94 k94Var8 = k94Var3;
                                            if (Float.compare(fArrC[i13], fArrC[i6]) == 0) {
                                                float f20 = fArrC[i12] - f;
                                                float f21 = fArrC[i13] - f;
                                                float f22 = fArrC[i14];
                                                float f23 = fArrC[i6];
                                                k94Var8.m(f20, f21, f22 + f, f23 - f, f22, f23);
                                                k94Var2 = k94Var8;
                                            } else {
                                                k94Var2 = k94Var8;
                                                k94Var2.H(fArrC[i14], fArrC[i6]);
                                            }
                                        }
                                        k94Var2.D();
                                        i += 8;
                                        k94Var5 = k94Var2;
                                        wk8.b(k94Var3);
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    k94Var3 = k94Var5;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            k94Var3 = k94Var4;
                            wk8.b(k94Var3);
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (IOException e) {
                    e = e;
                    k94Var3 = k94VarI;
                    Log.e("PdfBox-Android", e.getMessage(), e);
                    wk8.b(k94Var3);
                } catch (Throwable th8) {
                    th = th8;
                    k94Var3 = k94VarI;
                    wk8.b(k94Var3);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }
}
