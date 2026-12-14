package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gt0 implements am3, ia5 {
    public final qw a;
    public final v30 b;

    public gt0(qw qwVar, v30 v30Var) {
        this.a = qwVar;
        this.b = v30Var;
    }

    @Override // com.aibrowser.runtime.am3
    public final int a(jp2 jp2Var, List list, int i) {
        return sl8.f(i, jp2Var.B0(this.a.b()), list);
    }

    @Override // com.aibrowser.runtime.ia5
    public final long b(int i, int i2, int i3, boolean z) {
        return !z ? uz0.a(0, i3, i, i2) : rl3.F(0, i3, i, i2);
    }

    @Override // com.aibrowser.runtime.am3
    public final int c(jp2 jp2Var, List list, int i) {
        return sl8.h(i, jp2Var.B0(this.a.b()), list);
    }

    @Override // com.aibrowser.runtime.am3
    public final int d(jp2 jp2Var, List list, int i) {
        return sl8.e(i, jp2Var.B0(this.a.b()), list);
    }

    @Override // com.aibrowser.runtime.ia5
    public final void e(int i, cm3 cm3Var, int[] iArr, int[] iArr2) {
        this.a.g(i, cm3Var, iArr, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gt0)) {
            return false;
        }
        gt0 gt0Var = (gt0) obj;
        return this.a.equals(gt0Var.a) && this.b.equals(gt0Var.b);
    }

    @Override // com.aibrowser.runtime.ia5
    public final int f(um4 um4Var) {
        return um4Var.k;
    }

    @Override // com.aibrowser.runtime.am3
    public final int g(jp2 jp2Var, List list, int i) {
        return sl8.g(i, jp2Var.B0(this.a.b()), list);
    }

    @Override // com.aibrowser.runtime.ia5
    public final bm3 h(final um4[] um4VarArr, final cm3 cm3Var, final int[] iArr, int i, final int i2) {
        return cm3Var.Z(i2, i, mq1.k, new k82() { // from class: com.aibrowser.runtime.ft0
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                tm4 tm4Var = (tm4) obj;
                um4[] um4VarArr2 = um4VarArr;
                int length = um4VarArr2.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    um4 um4Var = um4VarArr2[i3];
                    int i5 = i4 + 1;
                    um4Var.getClass();
                    Object objJ = um4Var.J();
                    ja5 ja5Var = objJ instanceof ja5 ? (ja5) objJ : null;
                    p53 layoutDirection = cm3Var.getLayoutDirection();
                    p31 p31Var = ja5Var != null ? ja5Var.c : null;
                    int i6 = i2;
                    tm4.f(tm4Var, um4Var, p31Var != null ? p31Var.a(i6, um4Var.k, layoutDirection) : this.b.a(um4Var.k, i6, layoutDirection), iArr[i4]);
                    i3++;
                    i4 = i5;
                }
                return nm6.a;
            }
        });
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    @Override // com.aibrowser.runtime.am3
    public final bm3 i(cm3 cm3Var, List list, long j) {
        return vp2.q(this, tz0.i(j), tz0.j(j), tz0.g(j), tz0.h(j), cm3Var.B0(this.a.b()), cm3Var, list, new um4[list.size()], list.size());
    }

    @Override // com.aibrowser.runtime.ia5
    public final int j(um4 um4Var) {
        return um4Var.l;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.a + ", horizontalAlignment=" + this.b + ")";
    }
}
