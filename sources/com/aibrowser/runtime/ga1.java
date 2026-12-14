package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ga1 extends kq3 implements ym1 {
    public boolean A;
    public boolean B;
    public final gt3 y;
    public boolean z;

    public ga1(gt3 gt3Var) {
        this.y = gt3Var;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        qp2.U(S0(), null, null, new sc((byte) 4, null, this), 3);
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        k63Var.b();
        rl0 rl0Var = k63Var.k;
        if (this.z) {
            zm1.j(k63Var, ps0.b(0.3f, ps0.b), 0L, rl0Var.h(), 0.0f, 122);
        } else if (this.A || this.B) {
            zm1.j(k63Var, ps0.b(0.1f, ps0.b), 0L, rl0Var.h(), 0.0f, 122);
        }
    }
}
