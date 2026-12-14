package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hv7 {
    public static final Object a = new Object();
    public static boolean b;
    public static int c;

    public static final void a(final mv0 mv0Var, o82 o82Var, o82 o82Var2, jc6 jc6Var, final long j, long j2, z92 z92Var, final int i) {
        o82 o82Var3;
        long j3;
        jc6 jc6Var2;
        o82 o82Var4;
        boolean z;
        int i2;
        boolean z2;
        z92Var.X(-931325388);
        int i3 = i | (z92Var.h(mv0Var) ? 4 : 2) | (z92Var.h(o82Var) ? 32 : 16) | (z92Var.h(o82Var2) ? 256 : 128) | (z92Var.f(jc6Var) ? 2048 : 1024) | (z92Var.e(j) ? 16384 : 8192) | (z92Var.e(j2) ? 131072 : 65536);
        if (z92Var.N(i3 & 1, (74899 & i3) != 74898)) {
            float f = o82Var2 == null ? 8.0f : 0.0f;
            iq3 iq3Var = iq3.k;
            lq3 lq3VarZ = ds3.Z(iq3Var, 16.0f, 0.0f, f, 0.0f, 10);
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new af((byte) 5);
                z92Var.g0(objK);
            }
            am3 am3Var = (am3) objK;
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarZ);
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
            qu2.M(tv0Var, z92Var, am3Var);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var, zl4VarL);
            tv0 tv0Var3 = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var3);
            }
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var, lq3VarD0);
            lq3 lq3VarY = ds3.Y(ds3.T(iq3Var, "text"), 0.0f, 6.0f, 1);
            x30 x30Var = lr0.l;
            am3 am3VarC = g70.c(x30Var, false);
            int iB2 = y75.B(z92Var);
            zl4 zl4VarL2 = z92Var.l();
            lq3 lq3VarD1 = he.d0(z92Var, lq3VarY);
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
            mv0Var.invoke(z92Var, Integer.valueOf(i3 & 14));
            z92Var.p(true);
            if (o82Var != null) {
                z92Var.W(-1014168049);
                lq3 lq3VarT = ds3.T(iq3Var, "action");
                am3 am3VarC2 = g70.c(x30Var, false);
                int iB3 = y75.B(z92Var);
                zl4 zl4VarL3 = z92Var.l();
                lq3 lq3VarD2 = he.d0(z92Var, lq3VarT);
                z92Var.Z();
                i2 = 8;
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
                jc6Var2 = jc6Var;
                o82Var3 = o82Var;
                b91.g(new rx4[]{e01.a.a(new ps0(j)), mb6.a.a(jc6Var2)}, o82Var3, z92Var, 8 | (i3 & 112));
                z92Var.p(true);
                z = false;
                z92Var.p(false);
            } else {
                o82Var3 = o82Var;
                jc6Var2 = jc6Var;
                z = false;
                i2 = 8;
                z92Var.W(-1013852841);
                z92Var.p(false);
            }
            if (o82Var2 != null) {
                z92Var.W(-1013804481);
                lq3 lq3VarT2 = ds3.T(iq3Var, "dismissAction");
                am3 am3VarC3 = g70.c(x30Var, z);
                int iB4 = y75.B(z92Var);
                zl4 zl4VarL4 = z92Var.l();
                lq3 lq3VarD3 = he.d0(z92Var, lq3VarT2);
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
                j3 = j2;
                o82Var4 = o82Var2;
                b91.f(e01.a.a(new ps0(j3)), o82Var4, z92Var, i2 | ((i3 >> 3) & 112));
                z2 = true;
                z92Var.p(true);
                z92Var.p(false);
            } else {
                o82Var4 = o82Var2;
                j3 = j2;
                z2 = true;
                z92Var.W(-1013535401);
                z92Var.p(z);
            }
            z92Var.p(z2);
        } else {
            o82Var3 = o82Var;
            j3 = j2;
            jc6Var2 = jc6Var;
            o82Var4 = o82Var2;
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            final o82 o82Var5 = o82Var4;
            final jc6 jc6Var3 = jc6Var2;
            final long j4 = j3;
            final o82 o82Var6 = o82Var3;
            s05VarR.d = new o82(o82Var6, o82Var5, jc6Var3, j, j4, i) { // from class: com.aibrowser.runtime.dv5
                public final /* synthetic */ o82 l;
                public final /* synthetic */ o82 m;
                public final /* synthetic */ jc6 n;
                public final /* synthetic */ long o;
                public final /* synthetic */ long p;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(1);
                    hv7.a(this.k, this.l, this.m, this.n, this.o, this.p, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(final lq3 lq3Var, final o82 o82Var, final o82 o82Var2, final bq5 bq5Var, final long j, final long j2, final long j3, final long j4, final mv0 mv0Var, z92 z92Var, final int i) {
        int i2;
        o82 o82Var3;
        o82 o82Var4;
        bq5 bq5Var2;
        mv0 mv0Var2;
        z92Var.X(-1218779924);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            o82Var3 = o82Var;
            i2 |= z92Var.h(o82Var3) ? 32 : 16;
        } else {
            o82Var3 = o82Var;
        }
        if ((i & 384) == 0) {
            o82Var4 = o82Var2;
            i2 |= z92Var.h(o82Var4) ? 256 : 128;
        } else {
            o82Var4 = o82Var2;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.g(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            bq5Var2 = bq5Var;
            i2 |= z92Var.f(bq5Var2) ? 16384 : 8192;
        } else {
            bq5Var2 = bq5Var;
        }
        if ((196608 & i) == 0) {
            i2 |= z92Var.e(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= z92Var.e(j2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= z92Var.e(j3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= z92Var.e(j4) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            mv0Var2 = mv0Var;
            i2 |= z92Var.h(mv0Var2) ? 536870912 : 268435456;
        } else {
            mv0Var2 = mv0Var;
        }
        if (z92Var.N(i2 & 1, (306783379 & i2) != 306783378)) {
            z92Var.S();
            if ((i & 1) != 0 && !z92Var.x()) {
                z92Var.Q();
            }
            z92Var.q();
            mv0 mv0VarE0 = ds3.e0(-1343524879, new gv5(o82Var3, mv0Var2, o82Var4, j3, j4), z92Var);
            int i3 = (i2 & 14) | 12779520;
            int i4 = i2 >> 9;
            bq5 bq5Var3 = bq5Var2;
            q26.a(lq3Var, bq5Var3, j, j2, 0.0f, qt7.d, mv0VarE0, z92Var, (i4 & 7168) | i3 | (i4 & 112) | (i4 & 896), 80);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.cv5
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(i | 1);
                    hv7.b(lq3Var, o82Var, o82Var2, bq5Var, j, j2, j3, j4, mv0Var, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void c(final xu5 xu5Var, lq3 lq3Var, bq5 bq5Var, long j, long j2, long j3, long j4, long j5, z92 z92Var, final int i) {
        int i2;
        final lq3 lq3Var2;
        final bq5 bq5Var2;
        final long j6;
        final long j7;
        final long j8;
        final long j9;
        final long j10;
        long jE;
        long jE2;
        bq5 bq5Var3;
        lq3 lq3Var3;
        int i3;
        long j11;
        long j12;
        long j13;
        z92Var.X(274621471);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(xu5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 432;
        if ((i & 3072) == 0) {
            i4 = i2 | 1456;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i4 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= 4194304;
        }
        if ((100663296 & i) == 0) {
            i4 |= 33554432;
        }
        if (z92Var.N(i4 & 1, (38347923 & i4) != 38347922)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                bq5 bq5VarA = hq5.a(qt7.e, z92Var);
                jE = ws0.e(qt7.c, z92Var);
                jE2 = ws0.e(qt7.g, z92Var);
                vs0 vs0Var = qt7.a;
                long jE3 = ws0.e(vs0Var, z92Var);
                long jE4 = ws0.e(vs0Var, z92Var);
                long jE5 = ws0.e(qt7.f, z92Var);
                int i5 = i4 & (-268434433);
                bq5Var3 = bq5VarA;
                lq3Var3 = iq3.k;
                i3 = i5;
                j11 = jE3;
                j12 = jE4;
                j13 = jE5;
            } else {
                z92Var.Q();
                int i6 = i4 & (-268434433);
                bq5Var3 = bq5Var;
                jE = j;
                jE2 = j2;
                j11 = j3;
                j12 = j4;
                j13 = j5;
                i3 = i6;
                lq3Var3 = lq3Var;
            }
            z92Var.q();
            xu5Var.a.getClass();
            z92Var.W(-663517017);
            z92Var.p(false);
            xu5Var.a.getClass();
            z92Var.W(-662974393);
            z92Var.p(false);
            bq5 bq5Var4 = bq5Var3;
            long j14 = jE;
            long j15 = jE2;
            j9 = j12;
            j10 = j13;
            b(ds3.W(lq3Var3, 12.0f), null, null, bq5Var4, j14, j15, j9, j10, ds3.e0(-1266389126, new vu5(xu5Var, (byte) 1), z92Var), z92Var, ((i3 << 3) & 7168) | 805306368);
            lq3Var2 = lq3Var3;
            bq5Var2 = bq5Var4;
            j6 = j14;
            j7 = j15;
            j8 = j11;
        } else {
            z92Var.Q();
            lq3Var2 = lq3Var;
            bq5Var2 = bq5Var;
            j6 = j;
            j7 = j2;
            j8 = j3;
            j9 = j4;
            j10 = j5;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.bv5
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(i | 1);
                    hv7.c(xu5Var, lq3Var2, bq5Var2, j6, j7, j8, j9, j10, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }
}
