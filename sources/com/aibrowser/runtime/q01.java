package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q01 extends kq3 implements ym1, z53, km5 {
    public float A = 1.0f;
    public boolean B = true;
    public String C;
    public wz0 D;
    public final cy E;
    public bb y;
    public s01 z;

    public q01(cy cyVar, bb bbVar, s01 s01Var, String str, wz0 wz0Var) {
        this.y = bbVar;
        this.z = s01Var;
        this.C = str;
        this.D = wz0Var;
        this.E = cyVar;
    }

    @Override // com.aibrowser.runtime.z53
    public final int F0(gj3 gj3Var, vl3 vl3Var, int i) {
        long jB = uz0.b(0, 0, 0, i, 7);
        wz0 wz0Var = this.D;
        if (wz0Var != null) {
            wz0Var.b(jB);
        }
        if (this.E.h() == 9205357640488583168L) {
            return vl3Var.q(i);
        }
        long jF1 = f1(jB);
        return Math.max(tz0.j(jF1), vl3Var.q(i));
    }

    @Override // com.aibrowser.runtime.z53
    public final int I0(gj3 gj3Var, vl3 vl3Var, int i) {
        long jB = uz0.b(0, i, 0, 0, 13);
        wz0 wz0Var = this.D;
        if (wz0Var != null) {
            wz0Var.b(jB);
        }
        if (this.E.h() == 9205357640488583168L) {
            return vl3Var.b(i);
        }
        long jF1 = f1(jB);
        return Math.max(tz0.i(jF1), vl3Var.b(i));
    }

    @Override // com.aibrowser.runtime.z53
    public final int M0(gj3 gj3Var, vl3 vl3Var, int i) {
        long jB = uz0.b(0, 0, 0, i, 7);
        wz0 wz0Var = this.D;
        if (wz0Var != null) {
            wz0Var.b(jB);
        }
        if (this.E.h() == 9205357640488583168L) {
            return vl3Var.w(i);
        }
        long jF1 = f1(jB);
        return Math.max(tz0.j(jF1), vl3Var.w(i));
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        String str = this.C;
        if (str != null) {
            sm5.g(um5Var, str);
            sm5.n(um5Var, 5);
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        d31 d31VarS0 = S0();
        cy cyVar = this.E;
        cyVar.v = d31VarS0;
        cyVar.f();
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        this.E.e();
    }

    @Override // com.aibrowser.runtime.kq3
    public final void Y0() {
        this.E.l(null);
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        wz0 wz0Var = this.D;
        if (wz0Var != null) {
            wz0Var.b(j);
        }
        um4 um4VarF = vl3Var.F(f1(j));
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new l0(um4VarF, (byte) 0));
    }

    public final long e1(long j) {
        if (kt5.e(j)) {
            return 0L;
        }
        long jH = this.E.h();
        if (jH != 9205357640488583168L) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jH >> 32));
            if (Math.abs(fIntBitsToFloat) > Float.MAX_VALUE) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            }
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jH & 4294967295L));
            if (Math.abs(fIntBitsToFloat2) > Float.MAX_VALUE) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
            long jC = this.z.c(jFloatToRawIntBits, j);
            if (Math.abs(Float.intBitsToFloat((int) (jC >> 32))) <= Float.MAX_VALUE && Math.abs(Float.intBitsToFloat((int) (4294967295L & jC))) <= Float.MAX_VALUE) {
                return ms7.b(jFloatToRawIntBits, jC);
            }
        }
        return j;
    }

    public final long f1(long j) {
        float fJ;
        int i;
        float f;
        boolean zF = tz0.f(j);
        boolean zE = tz0.e(j);
        if (!zF || !zE) {
            boolean z = tz0.d(j) && tz0.c(j);
            cy cyVar = this.E;
            long jH = cyVar.h();
            if (jH != 9205357640488583168L) {
                if (!z || (!zF && !zE)) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jH >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jH & 4294967295L));
                    if (Math.abs(fIntBitsToFloat) <= Float.MAX_VALUE) {
                        int i2 = zo6.b;
                        float fJ2 = tz0.j(j);
                        float fH = tz0.h(j);
                        if (fIntBitsToFloat < fJ2) {
                            fIntBitsToFloat = fJ2;
                        }
                        if (fIntBitsToFloat <= fH) {
                            fH = fIntBitsToFloat;
                        }
                        fJ = fH;
                    } else {
                        fJ = tz0.j(j);
                    }
                    if (Math.abs(fIntBitsToFloat2) <= Float.MAX_VALUE) {
                        int i3 = zo6.b;
                        float fI = tz0.i(j);
                        float fG = tz0.g(j);
                        if (fIntBitsToFloat2 < fI) {
                            fIntBitsToFloat2 = fI;
                        }
                        if (fIntBitsToFloat2 <= fG) {
                            fG = fIntBitsToFloat2;
                        }
                        f = fG;
                    } else {
                        i = tz0.i(j);
                    }
                    long jE1 = e1((((long) Float.floatToRawIntBits(f)) & 4294967295L) | (((long) Float.floatToRawIntBits(fJ)) << 32));
                    return tz0.a(j, uz0.g(j, rl3.U(Float.intBitsToFloat((int) (jE1 >> 32)))), 0, uz0.f(j, rl3.U(Float.intBitsToFloat((int) (jE1 & 4294967295L)))), 0, 10);
                }
                fJ = tz0.h(j);
                i = tz0.g(j);
                f = i;
                long jE2 = e1((((long) Float.floatToRawIntBits(f)) & 4294967295L) | (((long) Float.floatToRawIntBits(fJ)) << 32));
                return tz0.a(j, uz0.g(j, rl3.U(Float.intBitsToFloat((int) (jE2 >> 32)))), 0, uz0.f(j, rl3.U(Float.intBitsToFloat((int) (jE2 & 4294967295L)))), 0, 10);
            }
            if (z && ((ay) cyVar.C.k.getValue()).a() != null) {
                return tz0.a(j, tz0.h(j), 0, tz0.g(j), 0, 10);
            }
        }
        return j;
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        rl0 rl0Var = k63Var.k;
        long jE1 = e1(rl0Var.h());
        long jA = this.y.a(zo6.b(jE1), zo6.b(rl0Var.h()), k63Var.getLayoutDirection());
        int i = (int) (jA >> 32);
        int i2 = (int) (jA & 4294967295L);
        kr krVar = rl0Var.l;
        long jZ = krVar.z();
        krVar.v().e();
        try {
            d45 d45Var = (d45) krVar.l;
            kr krVar2 = (kr) d45Var.l;
            if (this.B) {
                krVar2.v().m(0.0f, 0.0f, Float.intBitsToFloat((int) (krVar2.z() >> 32)), Float.intBitsToFloat((int) (4294967295L & krVar2.z())), 1);
            }
            d45Var.v(i, i2);
            this.E.g(k63Var, jE1, this.A, null);
            krVar.v().p();
            krVar.K(jZ);
            k63Var.b();
        } catch (Throwable th) {
            ps4.u(krVar, jZ);
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.z53
    public final int p(gj3 gj3Var, vl3 vl3Var, int i) {
        long jB = uz0.b(0, i, 0, 0, 13);
        wz0 wz0Var = this.D;
        if (wz0Var != null) {
            wz0Var.b(jB);
        }
        if (this.E.h() == 9205357640488583168L) {
            return vl3Var.V(i);
        }
        long jF1 = f1(jB);
        return Math.max(tz0.i(jF1), vl3Var.V(i));
    }
}
