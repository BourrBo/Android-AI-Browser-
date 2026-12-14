package com.aibrowser.runtime;

import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fe8 {
    public static final void a(CursorAnchorInfo.Builder builder, pb6 pb6Var, c15 c15Var) {
        if (c15Var.h()) {
            return;
        }
        hs3 hs3Var = pb6Var.b;
        int i = hs3Var.f - 1;
        if (i < 0) {
            i = 0;
        }
        int iO = et2.o(hs3Var.e(c15Var.b), 0, i);
        int iO2 = et2.o(hs3Var.e(c15Var.d), 0, i);
        if (iO > iO2) {
            return;
        }
        while (true) {
            builder.addVisibleLineBounds(pb6Var.f(iO), hs3Var.f(iO), pb6Var.g(iO), hs3Var.b(iO));
            if (iO == iO2) {
                return;
            } else {
                iO++;
            }
        }
    }
}
