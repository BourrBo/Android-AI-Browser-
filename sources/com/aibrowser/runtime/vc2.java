package com.aibrowser.runtime;

import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class vc2 implements n84 {
    public boolean A;
    public boolean B;
    public boolean D;
    public sc2 k;
    public final rc2 l;
    public final sd m;
    public o82 n;
    public z72 o;
    public boolean q;
    public float[] s;
    public boolean t;
    public int x;
    public qu2 z;
    public long p = 9223372034707292159L;
    public final float[] r = tl3.a();
    public wc1 u = b91.h();
    public p53 v = p53.k;
    public final rl0 w = new rl0();
    public long y = wf6.b;
    public boolean C = true;
    public final b6 E = new b6(this, (byte) 11);

    public vc2(sc2 sc2Var, rc2 rc2Var, sd sdVar, o82 o82Var, z72 z72Var) {
        this.k = sc2Var;
        this.l = rc2Var;
        this.m = sdVar;
        this.n = o82Var;
        this.o = z72Var;
    }

    public final float[] a() {
        float[] fArrA = this.s;
        if (fArrA == null) {
            fArrA = tl3.a();
            this.s = fArrA;
        }
        if (this.B) {
            this.B = false;
            float[] fArrB = b();
            if (this.C) {
                return fArrB;
            }
            if (!hq2.A(fArrB, fArrA)) {
                fArrA[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrA[0])) {
            return null;
        }
        return fArrA;
    }

    public final float[] b() {
        boolean z = this.A;
        float[] fArr = this.r;
        if (z) {
            sc2 sc2Var = this.k;
            long jI = sc2Var.z;
            if ((9223372034707292159L & jI) == 9205357640488583168L) {
                jI = vp2.i(fo2.D(this.p));
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI & 4294967295L));
            xc2 xc2Var = sc2Var.a;
            float f = xc2Var.n;
            float f2 = xc2Var.o;
            float f3 = xc2Var.s;
            float f4 = xc2Var.t;
            float f5 = xc2Var.u;
            float f6 = xc2Var.l;
            float f7 = xc2Var.m;
            double d = ((double) f3) * 0.017453292519943295d;
            float fSin = (float) Math.sin(d);
            float fCos = (float) Math.cos(d);
            float f8 = -fSin;
            float f9 = (f2 * fCos) - (0.0f * fSin);
            float f10 = (0.0f * fCos) + (f2 * fSin);
            double d2 = ((double) f4) * 0.017453292519943295d;
            float fSin2 = (float) Math.sin(d2);
            float fCos2 = (float) Math.cos(d2);
            float f11 = -fSin2;
            float f12 = fSin * fSin2;
            float f13 = fSin * fCos2;
            float f14 = fCos * fSin2;
            float f15 = fCos * fCos2;
            float f16 = (f10 * fSin2) + (f * fCos2);
            float f17 = (f10 * fCos2) + ((-f) * fSin2);
            double d3 = ((double) f5) * 0.017453292519943295d;
            float fSin3 = (float) Math.sin(d3);
            float fCos3 = (float) Math.cos(d3);
            float f18 = -fSin3;
            float f19 = (fCos3 * f12) + (f18 * fCos2);
            float f20 = (f12 * fSin3) + (fCos2 * fCos3);
            float f21 = fSin3 * fCos;
            float f22 = f20 * f6;
            float f23 = f21 * f6;
            float f24 = ((fSin3 * f13) + (fCos3 * f11)) * f6;
            float f25 = f19 * f7;
            float f26 = fCos * fCos3 * f7;
            float f27 = ((fCos3 * f13) + (f18 * f11)) * f7;
            float f28 = f14 * 1.0f;
            float f29 = f8 * 1.0f;
            float f30 = f15 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f22;
                fArr[1] = f23;
                fArr[2] = f24;
                fArr[3] = 0.0f;
                fArr[4] = f25;
                fArr[5] = f26;
                fArr[6] = f27;
                fArr[7] = 0.0f;
                fArr[8] = f28;
                fArr[9] = f29;
                fArr[10] = f30;
                fArr[11] = 0.0f;
                float f31 = -fIntBitsToFloat;
                fArr[12] = ((f22 * f31) - (fIntBitsToFloat2 * f25)) + f16 + fIntBitsToFloat;
                fArr[13] = ((f23 * f31) - (fIntBitsToFloat2 * f26)) + f9 + fIntBitsToFloat2;
                fArr[14] = ((f31 * f24) - (fIntBitsToFloat2 * f27)) + f17;
                fArr[15] = 1.0f;
            }
            this.A = false;
            this.C = hw2.r(fArr);
        }
        return fArr;
    }

    public final void c() {
        if (this.t || this.q) {
            return;
        }
        this.m.invalidate();
        f(true);
    }

    public final void d(long j) {
        boolean zL = sd.l();
        sd sdVar = this.m;
        if (zL) {
            sdVar.L(-4.0f);
        }
        sc2 sc2Var = this.k;
        if (!vn2.a(sc2Var.t, j)) {
            sc2Var.t = j;
            sc2Var.g(j, sc2Var.u);
        }
        ViewParent parent = sdVar.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(sdVar, sdVar);
        }
    }

    public final void e(long j) {
        if (eo2.a(j, this.p)) {
            return;
        }
        if (sd.l()) {
            this.m.L(-4.0f);
        }
        this.p = j;
        c();
    }

    public final void f(boolean z) {
        if (z != this.t) {
            this.t = z;
            sd sdVar = this.m;
            tt3 tt3Var = sdVar.K;
            boolean z2 = sdVar.M;
            if (!z) {
                if (z2) {
                    return;
                }
                tt3Var.k(this);
                tt3 tt3Var2 = sdVar.L;
                if (tt3Var2 != null) {
                    tt3Var2.k(this);
                    return;
                }
                return;
            }
            if (!z2) {
                tt3Var.a(this);
                return;
            }
            tt3 tt3Var3 = sdVar.L;
            if (tt3Var3 == null) {
                tt3Var3 = new tt3();
                sdVar.L = tt3Var3;
            }
            tt3Var3.a(this);
        }
    }

    public final void g() {
        sd.l();
        if (this.t) {
            if (!wf6.a(this.y, wf6.b) && !eo2.a(this.k.u, this.p)) {
                sc2 sc2Var = this.k;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (this.y >> 32)) * ((int) (this.p >> 32));
                sc2Var.f((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.y & 4294967295L)) * ((int) (this.p & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
            }
            sc2 sc2Var2 = this.k;
            wc1 wc1Var = this.u;
            p53 p53Var = this.v;
            long j = this.p;
            if (!eo2.a(sc2Var2.u, j)) {
                sc2Var2.u = j;
                sc2Var2.g(sc2Var2.t, j);
                if (sc2Var2.i == 9205357640488583168L) {
                    sc2Var2.g = true;
                    sc2Var2.a();
                }
            }
            sc2Var2.b = wc1Var;
            sc2Var2.c = p53Var;
            sc2Var2.d = this.E;
            sc2Var2.e();
            f(false);
        }
    }
}
