package com.aibrowser.runtime;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y32 extends kq3 implements n32 {
    @Override // com.aibrowser.runtime.n32
    public final void r(l32 l32Var) {
        View viewA = ij8.a(this);
        l32Var.d(this.k.x && ij8.a(this).hasFocusable());
        View viewFindFocus = viewA.findFocus();
        if (viewFindFocus != null) {
            l32Var.c(e32.a(viewFindFocus, viewA));
        }
    }
}
