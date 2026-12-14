package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class x53 extends kq3 implements z53 {
    public p82 y;

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        return (bm3) this.y.f(cm3Var, vl3Var, new tz0(j));
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.y + ")";
    }
}
