package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yu1 extends rz0 {
    public final String b;

    public yu1(String str) {
        super(nm6.a);
        this.b = str;
    }

    @Override // com.aibrowser.runtime.rz0
    public final s43 a(xq3 xq3Var) {
        xq3Var.getClass();
        return xu1.c(vu1.D, this.b);
    }

    @Override // com.aibrowser.runtime.rz0
    public final Object b() {
        throw new UnsupportedOperationException();
    }

    @Override // com.aibrowser.runtime.rz0
    public final String toString() {
        return this.b;
    }
}
