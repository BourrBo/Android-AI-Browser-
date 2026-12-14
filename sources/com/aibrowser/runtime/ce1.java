package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ce1 extends we1 implements jz2 {
    public final b73 B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce1(yy2 yy2Var, su4 su4Var, fy2 fy2Var) {
        super(yy2Var, su4Var, fy2Var);
        yy2Var.getClass();
        fy2Var.getClass();
        this.B = hw2.t(fc3.k, new d2(this, (byte) 12));
    }

    @Override // com.aibrowser.runtime.we1, com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        return new ce1(yy2Var, W(), fy2Var);
    }

    @Override // com.aibrowser.runtime.we1
    /* JADX INFO: renamed from: a0 */
    public final we1 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        return new ce1(yy2Var, W(), fy2Var);
    }

    @Override // com.aibrowser.runtime.jz2
    public final ez2 c() {
        return (be1) this.B.getValue();
    }
}
