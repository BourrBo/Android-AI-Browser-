package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class k63 implements zm1 {
    public final rl0 k = new rl0();
    public ym1 l;

    @Override // com.aibrowser.runtime.wc1
    public final int B0(float f) {
        return this.k.B0(f);
    }

    @Override // com.aibrowser.runtime.zm1
    public final void C(long j, float f, float f2, long j2, long j3, an1 an1Var) {
        this.k.C(j, f, f2, j2, j3, an1Var);
    }

    @Override // com.aibrowser.runtime.zm1
    public final long C0() {
        return this.k.C0();
    }

    @Override // com.aibrowser.runtime.wc1
    public final float E(long j) {
        return this.k.E(j);
    }

    @Override // com.aibrowser.runtime.zm1
    public final void G(long j, long j2, long j3, float f, int i) {
        this.k.G(j, j2, j3, f, i);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long G0(long j) {
        return this.k.G0(j);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float J0(long j) {
        return this.k.J0(j);
    }

    @Override // com.aibrowser.runtime.zm1
    public final void K0(long j, long j2, long j3, float f, int i) {
        this.k.K0(j, j2, j3, f, i);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long M(float f) {
        return this.k.M(f);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float S(int i) {
        return this.k.S(i);
    }

    @Override // com.aibrowser.runtime.wc1
    public final float X(float f) {
        return f / this.k.a();
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        return this.k.a();
    }

    public final void b() {
        rl0 rl0Var = this.k;
        kr krVar = rl0Var.l;
        pl0 pl0VarV = rl0Var.l.v();
        hc1 hc1Var = this.l;
        if (hc1Var == null) {
            rl2.c("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
            lw.m();
            return;
        }
        kq3 kq3Var = (kq3) hc1Var;
        kq3 kq3VarM = kq3Var.k.p;
        if (kq3VarM != null && (kq3VarM.n & 4) != 0) {
            while (true) {
                if (kq3VarM != null) {
                    int i = kq3VarM.m;
                    if ((i & 2) == 0) {
                        if ((i & 4) != 0) {
                            break;
                        } else {
                            kq3VarM = kq3VarM.p;
                        }
                    }
                }
                kq3VarM = null;
                break;
            }
        } else {
            kq3VarM = null;
            break;
        }
        if (kq3VarM == null) {
            qz3 qz3VarO = t60.O(hc1Var, 4);
            if (qz3VarO.Y0() == kq3Var.k) {
                qz3VarO = qz3VarO.F;
                qz3VarO.getClass();
            }
            qz3VarO.o1(pl0VarV, (sc2) krVar.m);
            return;
        }
        nu3 nu3Var = null;
        while (kq3VarM != null) {
            if (kq3VarM instanceof ym1) {
                ym1 ym1Var = (ym1) kq3VarM;
                sc2 sc2Var = (sc2) krVar.m;
                qz3 qz3VarO2 = t60.O(ym1Var, 4);
                long jD = fo2.D(qz3VarO2.m);
                i63 i63Var = qz3VarO2.E;
                i63Var.getClass();
                ((sd) l63.a(i63Var)).getSharedDrawScope().c(pl0VarV, jD, qz3VarO2, ym1Var, sc2Var);
            } else if ((kq3VarM.m & 4) != 0 && (kq3VarM instanceof ic1)) {
                int i2 = 0;
                for (kq3 kq3Var2 = ((ic1) kq3VarM).z; kq3Var2 != null; kq3Var2 = kq3Var2.p) {
                    if ((kq3Var2.m & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            kq3VarM = kq3Var2;
                        } else {
                            if (nu3Var == null) {
                                nu3Var = new nu3(0, new kq3[16]);
                            }
                            if (kq3VarM != null) {
                                nu3Var.b(kq3VarM);
                                kq3VarM = null;
                            }
                            nu3Var.b(kq3Var2);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            kq3VarM = t60.M(nu3Var);
        }
    }

    public final void c(pl0 pl0Var, long j, qz3 qz3Var, ym1 ym1Var, sc2 sc2Var) {
        ym1 ym1Var2 = this.l;
        this.l = ym1Var;
        p53 p53Var = qz3Var.E.J;
        kr krVar = this.k.l;
        ql0 ql0Var = ((rl0) krVar.n).k;
        wc1 wc1Var = ql0Var.a;
        p53 p53Var2 = ql0Var.b;
        pl0 pl0VarV = krVar.v();
        long jZ = krVar.z();
        sc2 sc2Var2 = (sc2) krVar.m;
        krVar.H(qz3Var);
        krVar.J(p53Var);
        krVar.G(pl0Var);
        krVar.K(j);
        krVar.m = sc2Var;
        pl0Var.e();
        try {
            ym1Var.n0(this);
            pl0Var.p();
            krVar.H(wc1Var);
            krVar.J(p53Var2);
            krVar.G(pl0VarV);
            krVar.K(jZ);
            krVar.m = sc2Var2;
            this.l = ym1Var2;
        } catch (Throwable th) {
            pl0Var.p();
            krVar.H(wc1Var);
            krVar.J(p53Var2);
            krVar.G(pl0VarV);
            krVar.K(jZ);
            krVar.m = sc2Var2;
            throw th;
        }
    }

    public final void d(ed0 ed0Var, long j, long j2, float f, an1 an1Var) {
        rl0 rl0Var = this.k;
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        rl0Var.k.c.i(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2), rl0Var.c(ed0Var, an1Var, f, null, 3, 1));
    }

    public final void e(ed0 ed0Var, long j, long j2, long j3, float f, an1 an1Var) {
        rl0 rl0Var = this.k;
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        rl0Var.k.c.l(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), rl0Var.c(ed0Var, an1Var, f, null, 3, 1));
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        return this.k.e0();
    }

    @Override // com.aibrowser.runtime.zm1
    public final void f0(float f, long j, long j2) {
        this.k.f0(f, j, j2);
    }

    @Override // com.aibrowser.runtime.zm1
    public final p53 getLayoutDirection() {
        return this.k.k.b;
    }

    @Override // com.aibrowser.runtime.zm1
    public final long h() {
        return this.k.h();
    }

    @Override // com.aibrowser.runtime.wc1
    public final float m0(float f) {
        return this.k.a() * f;
    }

    @Override // com.aibrowser.runtime.zm1
    public final void n(long j, long j2, long j3, long j4, an1 an1Var) {
        this.k.n(j, j2, j3, j4, an1Var);
    }

    @Override // com.aibrowser.runtime.zm1
    public final void o0(xf xfVar, long j, long j2, long j3, float f, g50 g50Var, int i) {
        this.k.o0(xfVar, j, j2, j3, f, g50Var, i);
    }

    @Override // com.aibrowser.runtime.zm1
    public final kr r0() {
        return this.k.l;
    }

    @Override // com.aibrowser.runtime.wc1
    public final long u(float f) {
        return this.k.u(f);
    }

    @Override // com.aibrowser.runtime.wc1
    public final long v(long j) {
        return this.k.v(j);
    }

    @Override // com.aibrowser.runtime.zm1
    public final void v0(gh ghVar, long j, an1 an1Var) {
        this.k.v0(ghVar, j, an1Var);
    }

    @Override // com.aibrowser.runtime.wc1
    public final int w0(long j) {
        return this.k.w0(j);
    }

    @Override // com.aibrowser.runtime.zm1
    public final void y(gh ghVar, ed0 ed0Var, float f, an1 an1Var, int i) {
        this.k.y(ghVar, ed0Var, f, an1Var, i);
    }
}
