package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nn6 extends kq3 implements z53 {
    public float y;
    public float z;

    @Override // com.aibrowser.runtime.z53
    public final int F0(gj3 gj3Var, vl3 vl3Var, int i) {
        int iQ = vl3Var.q(i);
        int iB0 = !Float.isNaN(this.y) ? gj3Var.B0(this.y) : 0;
        return iQ < iB0 ? iB0 : iQ;
    }

    @Override // com.aibrowser.runtime.z53
    public final int I0(gj3 gj3Var, vl3 vl3Var, int i) {
        int iB = vl3Var.b(i);
        int iB0 = !Float.isNaN(this.z) ? gj3Var.B0(this.z) : 0;
        return iB < iB0 ? iB0 : iB;
    }

    @Override // com.aibrowser.runtime.z53
    public final int M0(gj3 gj3Var, vl3 vl3Var, int i) {
        int iW = vl3Var.w(i);
        int iB0 = !Float.isNaN(this.y) ? gj3Var.B0(this.y) : 0;
        return iW < iB0 ? iB0 : iW;
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        int iJ;
        int i;
        if (Float.isNaN(this.y) || tz0.j(j) != 0) {
            iJ = tz0.j(j);
        } else {
            int iB0 = cm3Var.B0(this.y);
            iJ = tz0.h(j);
            if (iB0 < 0) {
                iB0 = 0;
            }
            if (iB0 <= iJ) {
                iJ = iB0;
            }
        }
        int iH = tz0.h(j);
        if (Float.isNaN(this.z) || tz0.i(j) != 0) {
            i = tz0.i(j);
        } else {
            int iB1 = cm3Var.B0(this.z);
            i = tz0.g(j);
            int i2 = iB1 >= 0 ? iB1 : 0;
            if (i2 <= i) {
                i = i2;
            }
        }
        um4 um4VarF = vl3Var.F(uz0.a(iJ, iH, i, tz0.g(j)));
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new kd(um4VarF, (byte) 9));
    }

    @Override // com.aibrowser.runtime.z53
    public final int p(gj3 gj3Var, vl3 vl3Var, int i) {
        int iV = vl3Var.V(i);
        int iB0 = !Float.isNaN(this.z) ? gj3Var.B0(this.z) : 0;
        return iV < iB0 ? iB0 : iV;
    }
}
