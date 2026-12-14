package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class i43 extends m43 implements vz2 {
    public final b73 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i43(yy2 yy2Var, String str, Object obj, l23 l23Var, fy2 fy2Var) {
        super(yy2Var, str, obj, l23Var, fy2Var);
        yy2Var.getClass();
        str.getClass();
        l23Var.getClass();
        fy2Var.getClass();
        g43 g43Var = new g43(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.v = hw2.t(fc3Var, g43Var);
        hw2.t(fc3Var, new g43(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.r25
    public r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        return new i43(yy2Var, this.n, dk0.k, this.p, fy2Var);
    }

    @Override // com.aibrowser.runtime.m43
    public final d43 V() {
        return (h43) this.v.getValue();
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        return get();
    }

    @Override // com.aibrowser.runtime.yz2
    public final tz2 b() {
        return (h43) this.v.getValue();
    }

    @Override // com.aibrowser.runtime.vz2
    public final Object get() {
        return ((h43) this.v.getValue()).T(new Object[0]);
    }

    @Override // com.aibrowser.runtime.yz2
    public final uz2 b() {
        return (h43) this.v.getValue();
    }
}
