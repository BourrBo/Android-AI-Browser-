package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class rt5 extends kq3 implements z53 {
    public float A;
    public float B;
    public boolean C;
    public float y;
    public float z;

    @Override // com.aibrowser.runtime.z53
    public final int F0(gj3 gj3Var, vl3 vl3Var, int i) {
        long jE1 = e1(gj3Var);
        if (tz0.f(jE1)) {
            return tz0.h(jE1);
        }
        if (!this.C) {
            i = uz0.f(jE1, i);
        }
        return uz0.g(jE1, vl3Var.q(i));
    }

    @Override // com.aibrowser.runtime.z53
    public final int I0(gj3 gj3Var, vl3 vl3Var, int i) {
        long jE1 = e1(gj3Var);
        if (tz0.e(jE1)) {
            return tz0.g(jE1);
        }
        if (!this.C) {
            i = uz0.g(jE1, i);
        }
        return uz0.f(jE1, vl3Var.b(i));
    }

    @Override // com.aibrowser.runtime.z53
    public final int M0(gj3 gj3Var, vl3 vl3Var, int i) {
        long jE1 = e1(gj3Var);
        if (tz0.f(jE1)) {
            return tz0.h(jE1);
        }
        if (!this.C) {
            i = uz0.f(jE1, i);
        }
        return uz0.g(jE1, vl3Var.w(i));
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        int iJ;
        int iH;
        int i;
        int iG;
        long jA;
        long jE1 = e1(cm3Var);
        if (this.C) {
            jA = uz0.e(j, jE1);
        } else {
            if (Float.isNaN(this.y)) {
                iJ = tz0.j(j);
                int iH2 = tz0.h(jE1);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = tz0.j(jE1);
            }
            if (Float.isNaN(this.A)) {
                iH = tz0.h(j);
                int iJ2 = tz0.j(jE1);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = tz0.h(jE1);
            }
            if (Float.isNaN(this.z)) {
                i = tz0.i(j);
                int iG2 = tz0.g(jE1);
                if (i > iG2) {
                    i = iG2;
                }
            } else {
                i = tz0.i(jE1);
            }
            if (Float.isNaN(this.B)) {
                iG = tz0.g(j);
                int i2 = tz0.i(jE1);
                if (iG < i2) {
                    iG = i2;
                }
            } else {
                iG = tz0.g(jE1);
            }
            jA = uz0.a(iJ, iH, i, iG);
        }
        um4 um4VarF = vl3Var.F(jA);
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new kd(um4VarF, (byte) 5));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    public final long e1(cm3 cm3Var) {
        int iB0;
        int iB1;
        int iB2;
        int i = 0;
        if (Float.isNaN(this.A)) {
            iB0 = Integer.MAX_VALUE;
        } else {
            iB0 = cm3Var.B0(this.A);
            if (iB0 < 0) {
                iB0 = 0;
            }
        }
        if (Float.isNaN(this.B)) {
            iB1 = Integer.MAX_VALUE;
        } else {
            iB1 = cm3Var.B0(this.B);
            if (iB1 < 0) {
                iB1 = 0;
            }
        }
        if (Float.isNaN(this.y)) {
            iB2 = 0;
        } else {
            iB2 = cm3Var.B0(this.y);
            if (iB2 < 0) {
                iB2 = 0;
            }
            if (iB2 > iB0) {
                iB2 = iB0;
            }
            if (iB2 == Integer.MAX_VALUE) {
                iB2 = 0;
            }
        }
        if (!Float.isNaN(this.z)) {
            int iB3 = cm3Var.B0(this.z);
            if (iB3 < 0) {
                iB3 = 0;
            }
            if (iB3 > iB1) {
                iB3 = iB1;
            }
            if (iB3 != Integer.MAX_VALUE) {
                i = iB3;
            }
        }
        return uz0.a(iB2, iB0, i, iB1);
    }

    @Override // com.aibrowser.runtime.z53
    public final int p(gj3 gj3Var, vl3 vl3Var, int i) {
        long jE1 = e1(gj3Var);
        if (tz0.e(jE1)) {
            return tz0.g(jE1);
        }
        if (!this.C) {
            i = uz0.g(jE1, i);
        }
        return uz0.f(jE1, vl3Var.V(i));
    }
}
