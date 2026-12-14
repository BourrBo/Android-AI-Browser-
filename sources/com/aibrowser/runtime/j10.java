package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class j10 extends kq3 implements ym1, d24, km5 {
    public float A;
    public bq5 B;
    public long C;
    public p53 D;
    public qu2 E;
    public bq5 F;
    public qu2 G;
    public long y;
    public ed0 z;

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        sm5.o(um5Var, this.B);
    }

    @Override // com.aibrowser.runtime.km5
    public final boolean k() {
        return false;
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        qu2 qu2Var;
        ed0 ed0Var;
        gh ghVar;
        rl0 rl0Var = k63Var.k;
        if (this.B == rl3.L) {
            if (!pl6.a(this.y, ps0.g)) {
                zm1.j(k63Var, this.y, 0L, 0L, 0.0f, 126);
            }
            ed0 ed0Var2 = this.z;
            if (ed0Var2 != null) {
                zm1.u0(k63Var, ed0Var2, 0L, 0L, this.A, null, 118);
            }
        } else {
            if (kt5.a(rl0Var.h(), this.C) && k63Var.getLayoutDirection() == this.D && qp2.o(this.F, this.B)) {
                qu2Var = this.E;
                qu2Var.getClass();
            } else {
                fo2.z(this, new bl(this, k63Var, (byte) 1));
                qu2Var = this.G;
                this.G = null;
            }
            this.E = qu2Var;
            this.C = rl0Var.h();
            this.D = k63Var.getLayoutDirection();
            this.F = this.B;
            qu2Var.getClass();
            if (!pl6.a(this.y, ps0.g)) {
                hw2.f(k63Var, qu2Var, this.y);
            }
            ed0 ed0Var3 = this.z;
            if (ed0Var3 != null) {
                float f = this.A;
                boolean z = qu2Var instanceof g74;
                yy1 yy1Var = yy1.a;
                if (z) {
                    c15 c15Var = ((g74) qu2Var).b;
                    float f2 = c15Var.a;
                    k63Var.d(ed0Var3, (4294967295L & ((long) Float.floatToRawIntBits(c15Var.b))) | (Float.floatToRawIntBits(f2) << 32), hw2.x(c15Var), f, yy1Var);
                } else {
                    if (qu2Var instanceof h74) {
                        h74 h74Var = (h74) qu2Var;
                        ghVar = h74Var.c;
                        if (ghVar != null) {
                            ed0Var = ed0Var3;
                        } else {
                            ed0Var = ed0Var3;
                            y95 y95Var = h74Var.b;
                            float f3 = y95Var.b;
                            float f4 = y95Var.a;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (y95Var.h >> 32));
                            k63Var.e(ed0Var, (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(y95Var.c - f4)) << 32) | (((long) Float.floatToRawIntBits(y95Var.d - f3)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), f, yy1Var);
                        }
                    } else if (!(qu2Var instanceof f74)) {
                        lw.q();
                        return;
                    } else {
                        ed0Var = ed0Var3;
                        ghVar = ((f74) qu2Var).b;
                    }
                    k63Var.y(ghVar, ed0Var, f, yy1Var, 3);
                }
            }
        }
        k63Var.b();
    }

    @Override // com.aibrowser.runtime.d24
    public final void z0() {
        this.C = 9205357640488583168L;
        this.D = null;
        this.E = null;
        this.F = null;
        t60.D(this);
    }
}
