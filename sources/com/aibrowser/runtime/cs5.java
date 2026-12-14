package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cs5 extends lc1 {
    public final ui6 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs5(zr5 zr5Var, ui6 ui6Var) {
        super(zr5Var);
        ui6Var.getClass();
        this.m = ui6Var;
    }

    @Override // com.aibrowser.runtime.kc1, com.aibrowser.runtime.s43
    public final ui6 n0() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.kc1
    public final kc1 z0(zr5 zr5Var) {
        return new cs5(zr5Var, this.m);
    }
}
