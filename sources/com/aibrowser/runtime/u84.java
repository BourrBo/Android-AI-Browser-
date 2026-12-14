package com.aibrowser.runtime;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u84 {
    public static final Set c;
    public static final double d;
    public static final Set e;
    public static final Set f;
    public final x84 a;
    public final ga4 b;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("OpenArrow");
        hashSet.add("ClosedArrow");
        hashSet.add(wb4.v);
        hashSet.add(wb4.p);
        hashSet.add("Diamond");
        c = Collections.unmodifiableSet(hashSet);
        d = Math.toRadians(30.0d);
        HashSet hashSet2 = new HashSet();
        hashSet2.add("ClosedArrow");
        hashSet2.add(wb4.p);
        hashSet2.add("Diamond");
        hashSet2.add("RClosedArrow");
        hashSet2.add(wb4.v);
        e = Collections.unmodifiableSet(hashSet2);
        HashSet hashSet3 = new HashSet();
        hashSet3.add("ClosedArrow");
        hashSet3.add("OpenArrow");
        hashSet3.add("RClosedArrow");
        hashSet3.add("ROpenArrow");
        hashSet3.add("Butt");
        hashSet3.add("Slash");
        f = Collections.unmodifiableSet(hashSet3);
    }

    public u84(x84 x84Var, ga4 ga4Var) {
        this.a = x84Var;
        this.b = ga4Var;
    }

    public static vc4 a(vc4 vc4Var, float[] fArr) {
        return (fArr == null || fArr.length != 4) ? vc4Var : new vc4(vc4Var.e() + fArr[0], vc4Var.f() + fArr[1], (vc4Var.i() - fArr[0]) - fArr[2], (vc4Var.d() - fArr[1]) - fArr[3]);
    }

    public static void c(k94 k94Var, float f2, float f3, float f4) {
        double d2 = d;
        double d3 = f4;
        float fCos = ((float) (Math.cos(d2) * d3)) + f2;
        float fSin = (float) (Math.sin(d2) * d3);
        k94Var.J(fCos, f3 + fSin);
        k94Var.H(f2, f3);
        k94Var.H(fCos, f3 - fSin);
    }

    public static void d(k94 k94Var, float f2, float f3, float f4) {
        float f5 = f4 * 0.551784f;
        float f6 = f3 + f4;
        k94Var.J(f2, f6);
        float f7 = f2 + f5;
        float f8 = f2 + f4;
        float f9 = f3 + f5;
        k94Var.m(f7, f6, f8, f9, f8, f3);
        float f10 = f3 - f5;
        float f11 = f3 - f4;
        k94Var.m(f8, f10, f7, f11, f2, f11);
        float f12 = f2 - f5;
        float f13 = f2 - f4;
        k94Var.m(f12, f11, f13, f10, f13, f3);
        k94Var.m(f13, f9, f12, f6, f2, f6);
        k94Var.j();
    }

    public static void e(k94 k94Var, float f2, float f3, float f4) {
        float f5 = f4 * 0.551784f;
        float f6 = f3 + f4;
        k94Var.J(f2, f6);
        float f7 = f2 - f5;
        float f8 = f2 - f4;
        float f9 = f3 + f5;
        k94Var.m(f7, f6, f8, f9, f8, f3);
        float f10 = f3 - f5;
        float f11 = f3 - f4;
        k94Var.m(f8, f10, f7, f11, f2, f11);
        float f12 = f2 + f5;
        float f13 = f2 + f4;
        k94Var.m(f12, f11, f13, f10, f13, f3);
        k94Var.m(f13, f9, f12, f6, f2, f6);
        k94Var.j();
    }

    public static void f(String str, k94 k94Var, float f2, float f3, float f4, boolean z, boolean z2, boolean z3) {
        int i = z3 ? -1 : 1;
        if ("OpenArrow".equals(str) || "ClosedArrow".equals(str)) {
            float f5 = i * f4;
            c(k94Var, f2 + f5, f3, f5 * 9.0f);
        } else if ("Butt".equals(str)) {
            float f6 = f4 * 3.0f;
            k94Var.J(f2, f3 - f6);
            k94Var.H(f2, f3 + f6);
        } else if ("Diamond".equals(str)) {
            float f7 = f4 * 3.0f;
            k94Var.J(f2 - f7, f3);
            k94Var.H(f2, f3 + f7);
            k94Var.H(f2 + f7, f3);
            k94Var.H(f2, f3 - f7);
            k94Var.j();
        } else if (wb4.v.equals(str)) {
            float f8 = f4 * 3.0f;
            float f9 = f2 - f8;
            float f10 = f3 - f8;
            float f11 = 6.0f * f4;
            k94Var.a(f9, f10, f11, f11);
        } else if (wb4.p.equals(str)) {
            d(k94Var, f2, f3, f4 * 3.0f);
        } else if ("ROpenArrow".equals(str) || "RClosedArrow".equals(str)) {
            float f12 = (-i) * f4;
            c(k94Var, f2 + f12, f3, f12 * 9.0f);
        } else if ("Slash".equals(str)) {
            double d2 = f4 * 9.0f;
            k94Var.J(((float) (Math.cos(Math.toRadians(60.0d)) * d2)) + f2, ((float) (Math.sin(Math.toRadians(60.0d)) * d2)) + f3);
            k94Var.H(f2 + ((float) (Math.cos(Math.toRadians(240.0d)) * d2)), f3 + ((float) (Math.sin(Math.toRadians(240.0d)) * d2)));
        }
        if ("RClosedArrow".equals(str) || "ClosedArrow".equals(str)) {
            k94Var.j();
        }
        k94Var.w(f4, z, e.contains(str) && z2);
    }

    public static vc4 j(vc4 vc4Var, float f2) {
        float fE = vc4Var.e() + f2;
        float f3 = vc4Var.f() + f2;
        float f4 = f2 * 2.0f;
        return new vc4(fE, f3, vc4Var.i() - f4, vc4Var.d() - f4);
    }

    public static void l(k94 k94Var, float f2) {
        if (f2 < 1.0f) {
            ja4 ja4Var = new ja4();
            ja4Var.h(Float.valueOf(f2));
            ja4Var.g(Float.valueOf(f2));
            k94Var.b0(ja4Var);
        }
    }

    public final ki0 b() {
        xh0 xh0Var = this.b.k;
        ki0 ki0Var = new ki0(xh0Var.r);
        xh0Var.n.add(ki0Var);
        return ki0Var;
    }

    public final w94 h() {
        return this.a.g(ci0.g0);
    }

    public final k94 i(boolean z) {
        x84 x84Var = this.a;
        j94 j94VarE = x84Var.e();
        if (j94VarE == null) {
            j94VarE = new j94((byte) 1);
            x84Var.k.A0(ci0.C, j94VarE);
        }
        j94 j94VarG = j94VarE.g();
        if (j94VarG == null || !(j94VarG.l instanceof ki0)) {
            j94VarG = new j94(b(), (byte) 2);
            j94VarE.l.A0(ci0.n3, j94VarG);
        }
        l94 l94VarC = j94VarG.c();
        id4 id4Var = l94VarC.k;
        vc4 vc4VarK = x84Var.k();
        l94VarC.h(vc4VarK);
        l94VarC.i(g6.e(-vc4VarK.e(), -vc4VarK.f()));
        if (l94VarC.f() == null) {
            new HashMap();
            vh0 vh0Var = new vh0();
            ki0 ki0Var = (ki0) id4Var.l;
            ci0 ci0Var = ci0.k4;
            ki0Var.getClass();
            ki0Var.z0(ci0Var, vh0Var);
        }
        return new k94(((ki0) id4Var.l).G0(z ? ci0.K1 : null), l94VarC.f());
    }

    public final vc4 k(e94 e94Var, float f2) {
        float[] fArrX = e94Var.x();
        int length = fArrX.length;
        x84 x84Var = this.a;
        if (length != 0) {
            return j(a(x84Var.k(), fArrX), f2 / 2.0f);
        }
        float f3 = f2 / 2.0f;
        vc4 vc4VarJ = j(x84Var.k(), f3);
        e94Var.B(f3, f3, f3, f3);
        vc4 vc4VarK = x84Var.k();
        float[] fArrX2 = e94Var.x();
        if (fArrX2.length == 4) {
            vc4VarK = new vc4(vc4VarK.e() - fArrX2[0], vc4VarK.f() - fArrX2[1], vc4VarK.i() + fArrX2[0] + fArrX2[2], vc4VarK.d() + fArrX2[1] + fArrX2[3]);
        }
        e94Var.n(vc4VarK);
        vc4 vc4VarK2 = x84Var.k();
        l94 l94VarI = e94Var.i();
        g6 g6VarE = g6.e(-vc4VarK2.e(), -vc4VarK2.f());
        l94VarI.h(vc4VarK2);
        l94VarI.i(g6VarE);
        return vc4VarJ;
    }

    public void g() {
    }
}
