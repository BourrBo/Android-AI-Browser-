package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class la5 implements am3, ia5 {
    public final ow a;
    public final w30 b;

    public la5(ow owVar, w30 w30Var) {
        this.a = owVar;
        this.b = w30Var;
    }

    @Override // com.aibrowser.runtime.am3
    public final int a(jp2 jp2Var, List list, int i) {
        return sl8.b(i, jp2Var.B0(this.a.b()), list);
    }

    @Override // com.aibrowser.runtime.ia5
    public final long b(int i, int i2, int i3, boolean z) {
        return !z ? uz0.a(i, i2, 0, i3) : rl3.G(i, i2, 0, i3);
    }

    @Override // com.aibrowser.runtime.am3
    public final int c(jp2 jp2Var, List list, int i) {
        return sl8.d(i, jp2Var.B0(this.a.b()), list);
    }

    @Override // com.aibrowser.runtime.am3
    public final int d(jp2 jp2Var, List list, int i) {
        return sl8.a(i, jp2Var.B0(this.a.b()), list);
    }

    @Override // com.aibrowser.runtime.ia5
    public final void e(int i, cm3 cm3Var, int[] iArr, int[] iArr2) {
        this.a.c0(cm3Var, i, iArr, cm3Var.getLayoutDirection(), iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof la5)) {
            return false;
        }
        la5 la5Var = (la5) obj;
        return this.a.equals(la5Var.a) && qp2.o(this.b, la5Var.b);
    }

    @Override // com.aibrowser.runtime.ia5
    public final int f(um4 um4Var) {
        return um4Var.l;
    }

    @Override // com.aibrowser.runtime.am3
    public final int g(jp2 jp2Var, List list, int i) {
        return sl8.c(i, jp2Var.B0(this.a.b()), list);
    }

    @Override // com.aibrowser.runtime.ia5
    public final bm3 h(um4[] um4VarArr, cm3 cm3Var, int[] iArr, int i, int i2) {
        return cm3Var.Z(i, i2, mq1.k, new nd1(um4VarArr, this, i2, iArr));
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    @Override // com.aibrowser.runtime.am3
    public final bm3 i(cm3 cm3Var, List list, long j) {
        return vp2.q(this, tz0.j(j), tz0.i(j), tz0.h(j), tz0.g(j), cm3Var.B0(this.a.b()), cm3Var, list, new um4[list.size()], list.size());
    }

    @Override // com.aibrowser.runtime.ia5
    public final int j(um4 um4Var) {
        return um4Var.k;
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.a + ", verticalAlignment=" + this.b + ")";
    }
}
