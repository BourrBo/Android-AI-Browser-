package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ze1 extends xe1 {
    public final b73 A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze1(yy2 yy2Var, su4 su4Var, fy2 fy2Var) {
        super(yy2Var, su4Var, fy2Var);
        yy2Var.getClass();
        fy2Var.getClass();
        this.A = hw2.t(fc3.k, new d2(this, (byte) 14));
    }

    @Override // com.aibrowser.runtime.xe1
    public final le1 Z() {
        return (ye1) this.A.getValue();
    }

    @Override // com.aibrowser.runtime.r25
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public ze1 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        return new ze1(yy2Var, W(), fy2Var);
    }

    @Override // com.aibrowser.runtime.yz2
    public final tz2 b() {
        return (ye1) this.A.getValue();
    }
}
