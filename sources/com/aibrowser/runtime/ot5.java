package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ot5 extends c63 {
    public boolean B;
    public qx5 y;
    public long z = -9223372034707292160L;
    public long A = uz0.b(0, 0, 0, 0, 15);
    public final hi4 C = ip2.A(null);

    public ot5(qx5 qx5Var) {
        this.y = qx5Var;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        this.z = -9223372034707292160L;
        this.B = false;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void Y0() {
        this.C.setValue(null);
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        um4 um4VarF;
        mt5 mt5Var;
        long jD;
        mt5 mt5Var2;
        if (cm3Var.i0()) {
            this.A = j;
            this.B = true;
            um4VarF = vl3Var.F(j);
        } else {
            um4VarF = vl3Var.F(this.B ? this.A : j);
        }
        um4 um4Var = um4VarF;
        char c = ' ';
        long j2 = (((long) um4Var.l) & 4294967295L) | (((long) um4Var.k) << 32);
        if (cm3Var.i0()) {
            this.z = j2;
            c = ' ';
            jD = j2;
            j2 = jD;
        } else {
            long j3 = !eo2.a(this.z, -9223372034707292160L) ? this.z : j2;
            hi4 hi4Var = this.C;
            mt5 mt5Var3 = (mt5) hi4Var.getValue();
            if (mt5Var3 != null) {
                al alVar = mt5Var3.a;
                boolean z = (eo2.a(j3, ((eo2) alVar.d()).a) || ((Boolean) alVar.d.getValue()).booleanValue()) ? false : true;
                if (!eo2.a(j3, ((eo2) alVar.e.getValue()).a) || z) {
                    mt5Var3.b = ((eo2) alVar.d()).a;
                    mt5Var2 = mt5Var3;
                    qp2.U(S0(), null, null, new hs(mt5Var2, j3, this, null, (byte) 3), 3);
                } else {
                    mt5Var2 = mt5Var3;
                }
                mt5Var = mt5Var2;
            } else {
                long j4 = j3;
                mt5Var = new mt5(new al(new eo2(j4), t60.T, new eo2(4294967297L), 8), j4);
            }
            hi4Var.setValue(mt5Var);
            jD = uz0.d(j, ((eo2) mt5Var.a.d()).a);
        }
        int i = (int) (jD >> c);
        int i2 = (int) (jD & 4294967295L);
        return cm3Var.Z(i, i2, mq1.k, new nt5(this, j2, i, i2, cm3Var, um4Var));
    }
}
