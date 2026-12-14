package com.aibrowser.runtime;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xo {
    public static final zn1 a = new zn1(new t6((byte) 7), (byte) 0);
    public static final float b;
    public static final float c;

    static {
        new gc3(new t6((byte) 8));
        new y31(0.8f, 0.0f, 0.8f, 0.15f);
        b = 4.0f;
        c = 12.0f;
    }

    public static final void a(final lq3 lq3Var, final mv0 mv0Var, final jc6 jc6Var, final jc6 jc6Var2, final mv0 mv0Var2, final mv0 mv0Var3, final float f, final jv6 jv6Var, final gf6 gf6Var, z92 z92Var, final int i, final int i2) {
        int i3;
        mv0 mv0Var4;
        float f2;
        int i4;
        v30 v30Var = lr0.x;
        z92Var.X(-2033800111);
        if ((i & 6) == 0) {
            i3 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= z92Var.h(mv0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= z92Var.f(jc6Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= z92Var.h(null) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= z92Var.f(jc6Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= z92Var.f(v30Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= z92Var.h(mv0Var2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            mv0Var4 = mv0Var3;
            i3 |= z92Var.h(mv0Var4) ? 8388608 : 4194304;
        } else {
            mv0Var4 = mv0Var3;
        }
        if ((100663296 & i) == 0) {
            f2 = f;
            i3 |= z92Var.c(f2) ? 67108864 : 33554432;
        } else {
            f2 = f;
        }
        if ((805306368 & i) == 0) {
            i3 |= z92Var.f(jv6Var) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (z92Var.f(gf6Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= z92Var.f(null) ? 32 : 16;
        }
        if (z92Var.N(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            ((ib1) z92Var.j(a)).a(new ks5(lq3Var, mv0Var, jc6Var, jc6Var2, mv0Var2, mv0Var4, f2, jv6Var, gf6Var), z92Var, 0);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.vo
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    xo.a(lq3Var, mv0Var, jc6Var, jc6Var2, mv0Var2, mv0Var3, f, jv6Var, gf6Var, (z92) obj, hw2.z(i | 1), hw2.z(i2));
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(final mv0 mv0Var, lq3 lq3Var, final mv0 mv0Var2, final mv0 mv0Var3, float f, jv6 jv6Var, gf6 gf6Var, z92 z92Var, final int i) {
        final lq3 lq3Var2;
        final float f2;
        final jv6 jv6Var2;
        final gf6 gf6Var2;
        gf6 gf6Var3;
        lq3 lq3Var3;
        float f3;
        jv6 jv6Var3;
        gf6 gf6Var4;
        z92Var.X(1784421840);
        int i2 = i | 13197360;
        if (z92Var.N(i2 & 1, (4793491 & i2) != 4793490)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                WeakHashMap weakHashMap = qw6.w;
                be3 be3Var = new be3(new km6(hq2.n(z92Var).g, hq2.n(z92Var).b), 15 | 16);
                us0 us0Var = (us0) z92Var.j(ws0.a);
                gf6 gf6Var5 = us0Var.e0;
                if (gf6Var5 == null) {
                    gf6Var3 = new gf6(ws0.d(us0Var, uy2.a), ws0.d(us0Var, uy2.c), ws0.d(us0Var, uy2.b), ws0.d(us0Var, uy2.e), ws0.d(us0Var, uy2.f), ws0.d(us0Var, uy2.d));
                    us0Var.e0 = gf6Var3;
                } else {
                    gf6Var3 = gf6Var5;
                }
                lq3Var3 = iq3.k;
                f3 = 64.0f;
                jv6Var3 = be3Var;
                gf6Var4 = gf6Var3;
            } else {
                z92Var.Q();
                lq3Var3 = lq3Var;
                f3 = f;
                jv6Var3 = jv6Var;
                gf6Var4 = gf6Var;
            }
            z92Var.q();
            a(lq3Var3, mv0Var, bl6.a(pp2.a, z92Var), jc6.d, mv0Var2, mv0Var3, (vk1.b(f3, Float.NaN) || vk1.b(f3, Float.POSITIVE_INFINITY)) ? 64.0f : f3, jv6Var3, gf6Var4, z92Var, 14380086, 48);
            lq3Var2 = lq3Var3;
            jv6Var2 = jv6Var3;
            gf6Var2 = gf6Var4;
            f2 = f3;
        } else {
            z92Var.Q();
            lq3Var2 = lq3Var;
            f2 = f;
            jv6Var2 = jv6Var;
            gf6Var2 = gf6Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(lq3Var2, mv0Var2, mv0Var3, f2, jv6Var2, gf6Var2, i) { // from class: com.aibrowser.runtime.uo
                public final /* synthetic */ lq3 l;
                public final /* synthetic */ mv0 m;
                public final /* synthetic */ mv0 n;
                public final /* synthetic */ float o;
                public final /* synthetic */ jv6 p;
                public final /* synthetic */ gf6 q;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(3463);
                    xo.b(this.k, this.l, this.m, this.n, this.o, this.p, this.q, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void c(final lq3 lq3Var, final x02 x02Var, final long j, final long j2, final long j3, long j4, final mv0 mv0Var, final jc6 jc6Var, final jc6 jc6Var2, z72 z72Var, final mv0 mv0Var2, mv0 mv0Var3, final float f, z92 z92Var, final int i) {
        final z72 z72Var2;
        mv0 mv0Var4;
        final long j5 = j4;
        v30 v30Var = lr0.x;
        z92Var.X(126395868);
        int i2 = i | (z92Var.f(lq3Var) ? 4 : 2) | (z92Var.f(x02Var) ? 32 : 16) | (z92Var.e(j) ? 256 : 128) | (z92Var.e(j2) ? 2048 : 1024) | (z92Var.e(j3) ? 16384 : 8192) | (z92Var.e(j5) ? 131072 : 65536) | (z92Var.h(mv0Var) ? 1048576 : 524288) | (z92Var.f(jc6Var) ? 8388608 : 4194304) | (z92Var.h(null) ? 67108864 : 33554432) | (z92Var.f(jc6Var2) ? 536870912 : 268435456);
        int i3 = 1600566 | (z92Var.f(v30Var) ? 256 : 128) | (z92Var.h(mv0Var2) ? 131072 : 65536) | (z92Var.c(f) ? 8388608 : 4194304);
        if (z92Var.N(i2 & 1, ((i2 & 306783379) == 306783378 && (4793491 & i3) == 4793490) ? false : true)) {
            boolean z = ((i2 & 112) == 32) | ((i3 & 896) == 256) | ((29360128 & i3) == 8388608);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (z || objK == wz7Var) {
                objK = new if6(x02Var, f);
                z92Var.g0(objK);
            }
            if6 if6Var = (if6) objK;
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3Var);
            xw0.c.getClass();
            z92Var.Z();
            boolean z2 = z92Var.S;
            xx0 xx0Var = i63.c0;
            if (z2) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var, if6Var);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var, zl4VarL);
            tv0 tv0Var3 = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var3);
            }
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var, lq3VarD0);
            iq3 iq3Var = iq3.k;
            lq3 lq3VarT = ds3.T(iq3Var, "navigationIcon");
            float f2 = b;
            lq3 lq3VarZ = ds3.Z(lq3VarT, f2, 0.0f, 0.0f, 0.0f, 14);
            x30 x30Var = lr0.l;
            am3 am3VarC = g70.c(x30Var, false);
            int iB2 = y75.B(z92Var);
            zl4 zl4VarL2 = z92Var.l();
            lq3 lq3VarD1 = he.d0(z92Var, lq3VarZ);
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            qu2.M(tv0Var, z92Var, am3VarC);
            qu2.M(tv0Var2, z92Var, zl4VarL2);
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB2))) {
                ps4.s(iB2, z92Var, iB2, tv0Var3);
            }
            qu2.M(tv0Var4, z92Var, lq3VarD1);
            zn1 zn1Var = e01.a;
            b91.f(zn1Var.a(new ps0(j)), mv0Var2, z92Var, ((i3 >> 12) & 112) | 8);
            z92Var.p(true);
            z92Var.W(-1359701523);
            lq3 lq3VarY = ds3.Y(ds3.T(iq3Var, "title"), f2, 0.0f, 2);
            z92Var.W(510340109);
            z92Var.p(false);
            lq3 lq3VarY0 = lq3VarY.y0(iq3Var);
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                z72Var2 = z72Var;
                objK2 = new i8(z72Var2, (byte) 1);
                z92Var.g0(objK2);
            } else {
                z72Var2 = z72Var;
            }
            lq3 lq3VarE = y75.E(lq3VarY0, (k82) objK2);
            am3 am3VarC2 = g70.c(x30Var, false);
            int iB3 = y75.B(z92Var);
            zl4 zl4VarL3 = z92Var.l();
            lq3 lq3VarD2 = he.d0(z92Var, lq3VarE);
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            qu2.M(tv0Var, z92Var, am3VarC2);
            qu2.M(tv0Var2, z92Var, zl4VarL3);
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB3))) {
                ps4.s(iB3, z92Var, iB3, tv0Var3);
            }
            qu2.M(tv0Var4, z92Var, lq3VarD2);
            hq2.d(j2, jc6Var, mv0Var, z92Var, ((i2 >> 9) & 14) | ((i2 >> 18) & 112) | ((i2 >> 12) & 896));
            z92Var.p(true);
            z92Var.p(false);
            lq3 lq3VarZ2 = ds3.Z(ds3.T(iq3Var, "actionIcons"), 0.0f, 0.0f, f2, 0.0f, 11);
            am3 am3VarC3 = g70.c(x30Var, false);
            int iB4 = y75.B(z92Var);
            zl4 zl4VarL4 = z92Var.l();
            lq3 lq3VarD3 = he.d0(z92Var, lq3VarZ2);
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            qu2.M(tv0Var, z92Var, am3VarC3);
            qu2.M(tv0Var2, z92Var, zl4VarL4);
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB4))) {
                ps4.s(iB4, z92Var, iB4, tv0Var3);
            }
            qu2.M(tv0Var4, z92Var, lq3VarD3);
            j5 = j4;
            mv0Var4 = mv0Var3;
            b91.f(zn1Var.a(new ps0(j5)), mv0Var4, z92Var, 56);
            z92Var.p(true);
            z92Var.p(true);
        } else {
            z72Var2 = z72Var;
            mv0Var4 = mv0Var3;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            final mv0 mv0Var5 = mv0Var4;
            s05VarR.d = new o82(x02Var, j, j2, j3, j5, mv0Var, jc6Var, jc6Var2, z72Var2, mv0Var2, mv0Var5, f, i) { // from class: com.aibrowser.runtime.wo
                public final /* synthetic */ x02 l;
                public final /* synthetic */ long m;
                public final /* synthetic */ long n;
                public final /* synthetic */ long o;
                public final /* synthetic */ long p;
                public final /* synthetic */ mv0 q;
                public final /* synthetic */ jc6 r;
                public final /* synthetic */ jc6 s;
                public final /* synthetic */ z72 t;
                public final /* synthetic */ mv0 u;
                public final /* synthetic */ mv0 v;
                public final /* synthetic */ float w;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(1);
                    xo.c(this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }
}
