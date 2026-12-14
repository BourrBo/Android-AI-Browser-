package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pu7 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final cn2 cn2Var, final k82 k82Var, final k82 k82Var2, z92 z92Var, int i) {
        final byte b;
        z92 z92Var2 = z92Var;
        z92Var2.X(1926451007);
        int i2 = i | (z92Var2.h(cn2Var) ? 4 : 2) | (z92Var2.h(k82Var) ? 32 : 16) | (z92Var2.h(k82Var2) ? 256 : 128);
        if (z92Var2.N(i2 & 1, (i2 & 147) != 146)) {
            lq3 lq3VarW = ds3.W(qt5.a, 12.0f);
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var2, 48);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarW);
            xw0.c.getClass();
            z92Var2.Z();
            boolean z = z92Var2.S;
            xx0 xx0Var = i63.c0;
            if (z) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var2, la5VarA);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var2, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var3 = wz7.q;
            qu2.M(tv0Var3, z92Var2, numValueOf);
            qu2.F(z92Var2);
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var2, lq3VarD0);
            y63 y63Var = new y63(1.0f, true);
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
            int iHashCode2 = Long.hashCode(z92Var2.T);
            zl4 zl4VarL2 = z92Var2.l();
            lq3 lq3VarD1 = he.d0(z92Var2, y63Var);
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            qu2.M(tv0Var, z92Var2, gt0VarA);
            qu2.M(tv0Var2, z92Var2, zl4VarL2);
            ps4.t(iHashCode2, z92Var2, tv0Var3, z92Var2);
            qu2.M(tv0Var4, z92Var2, lq3VarD1);
            final byte b2 = 1;
            mb6.b(cn2Var.e, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, z92Var, 0, 24960, 241662);
            mb6.b(cn2Var.c, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((zk6) z92Var.j(bl6.a)).l, z92Var, 0, 24960, 110590);
            z92Var2 = z92Var;
            z92Var2.p(true);
            boolean zH = z92Var2.h(cn2Var) | ((i2 & 112) == 32);
            Object objK = z92Var2.K();
            wz7 wz7Var = dx0.a;
            if (zH || objK == wz7Var) {
                b = 0;
                objK = new z72() { // from class: com.aibrowser.runtime.ku6
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b3 = b;
                        nm6 nm6Var = nm6.a;
                        cn2 cn2Var2 = cn2Var;
                        k82 k82Var3 = k82Var;
                        switch (b3) {
                            case 0:
                                k82Var3.A(cn2Var2.c);
                                break;
                            default:
                                k82Var3.A(cn2Var2.a);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var2.g0(objK);
            } else {
                b = 0;
            }
            y75.l((z72) objK, null, false, null, null, null, cm7.b, z92Var2, 805306368, 510);
            boolean z2 = (z92Var2.h(cn2Var) ? 1 : 0) | ((i2 & 896) == 256 ? (byte) 1 : b);
            Object objK2 = z92Var2.K();
            if (z2 != 0 || objK2 == wz7Var) {
                objK2 = new z72() { // from class: com.aibrowser.runtime.ku6
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b3 = b2;
                        nm6 nm6Var = nm6.a;
                        cn2 cn2Var2 = cn2Var;
                        k82 k82Var3 = k82Var2;
                        switch (b3) {
                            case 0:
                                k82Var3.A(cn2Var2.c);
                                break;
                            default:
                                k82Var3.A(cn2Var2.a);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var2.g0(objK2);
            }
            y75.l((z72) objK2, null, false, null, null, null, cm7.c, z92Var2, 805306368, 510);
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new fp5(cn2Var, k82Var, k82Var2, i, (byte) 3);
        }
    }

    public static final void b(z72 z72Var, k82 k82Var, nu6 nu6Var, z92 z92Var, int i) {
        nu6 nu6Var2;
        int i2;
        nu6 nu6Var3;
        nu6 nu6Var4;
        z92 z92Var2 = z92Var;
        z72Var.getClass();
        k82Var.getClass();
        z92Var2.X(-2142443109);
        int i3 = i | (z92Var2.h(z72Var) ? 4 : 2) | (z92Var2.h(k82Var) ? 32 : 16) | 128;
        if (z92Var2.N(i3 & 1, (i3 & 147) != 146)) {
            z92Var2.S();
            if ((i & 1) == 0 || z92Var2.x()) {
                ns6 ns6VarA = oh3.a(z92Var2);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-897);
                    nu6Var3 = (nu6) vp2.B(f35.a.b(nu6.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var2), hq2.y(ns6VarA), z92Var2);
                }
            } else {
                z92Var2.Q();
                i2 = i3 & (-897);
                nu6Var3 = nu6Var;
            }
            z92Var2.q();
            ku3 ku3VarY = qp2.y(nu6Var3.e, z92Var2);
            zy1 zy1Var = qt5.c;
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, zy1Var);
            xw0.c.getClass();
            z92Var2.Z();
            boolean z = z92Var2.S;
            xx0 xx0Var = i63.c0;
            if (z) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var2, gt0VarA);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var2, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var3 = wz7.q;
            qu2.M(tv0Var3, z92Var2, numValueOf);
            qu2.F(z92Var2);
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var2, lq3VarD0);
            lq3 lq3VarW = ds3.W(qt5.a, 8.0f);
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var2, 48);
            int iHashCode2 = Long.hashCode(z92Var2.T);
            zl4 zl4VarL2 = z92Var2.l();
            lq3 lq3VarD1 = he.d0(z92Var2, lq3VarW);
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(xx0Var);
            } else {
                z92Var2.j0();
            }
            qu2.M(tv0Var, z92Var2, la5VarA);
            qu2.M(tv0Var2, z92Var2, zl4VarL2);
            ps4.t(iHashCode2, z92Var2, tv0Var3, z92Var2);
            qu2.M(tv0Var4, z92Var2, lq3VarD1);
            y75.l(z72Var, null, false, null, null, null, cm7.a, z92Var, (i2 & 14) | 805306368, 510);
            nu6 nu6Var5 = nu6Var3;
            mb6.b(ao2.B(R.string.web_apps_title, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).g, z92Var, 0, 0, 131070);
            z92Var2 = z92Var;
            z92Var2.p(true);
            if (((mu6) ku3VarY.getValue()).a.isEmpty()) {
                z92Var2.W(334723551);
                mb6.b(ao2.B(R.string.web_apps_empty, z92Var2), ds3.W(iq3.k, 24.0f), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 48, 0, 262140);
                z92Var2 = z92Var;
                z92Var2.p(false);
                nu6Var4 = nu6Var5;
            } else {
                z92Var2.W(334828021);
                nu6Var4 = nu6Var5;
                boolean zF = z92Var2.f(ku3VarY) | ((i2 & 112) == 32) | z92Var2.h(nu6Var4);
                Object objK = z92Var2.K();
                if (zF || objK == dx0.a) {
                    objK = new vq5((Object) ku3VarY, k82Var, (Object) nu6Var4, (byte) 8);
                    z92Var2.g0(objK);
                }
                qu2.b(zy1Var, null, null, null, null, null, false, null, (k82) objK, z92Var2, 6, 510);
                z92Var2.p(false);
            }
            z92Var2.p(true);
            nu6Var2 = nu6Var4;
        } else {
            z92Var2.Q();
            nu6Var2 = nu6Var;
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new fp5(z72Var, k82Var, nu6Var2, i, (byte) 2);
        }
    }

    public static final boolean c(float f, float f2, gh ghVar) {
        c15 c15Var = new c15(f - 0.005f, f2 - 0.005f, f + 0.005f, f2 + 0.005f);
        gh ghVarA = ih.a();
        gh.b(ghVarA, c15Var);
        gh ghVarA2 = ih.a();
        ghVarA2.f(ghVar, ghVarA, 1);
        boolean zIsEmpty = ghVarA2.a.isEmpty();
        ghVarA2.g();
        ghVarA.g();
        return !zIsEmpty;
    }

    public static final boolean d(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f6 * f6) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f5 * f5) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }
}
