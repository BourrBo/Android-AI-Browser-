package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class te1 extends xe1 implements xz2 {
    public final b73 A;

    public te1(yy2 yy2Var, String str, String str2, Object obj) {
        super(yy2Var, str, str2, null, obj, fy2.j);
        re1 re1Var = new re1(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.A = hw2.t(fc3Var, re1Var);
        hw2.t(fc3Var, new re1(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return get(obj);
    }

    @Override // com.aibrowser.runtime.xe1
    public final le1 Z() {
        return (se1) this.A.getValue();
    }

    @Override // com.aibrowser.runtime.r25
    /* JADX INFO: renamed from: a0 */
    public te1 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        return new te1(yy2Var, W(), fy2Var);
    }

    @Override // com.aibrowser.runtime.yz2
    public final tz2 b() {
        return (se1) this.A.getValue();
    }

    @Override // com.aibrowser.runtime.xz2
    public final Object get(Object obj) {
        return ((se1) this.A.getValue()).T(obj);
    }

    @Override // com.aibrowser.runtime.yz2
    public final wz2 b() {
        return (se1) this.A.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te1(yy2 yy2Var, su4 su4Var, fy2 fy2Var) {
        super(yy2Var, su4Var, fy2Var);
        yy2Var.getClass();
        fy2Var.getClass();
        re1 re1Var = new re1(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.A = hw2.t(fc3Var, re1Var);
        hw2.t(fc3Var, new re1(this, (byte) 1));
    }
}
