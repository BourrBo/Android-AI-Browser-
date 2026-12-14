package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uc4 implements hi0 {
    public final rh0 k;
    public final int l;

    public uc4(rh0 rh0Var, int i) {
        this.k = rh0Var;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.k;
    }

    public final float c() {
        return ((ei0) this.k.j0((this.l * 2) + 1)).f0();
    }

    public final float d() {
        return ((ei0) this.k.j0(this.l * 2)).f0();
    }

    public final String toString() {
        return "PDRange{" + d() + ", " + c() + '}';
    }
}
