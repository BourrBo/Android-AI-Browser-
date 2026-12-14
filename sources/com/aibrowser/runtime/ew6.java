package com.aibrowser.runtime;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class ew6 extends dw6 {
    public static final mw6 w = mw6.c(WindowInsets.CONSUMED, null);

    public ew6(mw6 mw6Var, WindowInsets windowInsets) {
        super(mw6Var, windowInsets);
    }

    @Override // com.aibrowser.runtime.aw6, com.aibrowser.runtime.iw6
    public qm2 i(int i) {
        return qm2.c(this.c.getInsets(jw6.a(i)));
    }

    @Override // com.aibrowser.runtime.aw6, com.aibrowser.runtime.iw6
    public qm2 j(int i) {
        return qm2.c(this.c.getInsetsIgnoringVisibility(jw6.a(i)));
    }

    @Override // com.aibrowser.runtime.aw6, com.aibrowser.runtime.iw6
    public boolean u(int i) {
        return this.c.isVisible(jw6.a(i));
    }

    public ew6(mw6 mw6Var, ew6 ew6Var) {
        super(mw6Var, ew6Var);
    }

    @Override // com.aibrowser.runtime.aw6, com.aibrowser.runtime.iw6
    public final void d(View view) {
    }
}
