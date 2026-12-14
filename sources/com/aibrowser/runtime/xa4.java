package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xa4 extends u84 {
    public static void m(k94 k94Var) {
        k94Var.J(13.574f, 9.301f);
        k94Var.H(8.926f, 13.949f);
        k94Var.m(7.648f, 15.227f, 5.625f, 15.227f, 4.426f, 13.949f);
        k94Var.m(3.148f, 12.676f, 3.148f, 10.648f, 4.426f, 9.449f);
        k94Var.H(10.426f, 3.449f);
        k94Var.m(11.176f, 2.773f, 12.301f, 2.773f, 13.051f, 3.449f);
        k94Var.m(13.801f, 4.199f, 13.801f, 5.398f, 13.051f, 6.074f);
        k94Var.H(7.875f, 11.25f);
        k94Var.m(7.648f, 11.477f, 7.273f, 11.477f, 7.051f, 11.25f);
        k94Var.m(6.824f, 11.023f, 6.824f, 10.648f, 7.051f, 10.426f);
        k94Var.H(10.875f, 6.602f);
        k94Var.m(11.176f, 6.301f, 11.176f, 5.852f, 10.875f, 5.551f);
        k94Var.m(10.574f, 5.25f, 10.125f, 5.25f, 9.824f, 5.551f);
        k94Var.H(6.0f, 9.449f);
        k94Var.m(5.176f, 10.273f, 5.176f, 11.551f, 6.0f, 12.375f);
        k94Var.m(6.824f, 13.125f, 8.102f, 13.125f, 8.926f, 12.375f);
        k94Var.H(14.102f, 7.199f);
        k94Var.m(15.449f, 5.852f, 15.449f, 3.75f, 14.102f, 2.398f);
        k94Var.m(12.75f, 1.051f, 10.648f, 1.051f, 9.301f, 2.398f);
        k94Var.H(3.301f, 8.398f);
        k94Var.m(2.398f, 9.301f, 1.949f, 10.5f, 1.949f, 11.699f);
        k94Var.m(1.949f, 14.324f, 4.051f, 16.352f, 6.676f, 16.352f);
        k94Var.m(7.949f, 16.352f, 9.074f, 15.824f, 9.977f, 15.0f);
        k94Var.H(14.625f, 10.352f);
        k94Var.m(14.926f, 10.051f, 14.926f, 9.602f, 14.625f, 9.301f);
        k94Var.m(14.324f, 9.0f, 13.875f, 9.0f, 13.574f, 9.301f);
        k94Var.j();
        k94Var.D();
    }

    @Override // com.aibrowser.runtime.u84
    public final void g() {
        x84 x84Var = this.a;
        y84 y84Var = (y84) x84Var;
        k94 k94VarI = null;
        try {
            k94VarI = i(false);
            u84.l(k94VarI, y84Var.q());
            vc4 vc4VarK = x84Var.k();
            vc4VarK.n(vc4VarK.e() + 18.0f);
            vc4VarK.l(vc4VarK.h() - 18.0f);
            y84Var.n(vc4VarK);
            y84Var.i().h(new vc4(18.0f, 18.0f));
            m(k94VarI);
        } catch (IOException e) {
            Log.e("PdfBox-Android", e.getMessage(), e);
        } finally {
            wk8.b(k94VarI);
        }
    }
}
