package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ui2 extends dh4 {
    public final ni2 p;

    public ui2(ni2 ni2Var) {
        this.p = ni2Var;
    }

    @Override // com.aibrowser.runtime.dh4
    public final long h() {
        ni2 ni2Var = this.p;
        int iB = ni2Var.b();
        float f = iB > 0 ? iB : Float.NaN;
        int iA = ni2Var.a();
        return (((long) Float.floatToRawIntBits(iA > 0 ? iA : Float.NaN)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32);
    }

    @Override // com.aibrowser.runtime.dh4
    public final void i(k63 k63Var) {
        rl0 rl0Var = k63Var.k;
        ni2 ni2Var = this.p;
        int iB = ni2Var.b();
        float fIntBitsToFloat = iB > 0 ? Float.intBitsToFloat((int) (rl0Var.h() >> 32)) / iB : 1.0f;
        int iA = ni2Var.a();
        float fIntBitsToFloat2 = iA > 0 ? Float.intBitsToFloat((int) (rl0Var.h() & 4294967295L)) / iA : 1.0f;
        kr krVar = rl0Var.l;
        long jZ = krVar.z();
        krVar.v().e();
        try {
            ((d45) krVar.l).s(fIntBitsToFloat, fIntBitsToFloat2, 0L);
            ni2Var.e(vc.a(rl0Var.l.v()));
        } finally {
            ps4.u(krVar, jZ);
        }
    }
}
