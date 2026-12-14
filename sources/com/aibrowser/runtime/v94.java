package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v94 extends u84 {
    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00da A[Catch: all -> 0x00c6, IOException -> 0x00ca, TryCatch #8 {IOException -> 0x00ca, all -> 0x00c6, blocks: (B:13:0x003a, B:15:0x0064, B:19:0x0074, B:26:0x0097, B:40:0x014a, B:39:0x00da), top: B:54:0x003a }] */
    @Override // com.aibrowser.runtime.u84
    public final void g() {
        float fF0;
        x84 x84Var = this.a;
        b94 b94Var = (b94) x84Var;
        j94 j94VarP = b94Var.p();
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
        e94 e94Var = (e94) x84Var;
        k94 k94Var = null;
        try {
            try {
                k94 k94VarI = i(false);
                try {
                    boolean zO0 = k94VarI.o0(h());
                    boolean zM0 = k94VarI.m0(e94Var.g(ci0.k2));
                    u84.l(k94VarI, e94Var.q());
                    k94VarI.T(fF0, e94Var.p(), e94Var.f());
                    j94 j94VarO = e94Var.o();
                    if (j94VarO != null) {
                        vh0 vh0Var = j94VarO.l;
                        String str = o94.l;
                        String strU0 = vh0Var.u0(ci0.f0(o94.l));
                        if (strU0 != null) {
                            str = strU0;
                        }
                        if (str.equals("C")) {
                            try {
                                try {
                                    rr0 rr0Var = new rr0(k94VarI, vh0Var.q0(ci0.f0("I"), 0.0f), fF0, x84Var.k());
                                    k94VarI = k94VarI;
                                    rr0Var.e(e94Var.v());
                                    e94Var.n(rr0Var.m());
                                    e94Var.z(rr0Var.l());
                                    l94 l94VarI = e94Var.i();
                                    l94VarI.h(rr0Var.m());
                                    l94VarI.i(g6.e(-rr0Var.g, -rr0Var.h));
                                } catch (IOException e) {
                                    e = e;
                                    k94VarI = k94VarI;
                                    k94Var = k94VarI;
                                    Log.e("PdfBox-Android", e.getMessage(), e);
                                    wk8.b(k94Var);
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    k94VarI = k94VarI;
                                    k94Var = k94VarI;
                                    wk8.b(k94Var);
                                    throw th;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                k94VarI = k94VarI;
                            } catch (Throwable th2) {
                                th = th2;
                                k94VarI = k94VarI;
                            }
                        } else {
                            vc4 vc4VarK = k(e94Var, fF0);
                            float fE = vc4VarK.e();
                            float f = vc4VarK.f();
                            float fG = vc4VarK.g();
                            float fH = vc4VarK.h();
                            float fI = (vc4VarK.i() / 2.0f) + fE;
                            float fD = (vc4VarK.d() / 2.0f) + f;
                            float fD2 = (vc4VarK.d() / 2.0f) * 0.55555415f;
                            float fI2 = (vc4VarK.i() / 2.0f) * 0.55555415f;
                            k94VarI.J(fI, fH);
                            float f2 = fI + fI2;
                            float f3 = fD + fD2;
                            k94VarI.m(f2, fH, fG, f3, fG, fD);
                            float f4 = fD - fD2;
                            k94VarI.m(fG, f4, f2, f, fI, f);
                            float f5 = fI - fI2;
                            k94VarI.m(f5, f, fE, f4, fE, fD);
                            k94VarI.m(fE, f3, f5, fH, fI, fH);
                            k94VarI.j();
                        }
                    } else {
                        vc4 vc4VarK2 = k(e94Var, fF0);
                        float fE2 = vc4VarK2.e();
                        float f6 = vc4VarK2.f();
                        float fG2 = vc4VarK2.g();
                        float fH2 = vc4VarK2.h();
                        float fI3 = (vc4VarK2.i() / 2.0f) + fE2;
                        float fD3 = (vc4VarK2.d() / 2.0f) + f6;
                        float fD4 = (vc4VarK2.d() / 2.0f) * 0.55555415f;
                        float fI4 = (vc4VarK2.i() / 2.0f) * 0.55555415f;
                        k94VarI.J(fI3, fH2);
                        float f7 = fI3 + fI4;
                        float f8 = fD3 + fD4;
                        k94VarI.m(f7, fH2, fG2, f8, fG2, fD3);
                        float f9 = fD3 - fD4;
                        k94VarI.m(fG2, f9, f7, f6, fI3, f6);
                        float f10 = fI3 - fI4;
                        k94VarI.m(f10, f6, fE2, f9, fE2, fD3);
                        k94VarI.m(fE2, f8, f10, fH2, fI3, fH2);
                        k94VarI.j();
                    }
                    k94VarI.w(fF0, zO0, zM0);
                    wk8.b(k94VarI);
                } catch (IOException e3) {
                    e = e3;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (IOException e4) {
            e = e4;
        }
    }
}
