package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tb4 extends u84 {
    @Override // com.aibrowser.runtime.u84
    public final void g() {
        float[] fArr;
        k94 k94Var;
        k94 k94Var2;
        boolean z;
        k94 k94Var3;
        float f;
        float f2;
        double d;
        k94 k94Var4;
        float fU;
        float f3;
        z84 z84Var = (z84) this.a;
        vc4 vc4VarK = z84Var.k();
        vh0 vh0Var = z84Var.k;
        if (vc4VarK == null) {
            return;
        }
        float[] fArrN0 = ((rh0) vh0Var.l0(ci0.G2)).n0();
        en enVarA = en.a(z84Var, z84Var.p());
        w94 w94VarG = z84Var.g(ci0.g0);
        if (w94VarG == null || w94VarG.a().length == 0) {
            return;
        }
        float fQ0 = vh0Var.q0(ci0.R2, 0.0f);
        float fQ1 = vh0Var.q0(ci0.S2, 0.0f);
        float fQ2 = vh0Var.q0(ci0.T2, 0.0f);
        float fMax = Float.MIN_VALUE;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        int i = 0;
        float fMax2 = Float.MIN_VALUE;
        while (true) {
            fArr = fArrN0;
            if (i >= fArrN0.length / 2) {
                break;
            }
            int i2 = i * 2;
            float f4 = fArr[i2];
            float f5 = fArr[i2 + 1];
            fMin = Math.min(fMin, f4);
            fMin2 = Math.min(fMin2, f5);
            fMax = Math.max(fMax, f4);
            fMax2 = Math.max(fMax2, f5);
            i++;
            fArrN0 = fArr;
        }
        if (fQ0 < 0.0f) {
            fQ2 = -fQ2;
            fQ1 = -fQ1;
        }
        float f6 = enVarA.b;
        float f7 = fMin;
        if (f6 < 1.0E-5d) {
            f6 = 1.0f;
        }
        float f8 = fQ2 + fQ0;
        float f9 = fQ1 + f8;
        float fMax3 = Math.max(10.0f * f6, Math.abs(f9));
        vc4VarK.k(Math.min(f7 - fMax3, vc4VarK.e()));
        vc4VarK.l(Math.min(fMin2 - fMax3, vc4VarK.f()));
        vc4VarK.n(Math.max(fMax + fMax3, vc4VarK.g()));
        vc4VarK.o(Math.max(fMax2 + fMax3, vc4VarK.h()));
        z84Var.n(vc4VarK);
        try {
            k94 k94VarI = i(false);
            try {
                u84.l(k94VarI, z84Var.q());
                boolean zO0 = k94VarI.o0(w94VarG);
                float[] fArr2 = enVarA.a;
                if (fArr2 != null) {
                    try {
                        k94VarI.f0(fArr2);
                    } catch (IOException e) {
                        e = e;
                        k94Var = k94VarI;
                        try {
                            Log.e("PdfBox-Android", e.getMessage(), e);
                            wk8.b(k94Var);
                        } catch (Throwable th) {
                            th = th;
                            wk8.b(k94Var);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        k94Var = k94VarI;
                        wk8.b(k94Var);
                        throw th;
                    }
                }
                k94VarI.h0(enVarA.b);
                float f10 = fArr[0];
                float f11 = fArr[1];
                float f12 = fArr[2];
                float f13 = fArr[3];
                String strH = z84Var.h();
                if (strH == null) {
                    strH = "";
                }
                k94VarI.S();
                float f14 = f13 - f11;
                String str = strH;
                float f15 = f12 - f10;
                double dAtan2 = Math.atan2(f14, f15);
                k94VarI.r0(sl3.e(dAtan2, f10, f11));
                float fSqrt = (float) Math.sqrt((f14 * f14) + (f15 * f15));
                k94VarI.J(0.0f, fQ2);
                k94VarI.H(0.0f, f9);
                k94VarI.J(fSqrt, fQ2);
                k94VarI.H(fSqrt, f9);
                boolean zG0 = vh0Var.g0(ci0.n0, null, false);
                Set set = u84.c;
                if (!zG0 || str.isEmpty()) {
                    dAtan2 = dAtan2;
                    if (set.contains(z84Var.y())) {
                        k94VarI.J(f6, f8);
                    } else {
                        k94VarI.J(0.0f, f8);
                    }
                    if (set.contains(z84Var.r())) {
                        k94VarI.H(fSqrt - f6, f8);
                    } else {
                        k94VarI.H(fSqrt, f8);
                    }
                    z = false;
                    k94VarI.w(f6, zO0, false);
                } else {
                    yd4 yd4Var = yd4.E;
                    try {
                        fU = (yd4Var.u(z84Var.h()) / 1000.0f) * 9.0f;
                    } catch (IllegalArgumentException e2) {
                        Log.e("PdfBox-Android", "line text '" + z84Var.h() + "' can't be shown", e2);
                        fU = 0.0f;
                    }
                    float f16 = (fSqrt - fU) / 2.0f;
                    String strU0 = vh0Var.u0(ci0.M0);
                    if (set.contains(z84Var.y())) {
                        k94VarI.J(f6, f8);
                    } else {
                        k94VarI.J(0.0f, f8);
                    }
                    if ("Top".equals(strU0)) {
                        f3 = 1.908f;
                    } else {
                        k94VarI.H(f16 - f6, f8);
                        k94VarI.J((fSqrt - f16) + f6, f8);
                        f3 = -2.6f;
                    }
                    if (set.contains(z84Var.r())) {
                        k94VarI.H(fSqrt - f6, f8);
                    } else {
                        k94VarI.H(fSqrt, f8);
                    }
                    k94VarI.w(f6, zO0, false);
                    ci0 ci0Var = ci0.C0;
                    rh0 rh0Var = (rh0) vh0Var.l0(ci0Var);
                    float f17 = rh0Var != null ? rh0Var.n0()[0] : 0.0f;
                    rh0 rh0Var2 = (rh0) vh0Var.l0(ci0Var);
                    float f18 = rh0Var2 != null ? rh0Var2.n0()[1] : 0.0f;
                    if (fU > 0.0f) {
                        if (k94VarI.m) {
                            throw new IllegalStateException("Error: Nested beginText() calls are not allowed.");
                        }
                        k94VarI.v0("BT");
                        k94VarI.m = true;
                        k94VarI.X(yd4Var, 9.0f);
                        k94VarI.L(f16 + f17, f3 + f8 + f18);
                        k94VarI.p0(z84Var.h());
                        k94VarI.x();
                    }
                    if (Float.compare(f18, 0.0f) != 0) {
                        float f19 = (fSqrt / 2.0f) + 0.0f;
                        k94VarI.J(f19, f8);
                        k94VarI.H(f19, f18 + f8);
                        k94VarI.w(f6, zO0, false);
                    }
                    z = false;
                }
                k94VarI.P();
                boolean zM0 = k94VarI.m0(z84Var.g(ci0.k2));
                boolean z2 = ((double) enVarA.b) < 1.0E-5d ? z : zO0;
                boolean zEquals = "None".equals(z84Var.y());
                Set set2 = u84.f;
                if (zEquals) {
                    f = f6;
                    k94Var3 = k94VarI;
                    f2 = f8;
                    d = dAtan2;
                } else {
                    try {
                        k94VarI.S();
                        if (set2.contains(z84Var.y())) {
                            d = dAtan2;
                            k94VarI.r0(sl3.e(d, f10, f11));
                            f = f6;
                            k94Var2 = k94VarI;
                            try {
                                u84.f(z84Var.y(), k94Var2, 0.0f, f8, f, z2, zM0, false);
                                f2 = f8;
                                k94Var3 = k94Var2;
                            } catch (IOException e3) {
                                e = e3;
                                k94Var = k94Var2;
                                Log.e("PdfBox-Android", e.getMessage(), e);
                                wk8.b(k94Var);
                            } catch (Throwable th3) {
                                th = th3;
                                k94Var = k94Var2;
                                wk8.b(k94Var);
                                throw th;
                            }
                        } else {
                            f = f6;
                            f2 = f8;
                            d = dAtan2;
                            double d2 = f2;
                            try {
                                u84.f(z84Var.y(), k94VarI, f10 - ((float) (Math.sin(d) * d2)), f11 + ((float) (d2 * Math.cos(d))), f, z2, zM0, false);
                                k94Var3 = k94VarI;
                            } catch (IOException e4) {
                                e = e4;
                                k94Var3 = k94VarI;
                                k94Var = k94Var3;
                                Log.e("PdfBox-Android", e.getMessage(), e);
                                wk8.b(k94Var);
                            } catch (Throwable th4) {
                                th = th4;
                                k94Var3 = k94VarI;
                                k94Var = k94Var3;
                                wk8.b(k94Var);
                                throw th;
                            }
                        }
                        try {
                            k94Var3.P();
                        } catch (IOException e5) {
                            e = e5;
                            k94Var = k94Var3;
                            Log.e("PdfBox-Android", e.getMessage(), e);
                            wk8.b(k94Var);
                        } catch (Throwable th5) {
                            th = th5;
                            k94Var = k94Var3;
                            wk8.b(k94Var);
                            throw th;
                        }
                    } catch (IOException e6) {
                        e = e6;
                        k94Var3 = k94VarI;
                    } catch (Throwable th6) {
                        th = th6;
                        k94Var3 = k94VarI;
                    }
                }
                try {
                    if ("None".equals(z84Var.r())) {
                        k94Var4 = k94Var3;
                    } else if (set2.contains(z84Var.r())) {
                        k94Var3.r0(sl3.e(d, f12, f13));
                        k94Var4 = k94Var3;
                        u84.f(z84Var.r(), k94Var4, 0.0f, f2, f, z2, zM0, true);
                    } else {
                        k94Var4 = k94Var3;
                        double d3 = f2;
                        u84.f(z84Var.r(), k94Var4, f12 - ((float) (Math.sin(d) * d3)), f13 + ((float) (d3 * Math.cos(d))), f, z2, zM0, true);
                    }
                    wk8.b(k94Var4);
                } catch (IOException e7) {
                    e = e7;
                    k94Var2 = k94Var3;
                    k94Var = k94Var2;
                    Log.e("PdfBox-Android", e.getMessage(), e);
                    wk8.b(k94Var);
                } catch (Throwable th7) {
                    th = th7;
                    k94Var2 = k94Var3;
                    k94Var = k94Var2;
                    wk8.b(k94Var);
                    throw th;
                }
            } catch (IOException e8) {
                e = e8;
                k94Var2 = k94VarI;
            } catch (Throwable th8) {
                th = th8;
                k94Var2 = k94VarI;
            }
        } catch (IOException e9) {
            e = e9;
            k94Var = null;
        } catch (Throwable th9) {
            th = th9;
            k94Var = null;
        }
    }
}
