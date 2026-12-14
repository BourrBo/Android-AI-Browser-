package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d11 {
    public static final a11 a;

    static {
        zn1 zn1Var = uh.a;
        long j = ps0.c;
        long j2 = ps0.b;
        a = new a11(j, j2, j2, ps0.b(0.38f, j2), ps0.b(0.38f, j2));
    }

    public static final void a(a11 a11Var, lq3 lq3Var, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-527864079);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(a11Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(lq3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(mv0Var) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            w30 w30Var = c11.a;
            aa5 aa5VarA = ba5.a(4.0f);
            boolean z = vk1.a(3.0f, 0.0f) > 0;
            long j = wc2.a;
            lq3 lq3VarB = ys7.b(ds3.Y(en7.b(y75.n((vk1.a(3.0f, 0.0f) > 0 || z) ? lq3Var.y0(new zp5(aa5VarA, z, j, j)) : lq3Var, a11Var.a, rl3.L)), 0.0f, c11.d, 1), ys7.a(z92Var), true);
            int i3 = (i2 << 3) & 7168;
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var, 0);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarB);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, gt0VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            mv0Var.f(ht0.a, z92Var, Integer.valueOf(((i3 >> 6) & 112) | 6));
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa((byte) 9, i, a11Var, lq3Var, mv0Var);
        }
    }

    public static final void b(lq3 lq3Var, a11 a11Var, k82 k82Var, z92 z92Var, int i, int i2) {
        int i3;
        int i4;
        z92Var.X(-625529233);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else {
            i3 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (z92Var.f(a11Var) ? 32 : 16);
        }
        int i7 = i4 | (z92Var.h(k82Var) ? 256 : 128);
        if (z92Var.N(i7 & 1, (i7 & 147) != 146)) {
            if (i5 != 0) {
                lq3Var = iq3.k;
            }
            if (i6 != 0) {
                a11Var = a;
            }
            a(a11Var, lq3Var, ds3.e0(-250345048, new cc0(k82Var, a11Var, (byte) 3), z92Var), z92Var, ((i7 << 3) & 112) | ((i7 >> 3) & 14) | 384);
        } else {
            z92Var.Q();
        }
        lq3 lq3Var2 = lq3Var;
        a11 a11Var2 = a11Var;
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new hk(lq3Var2, a11Var2, k82Var, i, i2);
        }
    }

    public static final void c(String str, boolean z, a11 a11Var, lq3 lq3Var, p82 p82Var, z72 z72Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-2001167027);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.f(a11Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.f(lq3Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.h(p82Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= z92Var.h(z72Var) ? 131072 : 65536;
        }
        if (z92Var.N(i2 & 1, (74899 & i2) != 74898)) {
            w30 w30Var = c11.a;
            float f = c11.c;
            pw pwVar = new pw(f, new lw((byte) 0));
            boolean z2 = ((i2 & 112) == 32) | ((458752 & i2) == 131072);
            Object objK = z92Var.K();
            if (z2 || objK == dx0.a) {
                objK = new ft((byte) 1, z72Var, z);
                z92Var.g0(objK);
            }
            lq3 lq3VarY = ds3.Y(qt5.j(qp2.x(lq3Var, z, str, (z72) objK, 12).y0(qt5.a), 112.0f, 48.0f, 280.0f, 48.0f), f, 0.0f, 2);
            la5 la5VarA = ka5.a(pwVar, w30Var, z92Var, 54);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarY);
            xw0.c.getClass();
            z92Var.Z();
            boolean z3 = z92Var.S;
            xx0 xx0Var = i63.c0;
            if (z3) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var, la5VarA);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var3 = wz7.q;
            qu2.M(tv0Var3, z92Var, numValueOf);
            qu2.F(z92Var);
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var, lq3VarD0);
            if (p82Var == null) {
                z92Var.W(-1597947094);
                z92Var.p(false);
            } else {
                z92Var.W(-1597947093);
                float f2 = c11.e;
                lq3 lq3VarG = qt5.g(iq3.k, f2, 0.0f, f2, f2, 2);
                am3 am3VarC = g70.c(lr0.l, false);
                int iHashCode2 = Long.hashCode(z92Var.T);
                zl4 zl4VarL2 = z92Var.l();
                lq3 lq3VarD1 = he.d0(z92Var, lq3VarG);
                z92Var.Z();
                if (z92Var.S) {
                    z92Var.k(xx0Var);
                } else {
                    z92Var.j0();
                }
                qu2.M(tv0Var, z92Var, am3VarC);
                qu2.M(tv0Var2, z92Var, zl4VarL2);
                ps4.t(iHashCode2, z92Var, tv0Var3, z92Var);
                qu2.M(tv0Var4, z92Var, lq3VarD1);
                p82Var.f(new ps0(z ? a11Var.c : a11Var.e), z92Var, 0);
                z92Var.p(true);
                z92Var.p(false);
            }
            long j = z ? a11Var.b : a11Var.d;
            qp2.g(str, new y63(1.0f, true), new jc6(j, c11.h, c11.i, c11.k, c11.b, 0, c11.j, 16613240), 0, false, 1, 0, z92Var, (i2 & 14) | 1572864, 952);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g30(str, z, a11Var, lq3Var, p82Var, z72Var, i);
        }
    }
}
