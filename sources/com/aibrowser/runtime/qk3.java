package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qk3 implements io3 {
    public io3[] a;

    @Override // com.aibrowser.runtime.io3
    public final wy4 a(Class cls) {
        for (io3 io3Var : this.a) {
            if (io3Var.b(cls)) {
                return io3Var.a(cls);
            }
        }
        lw.w("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // com.aibrowser.runtime.io3
    public final boolean b(Class cls) {
        for (io3 io3Var : this.a) {
            if (io3Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
