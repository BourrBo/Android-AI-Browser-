package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jr2 extends s25 implements uz2 {
    public final /* synthetic */ lr2 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr2(lr2 lr2Var) {
        super(fy2.j);
        this.m = lr2Var;
    }

    @Override // com.aibrowser.runtime.r25
    public final yy2 D() {
        return this.m.m;
    }

    @Override // com.aibrowser.runtime.r25
    public final Object H() {
        return null;
    }

    @Override // com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        throw new IllegalStateException("Property accessors can only be copied by copying the corresponding property");
    }

    @Override // com.aibrowser.runtime.r25
    public final boolean Q() {
        return false;
    }

    @Override // com.aibrowser.runtime.sz2
    public final yz2 S() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        return this.m.n;
    }

    @Override // com.aibrowser.runtime.ey2
    public final k03 e() {
        return k03.k;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jr2) {
            return this.m.equals(((jr2) obj).m);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.ey2
    public final List g() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return "<get-entries>";
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.d03
    public final List getTypeParameters() {
        return lq1.k;
    }

    public final int hashCode() {
        return this.m.hashCode();
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.zy2
    public final boolean i() {
        return false;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean j() {
        return false;
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        return this.m.k();
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean l() {
        return false;
    }

    @Override // com.aibrowser.runtime.r25
    public final eq3 n() {
        return eq3.FINAL;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean p() {
        return false;
    }

    @Override // com.aibrowser.runtime.s25, com.aibrowser.runtime.r25
    public final List r() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return this.m.p;
    }

    @Override // com.aibrowser.runtime.zy2
    public final boolean t() {
        return false;
    }

    public final String toString() {
        return "getter of " + this.m;
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 y() {
        return null;
    }
}
