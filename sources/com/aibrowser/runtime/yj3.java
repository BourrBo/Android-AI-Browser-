package com.aibrowser.runtime;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yj3 extends kq3 implements ib2, ym1, km5, d24 {
    public qe0 G;
    public View H;
    public wc1 I;
    public fr2 J;
    public pd1 L;
    public eo2 N;
    public rd0 O;
    public k82 y;
    public k82 z;
    public float A = Float.NaN;
    public boolean B = true;
    public long C = 9205357640488583168L;
    public float D = Float.NaN;
    public float E = Float.NaN;
    public boolean F = true;
    public final hi4 K = new hi4(null, lr0.H);
    public long M = 9205357640488583168L;

    public yj3(k82 k82Var, k82 k82Var2, qe0 qe0Var) {
        this.y = k82Var;
        this.z = k82Var2;
        this.G = qe0Var;
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        um5Var.a(zj3.a, new xj3(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        z0();
        this.O = qp2.h(0, 7, null);
        qp2.U(S0(), null, g31.n, new tt0((byte) 1, null, this), 1);
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        fr2 fr2Var = this.J;
        if (fr2Var != null) {
            ((Magnifier) fr2Var.l).dismiss();
        }
        this.J = null;
    }

    @Override // com.aibrowser.runtime.ib2
    public final void d(qz3 qz3Var) {
        this.K.setValue(qz3Var);
    }

    public final long e1() {
        pd1 pd1VarB = this.L;
        if (pd1VarB == null) {
            pd1VarB = zv5.b(new xj3(this, (byte) 2));
            this.L = pd1VarB;
        }
        return ((c34) pd1VarB.getValue()).a;
    }

    public final void f1() {
        fr2 fr2Var;
        fr2 fr2Var2 = this.J;
        if (fr2Var2 != null) {
            ((Magnifier) fr2Var2.l).dismiss();
        }
        View viewA = this.H;
        if (viewA == null) {
            viewA = hf8.a(this);
        }
        this.H = viewA;
        wc1 wc1Var = this.I;
        if (wc1Var == null) {
            wc1Var = t60.Q(this).I;
        }
        this.I = wc1Var;
        qe0 qe0Var = this.G;
        boolean z = this.B;
        long j = this.C;
        float f = this.D;
        float f2 = this.E;
        boolean z2 = this.F;
        float f3 = this.A;
        qe0Var.getClass();
        if (z) {
            fr2Var = new fr2(new Magnifier(viewA), (byte) 14);
        } else {
            long jG0 = wc1Var.G0(j);
            float fM0 = wc1Var.m0(f);
            float fM1 = wc1Var.m0(f2);
            Magnifier.Builder builder = new Magnifier.Builder(viewA);
            if (jG0 != 9205357640488583168L) {
                builder.setSize(rl3.U(Float.intBitsToFloat((int) (jG0 >> 32))), rl3.U(Float.intBitsToFloat((int) (jG0 & 4294967295L))));
            }
            if (!Float.isNaN(fM0)) {
                builder.setCornerRadius(fM0);
            }
            if (!Float.isNaN(fM1)) {
                builder.setElevation(fM1);
            }
            if (!Float.isNaN(f3)) {
                builder.setInitialZoom(f3);
            }
            builder.setClippingEnabled(z2);
            fr2Var = new fr2(builder.build(), (byte) 14);
        }
        this.J = fr2Var;
        h1();
    }

    public final void g1() {
        wc1 wc1Var = this.I;
        if (wc1Var == null) {
            wc1Var = t60.Q(this).I;
            this.I = wc1Var;
        }
        long j = ((c34) this.y.A(wc1Var)).a;
        if ((j & 9223372034707292159L) == 9205357640488583168L || (e1() & 9223372034707292159L) == 9205357640488583168L) {
            this.M = 9205357640488583168L;
            fr2 fr2Var = this.J;
            if (fr2Var != null) {
                ((Magnifier) fr2Var.l).dismiss();
                return;
            }
            return;
        }
        this.M = c34.f(e1(), j);
        if (this.J == null) {
            f1();
        }
        fr2 fr2Var2 = this.J;
        if (fr2Var2 != null) {
            long j2 = this.M;
            float f = this.A;
            Magnifier magnifier = (Magnifier) fr2Var2.l;
            if (!Float.isNaN(f)) {
                magnifier.setZoom(f);
            }
            if ((9205357640488583168L & 9223372034707292159L) != 9205357640488583168L) {
                magnifier.show(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (9205357640488583168L >> 32)), Float.intBitsToFloat((int) (4294967295L & 9205357640488583168L)));
            } else {
                magnifier.show(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (4294967295L & j2)));
            }
        }
        h1();
    }

    public final void h1() {
        wc1 wc1Var;
        fr2 fr2Var = this.J;
        if (fr2Var == null || (wc1Var = this.I) == null) {
            return;
        }
        long jW = fr2Var.w();
        eo2 eo2Var = this.N;
        if (eo2Var != null && jW == eo2Var.a) {
            return;
        }
        k82 k82Var = this.z;
        if (k82Var != null) {
            k82Var.A(new yk1(wc1Var.v(fo2.D(fr2Var.w()))));
        }
        this.N = new eo2(fr2Var.w());
    }

    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        k63Var.b();
        rd0 rd0Var = this.O;
        if (rd0Var != null) {
            rd0Var.l(nm6.a);
        }
    }

    @Override // com.aibrowser.runtime.d24
    public final void z0() {
        fo2.z(this, new xj3(this, (byte) 0));
    }
}
