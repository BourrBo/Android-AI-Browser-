package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pc4 extends u84 {
    /* JADX WARN: Code duplicated, block: B:10:0x0031  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v15, types: [com.aibrowser.runtime.k94, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20, types: [int] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    @Override // com.aibrowser.runtime.u84
    public final void g() throws Throwable {
        float fF0;
        float[][] fArr;
        ?? r10;
        ?? length;
        x84 x84Var = this.a;
        b94 b94Var = (b94) x84Var;
        vh0 vh0Var = b94Var.k;
        j94 j94VarP = b94Var.p();
        int i = 2;
        if (j94VarP != null) {
            fF0 = j94VarP.k();
        } else {
            rh0 rh0VarF = b94Var.f();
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
        vc4 vc4VarK = b94Var.k();
        if (vc4VarK == null) {
            return;
        }
        th0 th0VarL0 = vh0Var.l0(ci0.S3);
        if (th0VarL0 instanceof rh0) {
            rh0 rh0Var = (rh0) th0VarL0;
            ArrayList arrayList = rh0Var.k;
            fArr = new float[arrayList.size()][];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                th0 th0VarJ1 = rh0Var.j0(i2);
                if (th0VarJ1 instanceof rh0) {
                    fArr[i2] = ((rh0) th0VarJ1).n0();
                } else {
                    fArr[i2] = new float[0];
                }
            }
        } else {
            fArr = null;
        }
        boolean z = true;
        if (fArr == null) {
            th0 th0VarL1 = vh0Var.l0(ci0.i5);
            float[] fArrN0 = th0VarL1 instanceof rh0 ? ((rh0) th0VarL1).n0() : null;
            if (fArrN0 == null) {
                fArr = null;
            } else {
                int length2 = fArrN0.length / 2;
                fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, length2, 2);
                for (int i3 = 0; i3 < length2; i3++) {
                    float[] fArr2 = fArr[i3];
                    int i4 = i3 * 2;
                    fArr2[0] = fArrN0[i4];
                    fArr2[1] = fArrN0[i4 + 1];
                }
            }
        }
        if (fArr == null) {
            return;
        }
        float fMax = Float.MIN_VALUE;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        int i5 = 0;
        float fMax2 = Float.MIN_VALUE;
        while (i5 < fArr.length) {
            boolean z2 = z;
            int i6 = 0;
            while (true) {
                float[] fArr3 = fArr[i5];
                length = fArr3.length / i;
                if (i6 < length) {
                    int i7 = i6 * 2;
                    float f = fArr3[i7];
                    float f2 = fArr3[i7 + 1];
                    fMin = Math.min(fMin, f);
                    fMin2 = Math.min(fMin2, f2);
                    fMax = Math.max(fMax, f);
                    fMax2 = Math.max(fMax2, f2);
                    i6++;
                    i = 2;
                }
            }
            i5++;
            z = z2;
            i = 2;
        }
        boolean z3 = z;
        vc4VarK.k(Math.min(fMin - fF0, vc4VarK.e()));
        vc4VarK.l(Math.min(fMin2 - fF0, vc4VarK.f()));
        vc4VarK.n(Math.max(fMax + fF0, vc4VarK.g()));
        vc4VarK.o(Math.max(fMax2 + fF0, vc4VarK.h()));
        b94Var.n(vc4VarK);
        try {
            try {
                k94 k94VarI = i(false);
                try {
                    boolean zO0 = k94VarI.o0(h());
                    boolean zM0 = k94VarI.m0(b94Var.u());
                    u84.l(k94VarI, b94Var.q());
                    k94VarI.T(fF0, b94Var.p(), b94Var.f());
                    j94 j94VarO = b94Var.o();
                    try {
                        if (j94VarO != null) {
                            vh0 vh0Var2 = j94VarO.l;
                            String str = o94.l;
                            String strU0 = vh0Var2.u0(ci0.f0(o94.l));
                            if (strU0 != null) {
                                str = strU0;
                            }
                            if (str.equals("C")) {
                                try {
                                    rr0 rr0Var = new rr0(k94VarI, vh0Var2.q0(ci0.f0("I"), 0.0f), fF0, x84Var.k());
                                    length = k94VarI;
                                    rr0Var.f(fArr);
                                    b94Var.n(rr0Var.m());
                                    l94 l94VarI = b94Var.i();
                                    l94VarI.h(rr0Var.m());
                                    l94VarI.i(g6.e(-rr0Var.g, -rr0Var.h));
                                    length.w(fF0, zO0, zM0);
                                    wk8.b(length);
                                } catch (IOException e) {
                                    e = e;
                                    length = k94VarI;
                                    Log.e("PdfBox-Android", e.getMessage(), e);
                                    wk8.b(length);
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    r10 = k94VarI;
                                    wk8.b(r10);
                                    throw th;
                                }
                            }
                        }
                        k94 k94Var = k94VarI;
                        int i8 = 0;
                        while (i8 < fArr.length) {
                            float[] fArr4 = fArr[i8];
                            if (i8 == 0 && fArr4.length == 2) {
                                k94Var.J(fArr4[0], fArr4[z3 ? 1 : 0]);
                            } else if (fArr4.length == 2) {
                                k94Var.H(fArr4[0], fArr4[z3 ? 1 : 0]);
                            } else {
                                if (fArr4.length == 6) {
                                    k94 k94Var2 = k94Var;
                                    try {
                                        k94Var2.m(fArr4[0], fArr4[z3 ? 1 : 0], fArr4[2], fArr4[3], fArr4[4], fArr4[5]);
                                        k94Var = k94Var2;
                                    } catch (IOException e2) {
                                        e = e2;
                                        length = k94Var2;
                                        Log.e("PdfBox-Android", e.getMessage(), e);
                                        wk8.b(length);
                                        return;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r10 = k94Var2;
                                        wk8.b(r10);
                                        throw th;
                                    }
                                }
                                i8++;
                                k94Var = k94Var;
                            }
                            i8++;
                            k94Var = k94Var;
                        }
                        k94Var.j();
                        length = k94Var;
                        length.w(fF0, zO0, zM0);
                        wk8.b(length);
                    } catch (IOException e3) {
                        e = e3;
                        length = length;
                    }
                } catch (IOException e4) {
                    e = e4;
                    length = k94VarI;
                } catch (Throwable th3) {
                    th = th3;
                    r10 = k94VarI;
                }
            } catch (Throwable th4) {
                th = th4;
                r10 = length;
            }
        } catch (IOException e5) {
            e = e5;
            length = 0;
        } catch (Throwable th5) {
            th = th5;
            r10 = 0;
        }
    }
}
