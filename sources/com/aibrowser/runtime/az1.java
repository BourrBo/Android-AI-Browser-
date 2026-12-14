package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class az1 extends kq3 implements z53 {
    public ai1 y;
    public float z;

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        int iJ;
        int iH;
        int iG;
        int i;
        if (!tz0.d(j) || this.y == ai1.k) {
            iJ = tz0.j(j);
            iH = tz0.h(j);
        } else {
            int iRound = Math.round(tz0.h(j) * this.z);
            int iJ2 = tz0.j(j);
            iJ = tz0.h(j);
            if (iRound < iJ2) {
                iRound = iJ2;
            }
            if (iRound <= iJ) {
                iJ = iRound;
            }
            iH = iJ;
        }
        if (!tz0.c(j) || this.y == ai1.l) {
            int i2 = tz0.i(j);
            int iG2 = tz0.g(j);
            iG = i2;
            i = iG2;
        } else {
            int iRound2 = Math.round(tz0.g(j) * this.z);
            int i3 = tz0.i(j);
            iG = tz0.g(j);
            if (iRound2 < i3) {
                iRound2 = i3;
            }
            if (iRound2 <= iG) {
                iG = iRound2;
            }
            i = iG;
        }
        um4 um4VarF = vl3Var.F(uz0.a(iJ, iH, iG, i));
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new kd(um4VarF, (byte) 1));
    }
}
