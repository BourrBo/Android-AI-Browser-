package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pd6 extends kq3 implements z53 {
    public qx5 A;
    public boolean B;
    public al C;
    public al D;
    public float E;
    public float F;
    public gt3 y;
    public boolean z;

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        qp2.U(S0(), null, null, new nv((byte) 2, null, this), 3);
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        float f;
        float f2 = pj6.c0;
        boolean z = (vl3Var.b(tz0.h(j)) == 0 || vl3Var.w(tz0.g(j)) == 0) ? false : true;
        if (this.B) {
            f = pj6.V;
        } else {
            f = (z || this.z) ? j36.a : j36.b;
        }
        float fM0 = cm3Var.m0(f);
        al alVar = this.D;
        int iFloatValue = (int) (alVar != null ? ((Number) alVar.d()).floatValue() : fM0);
        if (!((iFloatValue >= 0) & (iFloatValue >= 0))) {
            tl2.a("width and height must be >= 0");
        }
        final um4 um4VarF = vl3Var.F(uz0.h(iFloatValue, iFloatValue, iFloatValue, iFloatValue));
        final float fM1 = cm3Var.m0((j36.d - cm3Var.X(fM0)) / 2.0f);
        float fM2 = cm3Var.m0((j36.c - j36.a) - j36.e);
        boolean z2 = this.B;
        if (z2 && this.z) {
            fM1 = fM2 - cm3Var.m0(f2);
        } else if (z2 && !this.z) {
            fM1 = cm3Var.m0(f2);
        } else if (this.z) {
            fM1 = fM2;
        }
        al alVar2 = this.D;
        Float f3 = alVar2 != null ? (Float) alVar2.e.getValue() : null;
        if (f3 == null || f3.floatValue() != fM0) {
            qp2.U(S0(), null, null, new od6(this, fM0, null, (byte) 0), 3);
        }
        al alVar3 = this.C;
        Float f4 = alVar3 != null ? (Float) alVar3.e.getValue() : null;
        if (f4 == null || f4.floatValue() != fM1) {
            qp2.U(S0(), null, null, new od6(this, fM1, null, (byte) 1), 3);
        }
        if (Float.isNaN(this.F) && Float.isNaN(this.E)) {
            this.F = fM0;
            this.E = fM1;
        }
        return cm3Var.Z(iFloatValue, iFloatValue, mq1.k, new k82() { // from class: com.aibrowser.runtime.nd6
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                tm4 tm4Var = (tm4) obj;
                al alVar4 = this.C;
                tm4.i(tm4Var, um4VarF, (int) (alVar4 != null ? ((Number) alVar4.d()).floatValue() : fM1), 0);
                return nm6.a;
            }
        });
    }
}
