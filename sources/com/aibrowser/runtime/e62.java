package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e62 implements cy1 {
    public static final List b = qp2.W(0, 0, 0, 0, 0, 0, 0, 0, 0);
    public final q0 a;

    static {
        qp2.W(2, 1, 0, 2, 1, 0, 2, 1, 0);
    }

    public e62() {
        b.getClass();
        xa2 xa2Var = yd6.d;
        xa2Var.getClass();
        this.a = xa2Var;
    }

    @Override // com.aibrowser.runtime.cy1
    public final ey0 a() {
        return new ey0();
    }

    @Override // com.aibrowser.runtime.cy1
    public final qi4 b() {
        q0 q0Var = this.a;
        return new qi4(qp2.V(new n14(qp2.V(new qz0(q0Var.a(), q0Var.c())))), lq1.k);
    }

    @Override // com.aibrowser.runtime.cy1
    public final q0 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return obj instanceof e62;
    }

    public final int hashCode() {
        return 40;
    }
}
