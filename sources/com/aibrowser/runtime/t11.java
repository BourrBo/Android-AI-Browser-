package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class t11 extends kq3 implements km5 {
    public k82 A;
    public boolean y;
    public final boolean z;

    public t11(k82 k82Var, boolean z, boolean z2) {
        this.y = z;
        this.z = z2;
        this.A = k82Var;
    }

    @Override // com.aibrowser.runtime.km5
    public final boolean K() {
        return this.z;
    }

    @Override // com.aibrowser.runtime.km5
    public final boolean L0() {
        return this.y;
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        this.A.A(um5Var);
    }
}
