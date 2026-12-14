package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lc3 extends kq3 implements ko4, ux0, ib2 {
    public y96 A;
    public final hi4 B = ip2.A(null);
    public og y;
    public uc3 z;

    public lc3(og ogVar, uc3 uc3Var, y96 y96Var) {
        this.y = ogVar;
        this.z = uc3Var;
        this.A = y96Var;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        og ogVar = this.y;
        if (ogVar.a != null) {
            ul2.c("Expected textInputModifierNode to be null");
        }
        ogVar.a = this;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        this.y.k(this);
    }

    @Override // com.aibrowser.runtime.ib2
    public final void d(qz3 qz3Var) {
        this.B.setValue(qz3Var);
    }
}
