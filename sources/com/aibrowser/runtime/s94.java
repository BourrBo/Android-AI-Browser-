package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s94 extends u84 {
    @Override // com.aibrowser.runtime.u84
    public final void g() throws Throwable {
        IOException iOException;
        Throwable th;
        x84 x84Var = this.a;
        b94 b94Var = (b94) x84Var;
        k94 k94Var = null;
        try {
            try {
                k94 k94VarI = i(false);
                try {
                    k94VarI.n0(h());
                    k94VarI.k0(h());
                    u84.l(k94VarI, b94Var.q());
                    vc4 vc4VarK = x84Var.k();
                    vc4 vc4Var = new vc4(vc4VarK.i(), vc4VarK.d());
                    l94 l94VarI = b94Var.i();
                    vh0 vh0Var = b94Var.k;
                    if (!vh0Var.k.containsKey(ci0.g4)) {
                        float fMin = Math.min(vc4VarK.d() / 10.0f, 5.0f);
                        b94Var.A(fMin);
                        float f = -fMin;
                        float f2 = fMin * 2.0f;
                        vc4 vc4Var2 = new vc4(f, f, vc4VarK.i() + f2, vc4VarK.d() + f2);
                        l94VarI.i(l94VarI.c().c());
                        b94Var.n(new vc4(vc4VarK.e() - fMin, vc4VarK.f() - fMin, vc4VarK.i() + f2, vc4VarK.d() + f2));
                        vc4Var = vc4Var2;
                    }
                    l94VarI.h(vc4Var);
                    float fI = vc4VarK.i() / 2.0f;
                    float fD = vc4VarK.d() / 2.0f;
                    k94VarI.J(0.0f, 0.0f);
                    k94VarI.m(fI, 0.0f, fI, fD, fI, vc4VarK.d());
                    k94VarI.m(fI, fD, fI, 0.0f, vc4VarK.i(), 0.0f);
                    k94VarI.j();
                    k94VarI.D();
                    wk8.b(k94VarI);
                } catch (IOException e) {
                    iOException = e;
                    k94Var = k94VarI;
                    Log.e("PdfBox-Android", iOException.getMessage(), iOException);
                    wk8.b(k94Var);
                } catch (Throwable th2) {
                    th = th2;
                    k94Var = k94VarI;
                    wk8.b(k94Var);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e2) {
            iOException = e2;
        }
    }
}
