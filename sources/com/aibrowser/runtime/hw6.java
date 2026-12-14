package com.aibrowser.runtime;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hw6 extends gw6 {
    public hw6(mw6 mw6Var, WindowInsets windowInsets) {
        super(mw6Var, windowInsets);
    }

    @Override // com.aibrowser.runtime.aw6, com.aibrowser.runtime.iw6
    public List<Rect> f(int i) {
        return this.c.getBoundingRects(lw6.a(i));
    }

    @Override // com.aibrowser.runtime.aw6, com.aibrowser.runtime.iw6
    public List<Rect> g(int i) {
        return this.c.getBoundingRectsIgnoringVisibility(lw6.a(i));
    }

    public hw6(mw6 mw6Var, hw6 hw6Var) {
        super(mw6Var, hw6Var);
    }

    @Override // com.aibrowser.runtime.aw6, com.aibrowser.runtime.iw6
    public void q() {
    }
}
