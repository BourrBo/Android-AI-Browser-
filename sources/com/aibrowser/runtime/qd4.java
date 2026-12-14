package com.aibrowser.runtime;

import android.util.Log;
import java.io.IOException;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qd4 extends u84 {
    public static final HashSet g;

    static {
        HashSet hashSet = new HashSet();
        g = hashSet;
        hashSet.add(hy5.H);
        hashSet.add("Insert");
        hashSet.add("Cross");
        hashSet.add("Help");
        hashSet.add(wb4.p);
        hashSet.add("Paragraph");
        hashSet.add("NewParagraph");
        hashSet.add("Check");
        hashSet.add("Star");
        hashSet.add("RightArrow");
        hashSet.add("RightPointer");
        hashSet.add("CrossHairs");
        hashSet.add("UpArrow");
        hashSet.add("UpLeftArrow");
        hashSet.add("Comment");
        hashSet.add("Key");
    }

    public final void A(f94 f94Var, k94 k94Var) throws IOException {
        vc4 vc4VarM = m(f94Var, 20.0f, 19.0f);
        float fMin = Math.min(vc4VarM.i(), vc4VarM.d());
        k94Var.i0(4.0f);
        k94Var.g0(1);
        k94Var.c0(0);
        k94Var.h0(0.59f);
        float f = (fMin * 0.001f) / 0.8f;
        k94Var.r0(sl3.f(f, f));
        yd4.H.H("a35");
        k94Var.G();
    }

    public final void B(f94 f94Var, k94 k94Var) throws IOException {
        m(f94Var, 17.0f, 20.0f);
        k94Var.i0(4.0f);
        k94Var.g0(1);
        k94Var.c0(0);
        k94Var.h0(0.59f);
        k94Var.J(1.0f, 7.0f);
        k94Var.H(5.0f, 7.0f);
        k94Var.H(5.0f, 1.0f);
        k94Var.H(12.0f, 1.0f);
        k94Var.H(12.0f, 7.0f);
        k94Var.H(16.0f, 7.0f);
        k94Var.H(8.5f, 19.0f);
        k94Var.d();
    }

    public final void C(f94 f94Var, k94 k94Var) throws IOException {
        m(f94Var, 17.0f, 17.0f);
        k94Var.i0(4.0f);
        k94Var.g0(1);
        k94Var.c0(0);
        k94Var.h0(0.59f);
        k94Var.r0(sl3.e(Math.toRadians(45.0d), 8.0f, -4.0f));
        k94Var.J(1.0f, 7.0f);
        k94Var.H(5.0f, 7.0f);
        k94Var.H(5.0f, 1.0f);
        k94Var.H(12.0f, 1.0f);
        k94Var.H(12.0f, 7.0f);
        k94Var.H(16.0f, 7.0f);
        k94Var.H(8.5f, 19.0f);
        k94Var.d();
    }

    @Override // com.aibrowser.runtime.u84
    public final void g() {
        f94 f94Var = (f94) this.a;
        vh0 vh0Var = f94Var.k;
        ci0 ci0Var = ci0.o3;
        String strU0 = vh0Var.u0(ci0Var);
        if (strU0 == null) {
            strU0 = hy5.H;
        }
        if (g.contains(strU0)) {
            try {
                try {
                    k94 k94VarI = i(false);
                    w94 w94VarH = h();
                    if (w94VarH == null) {
                        k94VarI.j0();
                    } else {
                        k94VarI.k0(w94VarH);
                    }
                    u84.l(k94VarI, f94Var.q());
                    String strU1 = vh0Var.u0(ci0Var);
                    if (strU1 == null) {
                        strU1 = hy5.H;
                    }
                    if (hy5.H.equals(strU1)) {
                        w(f94Var, k94VarI);
                    } else if ("Cross".equals(strU1)) {
                        q(f94Var, k94VarI);
                    } else if (wb4.p.equals(strU1)) {
                        o(f94Var, k94VarI);
                    } else if ("Insert".equals(strU1)) {
                        t(f94Var, k94VarI);
                    } else if ("Help".equals(strU1)) {
                        s(f94Var, k94VarI);
                    } else if ("Paragraph".equals(strU1)) {
                        x(f94Var, k94VarI);
                    } else if ("NewParagraph".equals(strU1)) {
                        v(f94Var, k94VarI);
                    } else if ("Star".equals(strU1)) {
                        A(f94Var, k94VarI);
                    } else if ("Check".equals(strU1)) {
                        n(f94Var, k94VarI);
                    } else if ("RightArrow".equals(strU1)) {
                        y(f94Var, k94VarI);
                    } else if ("RightPointer".equals(strU1)) {
                        z(f94Var, k94VarI);
                    } else if ("CrossHairs".equals(strU1)) {
                        r(f94Var, k94VarI);
                    } else if ("UpArrow".equals(strU1)) {
                        B(f94Var, k94VarI);
                    } else if ("UpLeftArrow".equals(strU1)) {
                        C(f94Var, k94VarI);
                    } else if ("Comment".equals(strU1)) {
                        p(f94Var, k94VarI);
                    } else if ("Key".equals(strU1)) {
                        u(f94Var, k94VarI);
                    }
                    wk8.b(k94VarI);
                } catch (IOException e) {
                    Log.e("PdfBox-Android", e.getMessage(), e);
                    wk8.b(null);
                }
            } catch (Throwable th) {
                wk8.b(null);
                throw th;
            }
        }
    }

    public final vc4 m(f94 f94Var, float f, float f2) {
        vc4 vc4VarK = this.a.k();
        vh0 vh0Var = f94Var.k;
        ci0 ci0Var = ci0.C1;
        if (!vh0Var.p0(ci0Var, 8)) {
            vc4VarK.n(vc4VarK.e() + f);
            vc4VarK.l(vc4VarK.h() - f2);
            f94Var.n(vc4VarK);
        }
        if (!vh0Var.k.containsKey(ci0Var)) {
            vh0Var.y0(ci0Var, vh0Var.r0(ci0Var, null, 0) | 16);
            vh0Var.y0(ci0Var, vh0Var.r0(ci0Var, null, 0) | 8);
        }
        vc4 vc4Var = new vc4(f, f2);
        f94Var.i().h(vc4Var);
        return vc4Var;
    }

    public final void n(f94 f94Var, k94 k94Var) throws IOException {
        vc4 vc4VarM = m(f94Var, 20.0f, 19.0f);
        float fMin = Math.min(vc4VarM.i(), vc4VarM.d());
        k94Var.i0(4.0f);
        k94Var.g0(1);
        k94Var.c0(0);
        k94Var.h0(0.59f);
        float f = (fMin * 0.001f) / 0.8f;
        k94Var.r0(sl3.f(f, f));
        k94Var.r0(sl3.i(0.0f, 50.0f));
        yd4.H.H("a20");
        k94Var.G();
    }

    public final void o(f94 f94Var, k94 k94Var) throws IOException {
        vc4 vc4VarM = m(f94Var, 20.0f, 20.0f);
        k94Var.i0(4.0f);
        k94Var.g0(1);
        k94Var.c0(0);
        k94Var.S();
        k94Var.h0(1.0f);
        ja4 ja4Var = new ja4();
        ja4Var.e();
        Float fValueOf = Float.valueOf(0.6f);
        ja4Var.h(fValueOf);
        ja4Var.g(fValueOf);
        ja4Var.f(b04.a);
        k94Var.b0(ja4Var);
        k94Var.j0();
        float fI = vc4VarM.i() / 2.0f;
        float fD = vc4VarM.d() / 2.0f;
        u84.d(k94Var, fI, fD, 6.36f);
        k94Var.D();
        k94Var.P();
        k94Var.h0(0.59f);
        u84.d(k94Var, fI, fD, 6.36f);
        u84.e(k94Var, fI, fD, 9.756f);
        k94Var.G();
    }

    public final void p(f94 f94Var, k94 k94Var) throws IOException {
        m(f94Var, 18.0f, 18.0f);
        k94Var.i0(4.0f);
        k94Var.g0(1);
        k94Var.c0(0);
        k94Var.h0(200.0f);
        k94Var.S();
        k94Var.h0(1.0f);
        ja4 ja4Var = new ja4();
        ja4Var.e();
        Float fValueOf = Float.valueOf(0.6f);
        ja4Var.h(fValueOf);
        ja4Var.g(fValueOf);
        ja4Var.f(b04.a);
        k94Var.b0(ja4Var);
        k94Var.j0();
        k94Var.a(0.3f, 0.3f, 17.4f, 17.4f);
        k94Var.D();
        k94Var.P();
        k94Var.r0(sl3.f(0.003f, 0.003f));
        k94Var.r0(sl3.i(500.0f, -300.0f));
        k94Var.J(2549.0f, 5269.0f);
        k94Var.m(1307.0f, 5269.0f, 300.0f, 4451.0f, 300.0f, 3441.0f);
        k94Var.m(300.0f, 3023.0f, 474.0f, 2640.0f, 764.0f, 2331.0f);
        k94Var.m(633.0f, 1985.0f, 361.0f, 1691.0f, 357.0f, 1688.0f);
        k94Var.m(299.0f, 1626.0f, 283.0f, 1537.0f, 316.0f, 1459.0f);
        k94Var.m(350.0f, 1382.0f, 426.0f, 1332.0f, 510.0f, 1332.0f);
        k94Var.m(1051.0f, 1332.0f, 1477.0f, 1558.0f, 1733.0f, 1739.0f);
        k94Var.m(1987.0f, 1659.0f, 2261.0f, 1613.0f, 2549.0f, 1613.0f);
        k94Var.m(3792.0f, 1613.0f, 4799.0f, 2431.0f, 4799.0f, 3441.0f);
        k94Var.m(4799.0f, 4451.0f, 3792.0f, 5269.0f, 2549.0f, 5269.0f);
        k94Var.j();
        k94Var.J(-400.0f, 400.0f);
        k94Var.H(-400.0f, 6200.0f);
        k94Var.H(5400.0f, 6200.0f);
        k94Var.H(5400.0f, 400.0f);
        k94Var.d();
    }

    public final void q(f94 f94Var, k94 k94Var) throws IOException {
        vc4 vc4VarM = m(f94Var, 19.0f, 19.0f);
        float fMin = Math.min(vc4VarM.i(), vc4VarM.d());
        float f = fMin / 10.0f;
        float f2 = fMin / 5.0f;
        k94Var.i0(4.0f);
        k94Var.g0(1);
        k94Var.c0(0);
        k94Var.h0(0.59f);
        k94Var.J(f, f2);
        k94Var.H(f2, f);
        float f3 = fMin / 2.0f;
        float f4 = f3 - f;
        k94Var.H(f3, f4);
        float f5 = fMin - f2;
        k94Var.H(f5, f);
        float f6 = fMin - f;
        k94Var.H(f6, f2);
        float f7 = f3 + f;
        k94Var.H(f7, f3);
        k94Var.H(f6, f5);
        k94Var.H(f5, f6);
        k94Var.H(f3, f7);
        k94Var.H(f2, f6);
        k94Var.H(f, f5);
        k94Var.H(f4, f3);
        k94Var.d();
    }

    public final void r(f94 f94Var, k94 k94Var) throws IOException {
        vc4 vc4VarM = m(f94Var, 20.0f, 20.0f);
        float fMin = Math.min(vc4VarM.i(), vc4VarM.d());
        k94Var.i0(4.0f);
        k94Var.g0(0);
        k94Var.c0(0);
        k94Var.h0(0.61f);
        float f = (fMin * 0.001f) / 1.5f;
        k94Var.r0(sl3.f(f, f));
        k94Var.r0(sl3.i(0.0f, 50.0f));
        yd4.G.H("circleplus");
        k94Var.G();
    }

    public final void s(f94 f94Var, k94 k94Var) throws IOException {
        vc4 vc4VarM = m(f94Var, 20.0f, 20.0f);
        float fMin = Math.min(vc4VarM.i(), vc4VarM.d());
        k94Var.i0(4.0f);
        k94Var.g0(1);
        k94Var.c0(0);
        k94Var.h0(0.59f);
        k94Var.S();
        k94Var.h0(1.0f);
        ja4 ja4Var = new ja4();
        ja4Var.e();
        Float fValueOf = Float.valueOf(0.6f);
        ja4Var.h(fValueOf);
        ja4Var.g(fValueOf);
        ja4Var.f(b04.a);
        k94Var.b0(ja4Var);
        k94Var.j0();
        float f = fMin / 2.0f;
        float f2 = f - 1.0f;
        u84.e(k94Var, f, f, f2);
        k94Var.D();
        k94Var.P();
        k94Var.S();
        float f3 = (fMin * 0.001f) / 2.25f;
        k94Var.r0(sl3.f(f3, f3));
        k94Var.r0(sl3.i(500.0f, 375.0f));
        yd4.F.H("question");
        k94Var.P();
        u84.e(k94Var, f, f, f2);
        k94Var.G();
    }

    public final void t(f94 f94Var, k94 k94Var) throws IOException {
        vc4 vc4VarM = m(f94Var, 17.0f, 20.0f);
        k94Var.i0(4.0f);
        k94Var.g0(0);
        k94Var.c0(0);
        k94Var.h0(0.59f);
        k94Var.J((vc4VarM.i() / 2.0f) - 1.0f, vc4VarM.d() - 2.0f);
        k94Var.H(1.0f, 1.0f);
        k94Var.H(vc4VarM.i() - 2.0f, 1.0f);
        k94Var.d();
    }

    public final void u(f94 f94Var, k94 k94Var) throws IOException {
        m(f94Var, 13.0f, 18.0f);
        k94Var.i0(4.0f);
        k94Var.g0(1);
        k94Var.c0(0);
        k94Var.h0(200.0f);
        k94Var.r0(sl3.f(0.003f, 0.003f));
        k94Var.r0(sl3.e(Math.toRadians(45.0d), 2500.0f, -800.0f));
        k94Var.J(4799.0f, 4004.0f);
        k94Var.m(4799.0f, 3149.0f, 4107.0f, 2457.0f, 3253.0f, 2457.0f);
        k94Var.m(3154.0f, 2457.0f, 3058.0f, 2466.0f, 2964.0f, 2484.0f);
        k94Var.H(2753.0f, 2246.0f);
        k94Var.m(2713.0f, 2201.0f, 2656.0f, 2175.0f, 2595.0f, 2175.0f);
        k94Var.H(2268.0f, 2175.0f);
        k94Var.H(2268.0f, 1824.0f);
        k94Var.m(2268.0f, 1707.0f, 2174.0f, 1613.0f, 2057.0f, 1613.0f);
        k94Var.H(1706.0f, 1613.0f);
        k94Var.H(1706.0f, 1261.0f);
        k94Var.m(1706.0f, 1145.0f, 1611.0f, 1050.0f, 1495.0f, 1050.0f);
        k94Var.H(510.0f, 1050.0f);
        k94Var.m(394.0f, 1050.0f, 300.0f, 1145.0f, 300.0f, 1261.0f);
        k94Var.H(300.0f, 1947.0f);
        k94Var.m(300.0f, 2003.0f, 322.0f, 2057.0f, 361.0f, 2097.0f);
        k94Var.H(1783.0f, 3519.0f);
        k94Var.m(1733.0f, 3671.0f, 1706.0f, 3834.0f, 1706.0f, 4004.0f);
        k94Var.m(1706.0f, 4858.0f, 2398.0f, 5550.0f, 3253.0f, 5550.0f);
        k94Var.m(4109.0f, 5550.0f, 4799.0f, 4860.0f, 4799.0f, 4004.0f);
        k94Var.j();
        k94Var.J(3253.0f, 4425.0f);
        k94Var.m(3253.0f, 4192.0f, 3441.0f, 4004.0f, 3674.0f, 4004.0f);
        k94Var.m(3907.0f, 4004.0f, 4096.0f, 4192.0f, 4096.0f, 4425.0f);
        k94Var.m(4096.0f, 4658.0f, 3907.0f, 4847.0f, 3674.0f, 4847.0f);
        k94Var.m(3441.0f, 4847.0f, 3253.0f, 4658.0f, 3253.0f, 4425.0f);
        k94Var.G();
    }

    public final void v(f94 f94Var, k94 k94Var) throws IOException {
        m(f94Var, 13.0f, 20.0f);
        k94Var.i0(4.0f);
        k94Var.g0(0);
        k94Var.c0(0);
        k94Var.h0(0.59f);
        k94Var.J(6.4995f, 20.0f);
        k94Var.H(0.295f, 7.287f);
        k94Var.H(12.705f, 7.287f);
        k94Var.d();
        k94Var.r0(sl3.f(0.004f, 0.004f));
        k94Var.r0(sl3.i(200.0f, 0.0f));
        yd4 yd4Var = yd4.F;
        yd4Var.H("N");
        k94Var.r0(sl3.i(1300.0f, 0.0f));
        yd4Var.H(hy5.m);
        k94Var.D();
    }

    public final void w(f94 f94Var, k94 k94Var) throws IOException {
        vc4 vc4VarM = m(f94Var, 18.0f, 20.0f);
        k94Var.i0(4.0f);
        k94Var.g0(1);
        k94Var.c0(0);
        k94Var.h0(0.61f);
        float fI = vc4VarM.i();
        float fD = vc4VarM.d();
        k94Var.a(1.0f, 1.0f, fI - 2.0f, fD - 2.0f);
        float f = fI / 4.0f;
        float f2 = fD / 7.0f;
        float f3 = 2.0f * f2;
        k94Var.J(f, f3);
        float f4 = ((fI * 3.0f) / 4.0f) - 1.0f;
        k94Var.H(f4, f3);
        float f5 = 3.0f * f2;
        k94Var.J(f, f5);
        k94Var.H(f4, f5);
        float f6 = 4.0f * f2;
        k94Var.J(f, f6);
        k94Var.H(f4, f6);
        float f7 = f2 * 5.0f;
        k94Var.J(f, f7);
        k94Var.H(f4, f7);
        k94Var.G();
    }

    public final void x(f94 f94Var, k94 k94Var) throws IOException {
        vc4 vc4VarM = m(f94Var, 20.0f, 20.0f);
        float fMin = Math.min(vc4VarM.i(), vc4VarM.d());
        k94Var.i0(4.0f);
        k94Var.g0(1);
        k94Var.c0(0);
        k94Var.h0(0.59f);
        k94Var.S();
        k94Var.h0(1.0f);
        ja4 ja4Var = new ja4();
        ja4Var.e();
        Float fValueOf = Float.valueOf(0.6f);
        ja4Var.h(fValueOf);
        ja4Var.g(fValueOf);
        ja4Var.f(b04.a);
        k94Var.b0(ja4Var);
        k94Var.j0();
        float f = fMin / 2.0f;
        float f2 = f - 1.0f;
        u84.e(k94Var, f, f, f2);
        k94Var.D();
        k94Var.P();
        k94Var.S();
        float f3 = (fMin * 0.001f) / 3.0f;
        k94Var.r0(sl3.f(f3, f3));
        k94Var.r0(sl3.i(850.0f, 900.0f));
        yd4.E.H("paragraph");
        k94Var.P();
        k94Var.G();
        u84.d(k94Var, f, f, f2);
        k94Var.q0();
    }

    public final void y(f94 f94Var, k94 k94Var) throws IOException {
        vc4 vc4VarM = m(f94Var, 20.0f, 20.0f);
        float fMin = Math.min(vc4VarM.i(), vc4VarM.d());
        k94Var.i0(4.0f);
        k94Var.g0(1);
        k94Var.c0(0);
        k94Var.h0(0.59f);
        k94Var.S();
        k94Var.h0(1.0f);
        ja4 ja4Var = new ja4();
        ja4Var.e();
        Float fValueOf = Float.valueOf(0.6f);
        ja4Var.h(fValueOf);
        ja4Var.g(fValueOf);
        ja4Var.f(b04.a);
        k94Var.b0(ja4Var);
        k94Var.j0();
        float f = fMin / 2.0f;
        float f2 = f - 1.0f;
        u84.e(k94Var, f, f, f2);
        k94Var.D();
        k94Var.P();
        k94Var.S();
        float f3 = (fMin * 0.001f) / 1.3f;
        k94Var.r0(sl3.f(f3, f3));
        k94Var.r0(sl3.i(200.0f, 300.0f));
        yd4.H.H("a160");
        k94Var.P();
        u84.d(k94Var, f, f, f2);
        k94Var.G();
    }

    public final void z(f94 f94Var, k94 k94Var) throws IOException {
        vc4 vc4VarM = m(f94Var, 20.0f, 17.0f);
        float fMin = Math.min(vc4VarM.i(), vc4VarM.d());
        k94Var.i0(4.0f);
        k94Var.g0(1);
        k94Var.c0(0);
        k94Var.h0(0.59f);
        float f = (fMin * 0.001f) / 0.8f;
        k94Var.r0(sl3.f(f, f));
        k94Var.r0(sl3.i(0.0f, 50.0f));
        yd4.H.H("a174");
        k94Var.G();
    }
}
