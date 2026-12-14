package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wl extends c63 {
    public xl A;
    public um4 B;
    public um4 C;
    public long D = 0;
    public long E = 0;
    public final ul F = new ul(this, (byte) 1);
    public final ul G = new ul(this, (byte) 0);
    public long H = -9223372034707292160L;
    public ig6 y;
    public ku3 z;

    public wl(ig6 ig6Var, ku3 ku3Var, xl xlVar) {
        this.y = ig6Var;
        this.z = ku3Var;
        this.A = xlVar;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void Y0() {
        this.H = -9223372034707292160L;
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        long j2;
        um4 um4VarF = vl3Var.F(j);
        if (cm3Var.i0()) {
            j2 = (((long) um4VarF.k) << 32) | (((long) um4VarF.l) & 4294967295L);
        } else {
            ig6 ig6Var = this.y;
            int i = um4VarF.k;
            if (ig6Var == null) {
                j2 = (((long) i) << 32) | (((long) um4VarF.l) & 4294967295L);
                this.H = j2;
            } else {
                long j3 = (((long) um4VarF.l) & 4294967295L) | (((long) i) << 32);
                hg6 hg6VarA = ig6Var.a(new vl(this, j3, (byte) 0), null, null, new vl(this, j3, (byte) 1));
                j2 = ((eo2) hg6VarA.getValue()).a;
                this.H = ((eo2) hg6VarA.getValue()).a;
            }
        }
        boolean zI0 = cm3Var.i0();
        mq1 mq1Var = mq1.k;
        if (zI0) {
            this.B = um4VarF;
            this.D = j2;
            return cm3Var.Z((int) (j2 >> 32), (int) (j2 & 4294967295L), mq1Var, this.F);
        }
        this.C = um4VarF;
        this.E = j2;
        return cm3Var.Z((int) (j2 >> 32), (int) (j2 & 4294967295L), mq1Var, this.G);
    }
}
