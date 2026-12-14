package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class j70 implements am3 {
    public final x30 a;
    public final boolean b;

    public j70(x30 x30Var, boolean z) {
        this.a = x30Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j70)) {
            return false;
        }
        j70 j70Var = (j70) obj;
        return this.a.equals(j70Var.a) && this.b == j70Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    @Override // com.aibrowser.runtime.am3
    public final bm3 i(final cm3 cm3Var, final List list, long j) {
        boolean zIsEmpty = list.isEmpty();
        mq1 mq1Var = mq1.k;
        if (zIsEmpty) {
            return cm3Var.Z(tz0.j(j), tz0.i(j), mq1Var, new t4((byte) 11));
        }
        long j2 = this.b ? j : j & (-8589934589L);
        if (list.size() == 1) {
            final vl3 vl3Var = (vl3) list.get(0);
            vl3Var.J();
            final um4 um4VarF = vl3Var.F(j2);
            final int iMax = Math.max(tz0.j(j), um4VarF.k);
            final int iMax2 = Math.max(tz0.i(j), um4VarF.l);
            return cm3Var.Z(iMax, iMax2, mq1Var, new k82() { // from class: com.aibrowser.runtime.h70
                @Override // com.aibrowser.runtime.k82
                public final Object A(Object obj) {
                    g70.d((tm4) obj, um4VarF, vl3Var, cm3Var.getLayoutDirection(), iMax, iMax2, this.a);
                    return nm6.a;
                }
            });
        }
        final um4[] um4VarArr = new um4[list.size()];
        final k15 k15Var = new k15();
        k15Var.k = tz0.j(j);
        final k15 k15Var2 = new k15();
        k15Var2.k = tz0.i(j);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            vl3 vl3Var2 = (vl3) list.get(i);
            vl3Var2.J();
            um4 um4VarF2 = vl3Var2.F(j2);
            um4VarArr[i] = um4VarF2;
            k15Var.k = Math.max(k15Var.k, um4VarF2.k);
            k15Var2.k = Math.max(k15Var2.k, um4VarF2.l);
        }
        return cm3Var.Z(k15Var.k, k15Var2.k, mq1Var, new k82() { // from class: com.aibrowser.runtime.i70
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                tm4 tm4Var = (tm4) obj;
                um4[] um4VarArr2 = um4VarArr;
                int length = um4VarArr2.length;
                int i2 = 0;
                int i3 = 0;
                while (i3 < length) {
                    int i4 = i2;
                    um4 um4Var = um4VarArr2[i3];
                    um4Var.getClass();
                    g70.d(tm4Var, um4Var, (vl3) list.get(i4), cm3Var.getLayoutDirection(), k15Var.k, k15Var2.k, this.a);
                    i3++;
                    i2 = i4 + 1;
                }
                return nm6.a;
            }
        });
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.a + ", propagateMinConstraints=" + this.b + ")";
    }
}
