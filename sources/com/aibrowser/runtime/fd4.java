package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fd4 extends u84 {
    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c7 A[Catch: all -> 0x00bf, IOException -> 0x00c3, TryCatch #4 {IOException -> 0x00c3, all -> 0x00bf, blocks: (B:13:0x0038, B:15:0x0062, B:19:0x0072, B:21:0x007a, B:27:0x00de, B:26:0x00c7), top: B:42:0x0038 }] */
    @Override // com.aibrowser.runtime.u84
    public final void g() {
        float fF0;
        Throwable th;
        IOException iOException;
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
                            rr0 rr0Var = new rr0(k94VarI, vh0Var.q0(ci0.f0("I"), 0.0f), fF0, x84Var.k());
                            rr0Var.g(e94Var.v());
                            e94Var.n(rr0Var.m());
                            e94Var.z(rr0Var.l());
                            l94 l94VarI = e94Var.i();
                            l94VarI.h(rr0Var.m());
                            l94VarI.i(g6.e(-rr0Var.g, -rr0Var.h));
                        } else {
                            vc4 vc4VarK = k(e94Var, fF0);
                            k94VarI.a(vc4VarK.e(), vc4VarK.f(), vc4VarK.i(), vc4VarK.d());
                        }
                    } else {
                        vc4 vc4VarK2 = k(e94Var, fF0);
                        k94VarI.a(vc4VarK2.e(), vc4VarK2.f(), vc4VarK2.i(), vc4VarK2.d());
                    }
                    k94VarI.w(fF0, zO0, zM0);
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
            } catch (IOException e2) {
                iOException = e2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
