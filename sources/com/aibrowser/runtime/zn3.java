package com.aibrowser.runtime;

import android.content.Context;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zn3 extends ag3 implements kn3 {
    public u95 J;

    @Override // com.aibrowser.runtime.kn3
    public final void N(gn3 gn3Var, mn3 mn3Var) {
        u95 u95Var = this.J;
        if (u95Var != null) {
            u95Var.N(gn3Var, mn3Var);
        }
    }

    @Override // com.aibrowser.runtime.ag3
    public final nn1 a(Context context, boolean z) {
        yn3 yn3Var = new yn3(context, z);
        yn3Var.setHoverListener(this);
        return yn3Var;
    }

    @Override // com.aibrowser.runtime.kn3
    public final void g(gn3 gn3Var, MenuItem menuItem) {
        u95 u95Var = this.J;
        if (u95Var != null) {
            u95Var.g(gn3Var, menuItem);
        }
    }
}
