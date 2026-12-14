package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x33 extends o43 implements jz2 {
    public final b73 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x33(yy2 yy2Var, String str, l23 l23Var, fy2 fy2Var) {
        super(yy2Var, str, l23Var, fy2Var);
        yy2Var.getClass();
        str.getClass();
        l23Var.getClass();
        fy2Var.getClass();
        this.w = hw2.t(fc3.k, new nz2(this, (byte) 3));
    }

    @Override // com.aibrowser.runtime.o43, com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        return new x33(yy2Var, this.n, this.p, fy2Var);
    }

    @Override // com.aibrowser.runtime.jz2
    public final ez2 c() {
        return (w33) this.w.getValue();
    }
}
