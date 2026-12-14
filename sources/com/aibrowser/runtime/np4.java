package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class np4 extends k1 {
    public final gy2 a;
    public final b73 b;

    public np4(gy2 gy2Var) {
        gy2Var.getClass();
        this.a = gy2Var;
        this.b = hw2.t(fc3.k, new p73(this, (byte) 14));
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return (nn5) this.b.getValue();
    }

    @Override // com.aibrowser.runtime.k1
    public final gy2 g() {
        return this.a;
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.a + ')';
    }
}
