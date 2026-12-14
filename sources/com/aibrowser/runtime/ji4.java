package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ji4 extends kq3 implements dh6, km5 {
    public p6 y;
    public boolean z;

    @Override // com.aibrowser.runtime.km5
    public final boolean L0() {
        return true;
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        if (this.z) {
            return;
        }
        this.y.A(um5Var);
    }

    public final void e1(um5 um5Var) {
        this.z = true;
        this.y.A(um5Var);
        hw2.q(this);
    }

    public final void f1() {
        this.z = false;
        hw2.q(this);
    }

    @Override // com.aibrowser.runtime.dh6
    public final Object q() {
        return wz7.v;
    }
}
