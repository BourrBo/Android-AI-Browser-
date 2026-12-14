package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r76 extends ic1 implements z53, ym1, ux0, ib2, km5 {
    public boolean A;
    public boolean B;
    public rb6 C;
    public bg6 D;
    public ra6 E;
    public ed0 F;
    public boolean G;
    public le5 H;
    public c74 I;
    public ve6 J;
    public fo4 K;
    public d41 L;
    public vx5 M;
    public zb6 N;
    public c15 O = new c15(-1.0f, -1.0f, -1.0f, -1.0f);
    public int P;
    public int Q;
    public final g96 R;
    public final c76 S;

    public r76(boolean z, boolean z2, boolean z3, rb6 rb6Var, bg6 bg6Var, ra6 ra6Var, ed0 ed0Var, boolean z4, le5 le5Var, c74 c74Var, ve6 ve6Var, fo4 fo4Var) {
        this.A = z;
        this.B = z2;
        this.C = rb6Var;
        this.D = bg6Var;
        this.E = ra6Var;
        this.F = ed0Var;
        this.G = z4;
        this.H = le5Var;
        this.I = c74Var;
        this.J = ve6Var;
        this.K = fo4Var;
        boolean z5 = z || z2 || z3;
        tm5 tm5Var = zj3.a;
        g96 g96Var = new g96(bg6Var, ra6Var, rb6Var, z5);
        e1(g96Var);
        this.R = g96Var;
        c76 c76Var = new c76(this.J, new p76(this, null), new jg4((byte) 1, null, this), new cl5(this, (byte) 7));
        e1(c76Var);
        this.S = c76Var;
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        this.R.Q0(um5Var);
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        ra6 ra6Var = this.E;
        boolean z = this.A;
        ra6Var.i = z;
        if (z && h1()) {
            i1();
        }
    }

    @Override // com.aibrowser.runtime.ib2
    public final void d(qz3 qz3Var) {
        this.C.d.setValue(qz3Var);
        this.R.d(qz3Var);
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        c74 c74Var = this.I;
        c74 c74Var2 = c74.k;
        mq1 mq1Var = mq1.k;
        if (c74Var == c74Var2) {
            um4 um4VarF = vl3Var.F(tz0.a(j, 0, 0, 0, Integer.MAX_VALUE, 7));
            int iMin = Math.min(um4VarF.l, tz0.g(j));
            return cm3Var.Z(um4VarF.k, iMin, mq1Var, new o76(this, iMin, um4VarF, cm3Var, (byte) 1));
        }
        um4 um4VarF2 = vl3Var.F(tz0.a(j, 0, Integer.MAX_VALUE, 0, 0, 13));
        int iMin2 = Math.min(um4VarF2.k, tz0.h(j));
        return cm3Var.Z(iMin2, um4VarF2.l, mq1Var, new o76(this, iMin2, um4VarF2, cm3Var, (byte) 0));
    }

    public final boolean h1() {
        if (!this.G) {
            return false;
        }
        if (!this.A && !this.B) {
            return false;
        }
        ed0 ed0Var = this.F;
        return ((ed0Var instanceof lw5) && ((lw5) ed0Var).a == 16) ? false : true;
    }

    public final void i1() {
        if (this.L == null) {
            this.L = new d41(((Boolean) t60.s(this, ay0.y)).booleanValue());
            t60.D(this);
        }
        this.M = qp2.U(S0(), null, null, new sc((byte) 16, null, this), 3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    public final void j1(tm4 tm4Var, int i, int i2, long j, p53 p53Var) {
        int iIntValue;
        pb6 pb6VarC;
        float f;
        Integer num = 0;
        this.H.b.h(i);
        this.H.f(i2 - i);
        zb6 zb6Var = this.N;
        if (zb6Var != null) {
            int i3 = zb6.c;
            int i4 = (int) (j & 4294967295L);
            long j2 = zb6Var.a;
            if (i4 == ((int) (j2 & 4294967295L))) {
                iIntValue = (int) (j >> 32);
                if (iIntValue == ((int) (j2 >> 32)) && i2 == this.P && i == this.Q) {
                    iIntValue = -1;
                }
            } else {
                int i5 = zb6.c;
                iIntValue = (int) (j & 4294967295L);
            }
        } else {
            int i6 = zb6.c;
            iIntValue = (int) (j & 4294967295L);
        }
        if (iIntValue < 0 || !h1() || (pb6VarC = this.C.c()) == null) {
            return;
        }
        yn2 yn2Var = new yn2(0, pb6VarC.a.a.l.length(), 1);
        if (yn2Var.isEmpty()) {
            bv1.f(46, yn2Var, "Cannot coerce value to an empty range: ");
            return;
        }
        if (iIntValue < num.intValue()) {
            iIntValue = num.intValue();
        } else {
            int i7 = yn2Var.l;
            if (iIntValue > Integer.valueOf(i7).intValue()) {
                iIntValue = Integer.valueOf(i7).intValue();
            }
        }
        c15 c15VarC = pb6VarC.c(iIntValue);
        float f2 = c15VarC.a;
        float f3 = c15VarC.c;
        boolean z = p53Var == p53.l;
        int iB0 = tm4Var.B0(2.0f);
        float f4 = z ? i2 - f3 : f2;
        if (z) {
            f2 = i2 - f3;
        }
        float f5 = f2 + iB0;
        float f6 = i2;
        if (f5 > f6) {
            f5 = f6;
        }
        c15 c15VarB = c15.b(c15VarC, f4, f5, 0.0f, 10);
        float f7 = c15VarB.b;
        float f8 = c15VarB.a;
        c15 c15Var = this.O;
        boolean z2 = (f8 == c15Var.a && f7 == c15Var.b && i2 == this.P) ? false : true;
        if (z2 || i != this.Q) {
            boolean z3 = this.I == c74.k;
            if (!z3) {
                f7 = f8;
            }
            float f9 = z3 ? c15VarB.d : c15VarB.c;
            int iG = this.H.a.g();
            float f10 = iG + i;
            if (f9 > f10) {
                f = f9 - f10;
            } else {
                float f11 = iG;
                if (f7 >= f11 || f9 - f7 <= i) {
                    f = (f7 >= f11 || f9 - f7 > ((float) i)) ? 0.0f : f7 - f11;
                } else {
                    f = f9 - f10;
                }
            }
            this.N = new zb6(j);
            this.O = c15VarB;
            this.Q = i;
            this.P = i2;
            qp2.U(S0(), null, g31.n, new q76(f, this, z2, j, c15VarC, null), 1);
        }
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) throws Throwable {
        int iG;
        int iF;
        rl0 rl0Var = k63Var.k;
        k63Var.b();
        l76 l76VarD = this.D.d();
        pb6 pb6VarC = this.C.c();
        if (pb6VarC == null) {
            return;
        }
        gh4 gh4Var = l76VarD.p;
        gh4 gh4Var2 = l76VarD.p;
        long j = l76VarD.n;
        if (gh4Var != null) {
            boolean z = ((fb6) gh4Var.k).a;
            long j2 = ((zb6) gh4Var.l).a;
            if (!zb6.d(j2)) {
                gh ghVarJ = pb6VarC.j(zb6.g(j2), zb6.f(j2));
                jc6 jc6Var = pb6VarC.a.b;
                if (z) {
                    ed0 ed0VarB = jc6Var.a.a.b();
                    if (ed0VarB != null) {
                        zm1.B(k63Var, ghVarJ, ed0VarB, 0.2f, null, 56);
                    } else {
                        long jB = jc6Var.b();
                        if (jB == 16) {
                            jB = ps0.b;
                        }
                        zm1.I(k63Var, ghVarJ, ps0.b(ps0.c(jB) * 0.2f, jB), null, 60);
                    }
                } else {
                    zm1.I(k63Var, ghVarJ, ((dc6) t60.s(this, ec6.a)).b, null, 60);
                }
            }
        }
        if (zb6.d(j)) {
            ao2.u(rl0Var.l.v(), pb6VarC);
            if (gh4Var2 == null) {
                ed0 ed0Var = this.F;
                boolean zH1 = h1();
                d41 d41Var = this.L;
                ra6 ra6Var = this.E;
                float fG = d41Var != null ? d41Var.c.g() : 0.0f;
                if (fG != 0.0f && zH1) {
                    c15 c15VarK = ra6Var.k();
                    float f = c15VarK.c;
                    float f2 = c15VarK.a;
                    float f3 = f - f2;
                    zm1.l0(k63Var, ed0Var, (((long) Float.floatToRawIntBits(c15VarK.b)) & 4294967295L) | (((long) Float.floatToRawIntBits((f3 / 2.0f) + f2)) << 32), c15VarK.c(), f3, fG);
                }
            }
        } else {
            if (gh4Var2 == null && (iG = zb6.g(j)) != (iF = zb6.f(j))) {
                zm1.I(k63Var, pb6VarC.j(iG, iF), ((dc6) t60.s(this, ec6.a)).b, null, 60);
            }
            ao2.u(rl0Var.l.v(), pb6VarC);
        }
        this.R.n0(k63Var);
    }
}
