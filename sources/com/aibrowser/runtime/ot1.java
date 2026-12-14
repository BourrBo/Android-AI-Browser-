package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ot1 extends c63 implements m53 {
    public ig6 A;
    public ig6 B;
    public pt1 C;
    public gw1 D;
    public nq5 E;
    public z72 F;
    public tc2 G;
    public long H = -9223372034707292160L;
    public bb I;
    public final nt1 J;
    public final nt1 K;
    public rg6 y;
    public ig6 z;

    public ot1(rg6 rg6Var, ig6 ig6Var, ig6 ig6Var2, ig6 ig6Var3, pt1 pt1Var, gw1 gw1Var, nq5 nq5Var, z72 z72Var, tc2 tc2Var) {
        this.y = rg6Var;
        this.z = ig6Var;
        this.A = ig6Var2;
        this.B = ig6Var3;
        this.C = pt1Var;
        this.D = gw1Var;
        this.E = nq5Var;
        this.F = z72Var;
        this.G = tc2Var;
        uz0.b(0, 0, 0, 0, 15);
        this.J = new nt1(this, (byte) 0);
        this.K = new nt1(this, (byte) 1);
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        this.H = -9223372034707292160L;
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        hg6 hg6VarA;
        hg6 hg6VarA2 = null;
        if (this.y.a.g() == this.y.d.getValue()) {
            this.I = null;
        } else if (this.I == null) {
            bb bbVarE1 = e1();
            if (bbVarE1 == null) {
                bbVarE1 = lr0.l;
            }
            this.I = bbVarE1;
        }
        boolean zI0 = cm3Var.i0();
        byte b = 0;
        mq1 mq1Var = mq1.k;
        if (zI0) {
            um4 um4VarF = vl3Var.F(j);
            long j2 = (((long) um4VarF.k) << 32) | (((long) um4VarF.l) & 4294967295L);
            this.H = j2;
            return cm3Var.Z((int) (j2 >> 32), (int) (j2 & 4294967295L), mq1Var, new kt1(um4VarF, (byte) 0));
        }
        if (!((Boolean) this.F.a()).booleanValue()) {
            um4 um4VarF2 = vl3Var.F(j);
            return cm3Var.Z(um4VarF2.k, um4VarF2.l, mq1Var, new kt1(um4VarF2, (byte) 1));
        }
        dt1 dt1VarA = ((zs1) this.G).a();
        um4 um4VarF3 = vl3Var.F(j);
        long j3 = (((long) um4VarF3.l) & 4294967295L) | (((long) um4VarF3.k) << 32);
        long j4 = !eo2.a(this.H, -9223372034707292160L) ? this.H : j3;
        ig6 ig6Var = this.z;
        if (ig6Var != null) {
            hg6VarA = ig6Var.a(this.J, null, null, new mt1(this, j4, b));
        } else {
            hg6VarA = null;
        }
        long jD = uz0.d(j, hg6VarA != null ? ((eo2) hg6VarA.getValue()).a : j3);
        ig6 ig6Var2 = this.A;
        long j5 = ig6Var2 != null ? ((vn2) ig6Var2.a(ft1.p, null, null, new mt1(this, j4, (byte) 2)).getValue()).a : 0L;
        ig6 ig6Var3 = this.B;
        if (ig6Var3 != null) {
            hg6VarA2 = ig6Var3.a(this.K, this.E.h(), this.E.i(), new mt1(this, j4, (byte) 1));
        }
        return cm3Var.Z((int) (jD >> 32), (int) (jD & 4294967295L), mq1Var, new lt1(this, hg6VarA2, j3, j4, jD, um4VarF3, j5, dt1VarA));
    }

    public final bb e1() {
        bb bbVar;
        bb bbVar2;
        if (this.y.f().b(xs1.k, xs1.l)) {
            bn0 bn0Var = this.C.a.c;
            if (bn0Var != null && (bbVar2 = bn0Var.a) != null) {
                return bbVar2;
            }
            bn0 bn0Var2 = this.D.a.c;
            if (bn0Var2 != null) {
                return bn0Var2.a;
            }
            return null;
        }
        bn0 bn0Var3 = this.D.a.c;
        if (bn0Var3 != null && (bbVar = bn0Var3.a) != null) {
            return bbVar;
        }
        bn0 bn0Var4 = this.C.a.c;
        if (bn0Var4 != null) {
            return bn0Var4.a;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.m53
    public final void j0(o53 o53Var) {
    }
}
