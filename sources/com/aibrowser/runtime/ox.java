package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ox extends kq3 implements z53 {
    public float y;

    @Override // com.aibrowser.runtime.z53
    public final int F0(gj3 gj3Var, vl3 vl3Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.y) : vl3Var.q(i);
    }

    @Override // com.aibrowser.runtime.z53
    public final int I0(gj3 gj3Var, vl3 vl3Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.y) : vl3Var.b(i);
    }

    @Override // com.aibrowser.runtime.z53
    public final int M0(gj3 gj3Var, vl3 vl3Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.y) : vl3Var.w(i);
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        long jF1 = f1(j, true);
        if (eo2.a(jF1, 0L)) {
            jF1 = e1(j, true);
            if (eo2.a(jF1, 0L)) {
                jF1 = h1(j, true);
                if (eo2.a(jF1, 0L)) {
                    jF1 = g1(j, true);
                    if (eo2.a(jF1, 0L)) {
                        jF1 = f1(j, false);
                        if (eo2.a(jF1, 0L)) {
                            jF1 = e1(j, false);
                            if (eo2.a(jF1, 0L)) {
                                jF1 = h1(j, false);
                                if (eo2.a(jF1, 0L)) {
                                    jF1 = g1(j, false);
                                    if (eo2.a(jF1, 0L)) {
                                        jF1 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!eo2.a(jF1, 0L)) {
            int i = (int) (jF1 >> 32);
            int i2 = (int) (4294967295L & jF1);
            if (!((i >= 0) & (i2 >= 0))) {
                tl2.a("width and height must be >= 0");
            }
            j = uz0.h(i, i, i2, i2);
        }
        um4 um4VarF = vl3Var.F(j);
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new l0(um4VarF, (byte) 1));
    }

    public final long e1(long j, boolean z) {
        int iRound;
        int iG = tz0.g(j);
        if (iG == Integer.MAX_VALUE || (iRound = Math.round(iG * this.y)) <= 0) {
            return 0L;
        }
        if (!z || hz6.b(j, iRound, iG)) {
            return (((long) iRound) << 32) | (((long) iG) & 4294967295L);
        }
        return 0L;
    }

    public final long f1(long j, boolean z) {
        int iRound;
        int iH = tz0.h(j);
        if (iH == Integer.MAX_VALUE || (iRound = Math.round(iH / this.y)) <= 0) {
            return 0L;
        }
        if (!z || hz6.b(j, iH, iRound)) {
            return (((long) iH) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    public final long g1(long j, boolean z) {
        int i = tz0.i(j);
        int iRound = Math.round(i * this.y);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || hz6.b(j, iRound, i)) {
            return (((long) iRound) << 32) | (((long) i) & 4294967295L);
        }
        return 0L;
    }

    public final long h1(long j, boolean z) {
        int iJ = tz0.j(j);
        int iRound = Math.round(iJ / this.y);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || hz6.b(j, iJ, iRound)) {
            return (((long) iJ) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    @Override // com.aibrowser.runtime.z53
    public final int p(gj3 gj3Var, vl3 vl3Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.y) : vl3Var.V(i);
    }
}
