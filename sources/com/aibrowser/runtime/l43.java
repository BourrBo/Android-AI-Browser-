package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class l43 extends m43 implements xz2 {
    public final b73 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l43(yy2 yy2Var, String str, Object obj, l23 l23Var, fy2 fy2Var) {
        super(yy2Var, str, obj, l23Var, fy2Var);
        yy2Var.getClass();
        str.getClass();
        l23Var.getClass();
        fy2Var.getClass();
        j43 j43Var = new j43(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.v = hw2.t(fc3Var, j43Var);
        hw2.t(fc3Var, new j43(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return get(obj);
    }

    @Override // com.aibrowser.runtime.r25
    public r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        return new l43(yy2Var, this.n, dk0.k, this.p, fy2Var);
    }

    @Override // com.aibrowser.runtime.m43
    public final d43 V() {
        return (k43) this.v.getValue();
    }

    @Override // com.aibrowser.runtime.yz2
    public final tz2 b() {
        return (k43) this.v.getValue();
    }

    @Override // com.aibrowser.runtime.xz2
    public final Object get(Object obj) {
        return ((k43) this.v.getValue()).T(obj);
    }

    @Override // com.aibrowser.runtime.yz2
    public final wz2 b() {
        return (k43) this.v.getValue();
    }
}
