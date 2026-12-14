package com.aibrowser.runtime;

import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qv6 extends rv6 {
    public final WindowInsetsAnimation e;

    public qv6(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    @Override // com.aibrowser.runtime.rv6
    public final float a() {
        return this.e.getAlpha();
    }

    @Override // com.aibrowser.runtime.rv6
    public final long b() {
        return this.e.getDurationMillis();
    }

    @Override // com.aibrowser.runtime.rv6
    public final float c() {
        return this.e.getInterpolatedFraction();
    }

    @Override // com.aibrowser.runtime.rv6
    public final int d() {
        return this.e.getTypeMask();
    }

    @Override // com.aibrowser.runtime.rv6
    public final void e(float f) {
        this.e.setFraction(f);
    }
}
