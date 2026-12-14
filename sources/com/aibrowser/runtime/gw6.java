package com.aibrowser.runtime;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class gw6 extends fw6 {
    public static final mw6 x = mw6.c(WindowInsets.CONSUMED, null);

    public gw6(mw6 mw6Var, WindowInsets windowInsets) {
        super(mw6Var, windowInsets);
    }

    @Override // com.aibrowser.runtime.ew6, com.aibrowser.runtime.aw6, com.aibrowser.runtime.iw6
    public qm2 i(int i) {
        return qm2.c(this.c.getInsets(lw6.a(i)));
    }

    @Override // com.aibrowser.runtime.ew6, com.aibrowser.runtime.aw6, com.aibrowser.runtime.iw6
    public qm2 j(int i) {
        return qm2.c(this.c.getInsetsIgnoringVisibility(lw6.a(i)));
    }

    @Override // com.aibrowser.runtime.ew6, com.aibrowser.runtime.aw6, com.aibrowser.runtime.iw6
    public boolean u(int i) {
        return this.c.isVisible(lw6.a(i));
    }

    public gw6(mw6 mw6Var, gw6 gw6Var) {
        super(mw6Var, gw6Var);
    }

    @Override // com.aibrowser.runtime.aw6, com.aibrowser.runtime.iw6
    public void p(View view) {
    }
}
