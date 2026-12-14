package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class as2 extends s25 implements zy2, sz2 {
    public as2() {
        super(fy2.j);
    }

    @Override // com.aibrowser.runtime.r25
    public final yy2 D() {
        return U().m;
    }

    @Override // com.aibrowser.runtime.r25
    public final Object H() {
        return U().o;
    }

    @Override // com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        throw new IllegalStateException("Property accessors can only be copied by copying the corresponding property");
    }

    @Override // com.aibrowser.runtime.r25
    public final boolean Q() {
        return U().Q();
    }

    public abstract ds2 U();

    @Override // com.aibrowser.runtime.ey2
    public final k03 e() {
        return U().e();
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.d03
    public final List getTypeParameters() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.zy2
    public final boolean i() {
        return false;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean j() {
        return false;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean l() {
        return false;
    }

    @Override // com.aibrowser.runtime.r25
    public final eq3 n() {
        U().getClass();
        return eq3.FINAL;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean p() {
        return false;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean t() {
        return false;
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 y() {
        return null;
    }
}
