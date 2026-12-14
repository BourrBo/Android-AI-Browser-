package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bs3 implements am3 {
    public final rf3 a;

    public bs3(rf3 rf3Var) {
        this.a = rf3Var;
    }

    @Override // com.aibrowser.runtime.am3
    public final int a(jp2 jp2Var, List list, int i) {
        ArrayList arrayListA = mq8.a(jp2Var);
        this.a.getClass();
        return rf3.b(jp2Var, arrayListA, i, of3.r);
    }

    @Override // com.aibrowser.runtime.am3
    public final int c(jp2 jp2Var, List list, int i) {
        ArrayList arrayListA = mq8.a(jp2Var);
        this.a.getClass();
        return rf3.b(jp2Var, arrayListA, i, qf3.r);
    }

    @Override // com.aibrowser.runtime.am3
    public final int d(jp2 jp2Var, List list, int i) {
        ArrayList arrayListA = mq8.a(jp2Var);
        this.a.getClass();
        return rf3.a(jp2Var, arrayListA, i, nf3.r);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bs3) && qp2.o(this.a, ((bs3) obj).a);
    }

    @Override // com.aibrowser.runtime.am3
    public final int g(jp2 jp2Var, List list, int i) {
        ArrayList arrayListA = mq8.a(jp2Var);
        this.a.getClass();
        return rf3.a(jp2Var, arrayListA, i, pf3.r);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // com.aibrowser.runtime.am3
    public final bm3 i(cm3 cm3Var, List list, long j) {
        int i;
        ArrayList arrayListA = mq8.a(cm3Var);
        this.a.getClass();
        List list2 = (List) arrayListA.get(0);
        List list3 = (List) arrayListA.get(1);
        List list4 = (List) arrayListA.get(2);
        List list5 = (List) arrayListA.get(3);
        List list6 = (List) arrayListA.get(4);
        long jA = tz0.a(j, 0, 0, 0, 0, 10);
        int iB0 = cm3Var.B0(32.0f);
        vl3 vl3Var = (vl3) is0.F0(list5);
        int iQ = vl3Var != null ? vl3Var.q(tz0.g(j)) : 0;
        vl3 vl3Var2 = (vl3) is0.F0(list6);
        int iM = hq2.M(tz0.h(jA), iQ + (vl3Var2 != null ? vl3Var2.q(tz0.g(j)) : 0) + iB0);
        vl3 vl3Var3 = (vl3) is0.F0(list4);
        long jI = uz0.i(jA, -iB0, -cm3Var.B0(((((is0.F0(list3) != null) && (is0.F0(list4) != null)) || ((vl3Var3 != null ? vl3Var3.V(iM) : 0) > cm3Var.w0(vp2.l(30)))) ? 12.0f : 8.0f) * 2.0f));
        vl3 vl3Var4 = (vl3) is0.F0(list5);
        um4 um4VarF = vl3Var4 != null ? vl3Var4.F(jI) : null;
        int i2 = um4VarF != null ? um4VarF.k : 0;
        vl3 vl3Var5 = (vl3) is0.F0(list6);
        um4 um4VarF2 = vl3Var5 != null ? vl3Var5.F(uz0.j(jI, -i2, 0, 2)) : null;
        int i3 = i2 + (um4VarF2 != null ? um4VarF2.k : 0);
        vl3 vl3Var6 = (vl3) is0.F0(list2);
        um4 um4VarF3 = vl3Var6 != null ? vl3Var6.F(uz0.j(jI, -i3, 0, 2)) : null;
        int i4 = um4VarF3 != null ? um4VarF3.l : 0;
        vl3 vl3Var7 = (vl3) is0.F0(list4);
        um4 um4VarF4 = vl3Var7 != null ? vl3Var7.F(uz0.i(jI, -i3, -i4)) : null;
        int i5 = i4 + (um4VarF4 != null ? um4VarF4.l : 0);
        boolean z = (um4VarF4 == null || um4VarF4.W(fb.a) == um4VarF4.W(fb.b)) ? false : true;
        vl3 vl3Var8 = (vl3) is0.F0(list3);
        um4 um4VarF5 = vl3Var8 != null ? vl3Var8.F(uz0.i(jI, -i3, -i5)) : null;
        boolean z2 = um4VarF5 != null;
        boolean z3 = um4VarF4 != null;
        if ((z2 && z3) || z) {
            i = 3;
        } else {
            i = (z2 || z3) ? 2 : 1;
        }
        float f = i == 3 ? 12.0f : 8.0f;
        float f2 = f * 2.0f;
        final int iH = tz0.d(j) ? tz0.h(j) : iB0 + (um4VarF != null ? um4VarF.k : 0) + Math.max(um4VarF3 != null ? um4VarF3.k : 0, Math.max(um4VarF5 != null ? um4VarF5.k : 0, um4VarF4 != null ? um4VarF4.k : 0)) + (um4VarF2 != null ? um4VarF2.k : 0);
        final um4 um4Var = um4VarF5;
        float f3 = f;
        final int iD = vp8.d(cm3Var, um4VarF != null ? um4VarF.l : 0, um4VarF2 != null ? um4VarF2.l : 0, um4VarF3 != null ? um4VarF3.l : 0, um4VarF5 != null ? um4VarF5.l : 0, um4VarF4 != null ? um4VarF4.l : 0, i, cm3Var.B0(f2), j);
        final boolean z4 = i == 3;
        final int iB1 = cm3Var.B0(16.0f);
        final int iB2 = cm3Var.B0(16.0f);
        final int iB3 = cm3Var.B0(f3);
        final um4 um4Var2 = um4VarF2;
        final um4 um4Var3 = um4VarF3;
        final um4 um4Var4 = um4VarF4;
        final um4 um4Var5 = um4VarF;
        return cm3Var.Z(iH, iD, mq1.k, new k82() { // from class: com.aibrowser.runtime.kf3
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                int iRound;
                tm4 tm4Var = (tm4) obj;
                um4 um4Var6 = um4Var5;
                int i6 = iB1;
                boolean z5 = z4;
                int iRound2 = iB3;
                int i7 = iD;
                if (um4Var6 != null) {
                    tm4.i(tm4Var, um4Var6, i6, z5 ? iRound2 : Math.round(((i7 - um4Var6.l) / 2.0f) * 1.0f));
                }
                int i8 = i6 + (um4Var6 != null ? um4Var6.k : 0);
                um4 um4Var7 = um4Var3;
                um4 um4Var8 = um4Var;
                um4 um4Var9 = um4Var4;
                if (z5) {
                    iRound = iRound2;
                } else {
                    iRound = Math.round(((i7 - (((um4Var7 != null ? um4Var7.l : 0) + (um4Var8 != null ? um4Var8.l : 0)) + (um4Var9 != null ? um4Var9.l : 0))) / 2.0f) * 1.0f);
                }
                if (um4Var8 != null) {
                    tm4.i(tm4Var, um4Var8, i8, iRound);
                }
                int i9 = iRound + (um4Var8 != null ? um4Var8.l : 0);
                if (um4Var7 != null) {
                    tm4.i(tm4Var, um4Var7, i8, i9);
                }
                int i10 = i9 + (um4Var7 != null ? um4Var7.l : 0);
                if (um4Var9 != null) {
                    tm4.i(tm4Var, um4Var9, i8, i10);
                }
                um4 um4Var10 = um4Var2;
                if (um4Var10 != null) {
                    int i11 = (iH - iB2) - um4Var10.k;
                    if (!z5) {
                        iRound2 = Math.round(((i7 - um4Var10.l) / 2.0f) * 1.0f);
                    }
                    tm4.i(tm4Var, um4Var10, i11, iRound2);
                }
                return nm6.a;
            }
        });
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.a + ")";
    }
}
