package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pw6 extends ow6 {
    @Override // com.aibrowser.runtime.ow6, com.aibrowser.runtime.vp2
    public final void v(boolean z) {
        this.d.setSystemBarsAppearance(z ? 16 : 0, 16);
    }

    @Override // com.aibrowser.runtime.ow6, com.aibrowser.runtime.vp2
    public final void w(boolean z) {
        this.d.setSystemBarsAppearance(z ? 8 : 0, 8);
    }

    @Override // com.aibrowser.runtime.ow6, com.aibrowser.runtime.vp2
    public final void x() {
        this.d.setSystemBarsBehavior(2);
    }
}
