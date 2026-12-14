package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j36 {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final iv5 f;

    static {
        float f2 = pj6.X;
        a = f2;
        b = pj6.h0;
        c = pj6.e0;
        float f3 = pj6.b0;
        d = f3;
        e = (f3 - f2) / 2.0f;
        f = new iv5(0);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x009d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0141  */
    /* JADX WARN: Code duplicated, block: B:53:0x015b  */
    /* JADX WARN: Code duplicated, block: B:56:0x016a  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    public static final void a(final boolean z, final k82 k82Var, lq3 lq3Var, boolean z2, g36 g36Var, z92 z92Var, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        final lq3 lq3Var2;
        final g36 g36Var2;
        final boolean z5;
        s05 s05VarR;
        int i5;
        lq3 lq3VarU0;
        us0 us0Var;
        g36 g36Var3;
        long j;
        g36 g36Var4;
        int i6;
        boolean z6;
        g36 g36Var5;
        lq3 lq3Var3;
        Object objK;
        gt3 gt3Var;
        z92Var.X(-263339167);
        if ((i & 6) == 0) {
            i3 = (z92Var.g(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= z92Var.h(k82Var) ? 32 : 16;
        }
        int i7 = i3 | 3456;
        int i8 = i2 & 16;
        if (i8 == 0) {
            if ((i & 24576) == 0) {
                z3 = z2;
                i7 |= z92Var.g(z3) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i7 |= 65536;
            }
            i4 = i7 | 1572864;
            if ((599187 & i4) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z92Var.N(i4 & 1, z4)) {
                z92Var.S();
                i5 = i & 1;
                lq3VarU0 = iq3.k;
                if (i5 != 0 || z92Var.x()) {
                    boolean z7 = i8 == 0 ? z3 : true;
                    us0Var = (us0) z92Var.j(ws0.a);
                    g36Var3 = us0Var.j0;
                    j = us0Var.p;
                    if (g36Var3 == null) {
                        long jD = ws0.d(us0Var, pj6.W);
                        long jD2 = ws0.d(us0Var, pj6.Z);
                        long j2 = ps0.f;
                        long jD3 = ws0.d(us0Var, pj6.Y);
                        long jD4 = ws0.d(us0Var, pj6.g0);
                        long jD5 = ws0.d(us0Var, pj6.j0);
                        long jD6 = ws0.d(us0Var, pj6.f0);
                        long jD7 = ws0.d(us0Var, pj6.i0);
                        long jW = rl3.w(ps0.b(pj6.J, ws0.d(us0Var, pj6.I)), j);
                        long jD8 = ws0.d(us0Var, pj6.M);
                        float f2 = pj6.N;
                        g36Var4 = new g36(jD, jD2, j2, jD3, jD4, jD5, jD6, jD7, jW, rl3.w(ps0.b(f2, jD8), j), j2, rl3.w(ps0.b(pj6.L, ws0.d(us0Var, pj6.K)), j), rl3.w(ps0.b(pj6.P, ws0.d(us0Var, pj6.O)), j), rl3.w(ps0.b(f2, ws0.d(us0Var, pj6.S)), j), rl3.w(ps0.b(f2, ws0.d(us0Var, pj6.T)), j), rl3.w(ps0.b(pj6.R, ws0.d(us0Var, pj6.Q)), j));
                        us0Var.j0 = g36Var4;
                    } else {
                        g36Var4 = g36Var3;
                    }
                    i6 = i4 & (-458753);
                    z6 = z7;
                    g36Var5 = g36Var4;
                    lq3Var3 = lq3VarU0;
                } else {
                    z92Var.Q();
                    lq3Var3 = lq3Var;
                    z6 = z3;
                    i6 = i4 & (-458753);
                    g36Var5 = g36Var;
                }
                z92Var.q();
                z92Var.W(1768604058);
                objK = z92Var.K();
                if (objK == dx0.a) {
                    objK = new gt3();
                    z92Var.g0(objK);
                }
                gt3Var = (gt3) objK;
                z92Var.p(false);
                if (k82Var != null) {
                    fg2 fg2Var = po2.a;
                    lq3VarU0 = pj6.u0(z, gt3Var, z6, new l75(2), k82Var);
                }
                lq3 lq3VarO = qt5.o(lq3Var3.y0(lq3VarU0));
                float f3 = c;
                float f4 = d;
                int i9 = i6 << 3;
                b(lq3VarO.y0(new pt5(f3, f4, f3, f4, false)), z, z6, g36Var5, gt3Var, hq5.a(pj6.U, z92Var), z92Var, ((i6 >> 6) & 896) | (i9 & 112) | (i9 & 57344));
                z5 = z6;
                g36Var2 = g36Var5;
                lq3Var2 = lq3Var3;
            } else {
                z92Var.Q();
                lq3Var2 = lq3Var;
                g36Var2 = g36Var;
                z5 = z3;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.h36
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        j36.a(z, k82Var, lq3Var2, z5, g36Var2, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i7 = i3 | 28032;
        z3 = z2;
        if ((196608 & i) == 0) {
            i7 |= 65536;
        }
        i4 = i7 | 1572864;
        if ((599187 & i4) != 599186) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z92Var.N(i4 & 1, z4)) {
            z92Var.S();
            i5 = i & 1;
            lq3VarU0 = iq3.k;
            if (i5 != 0) {
                if (i8 == 0) {
                }
                us0Var = (us0) z92Var.j(ws0.a);
                g36Var3 = us0Var.j0;
                j = us0Var.p;
                if (g36Var3 == null) {
                    long jD9 = ws0.d(us0Var, pj6.W);
                    long jD10 = ws0.d(us0Var, pj6.Z);
                    long j3 = ps0.f;
                    long jD11 = ws0.d(us0Var, pj6.Y);
                    long jD12 = ws0.d(us0Var, pj6.g0);
                    long jD13 = ws0.d(us0Var, pj6.j0);
                    long jD14 = ws0.d(us0Var, pj6.f0);
                    long jD15 = ws0.d(us0Var, pj6.i0);
                    long jW2 = rl3.w(ps0.b(pj6.J, ws0.d(us0Var, pj6.I)), j);
                    long jD16 = ws0.d(us0Var, pj6.M);
                    float f5 = pj6.N;
                    g36Var4 = new g36(jD9, jD10, j3, jD11, jD12, jD13, jD14, jD15, jW2, rl3.w(ps0.b(f5, jD16), j), j3, rl3.w(ps0.b(pj6.L, ws0.d(us0Var, pj6.K)), j), rl3.w(ps0.b(pj6.P, ws0.d(us0Var, pj6.O)), j), rl3.w(ps0.b(f5, ws0.d(us0Var, pj6.S)), j), rl3.w(ps0.b(f5, ws0.d(us0Var, pj6.T)), j), rl3.w(ps0.b(pj6.R, ws0.d(us0Var, pj6.Q)), j));
                    us0Var.j0 = g36Var4;
                } else {
                    g36Var4 = g36Var3;
                }
                i6 = i4 & (-458753);
                z6 = z7;
                g36Var5 = g36Var4;
                lq3Var3 = lq3VarU0;
            } else {
                if (i8 == 0) {
                }
                us0Var = (us0) z92Var.j(ws0.a);
                g36Var3 = us0Var.j0;
                j = us0Var.p;
                if (g36Var3 == null) {
                    long jD17 = ws0.d(us0Var, pj6.W);
                    long jD18 = ws0.d(us0Var, pj6.Z);
                    long j4 = ps0.f;
                    long jD19 = ws0.d(us0Var, pj6.Y);
                    long jD110 = ws0.d(us0Var, pj6.g0);
                    long jD111 = ws0.d(us0Var, pj6.j0);
                    long jD112 = ws0.d(us0Var, pj6.f0);
                    long jD113 = ws0.d(us0Var, pj6.i0);
                    long jW3 = rl3.w(ps0.b(pj6.J, ws0.d(us0Var, pj6.I)), j);
                    long jD114 = ws0.d(us0Var, pj6.M);
                    float f6 = pj6.N;
                    g36Var4 = new g36(jD17, jD18, j4, jD19, jD110, jD111, jD112, jD113, jW3, rl3.w(ps0.b(f6, jD114), j), j4, rl3.w(ps0.b(pj6.L, ws0.d(us0Var, pj6.K)), j), rl3.w(ps0.b(pj6.P, ws0.d(us0Var, pj6.O)), j), rl3.w(ps0.b(f6, ws0.d(us0Var, pj6.S)), j), rl3.w(ps0.b(f6, ws0.d(us0Var, pj6.T)), j), rl3.w(ps0.b(pj6.R, ws0.d(us0Var, pj6.Q)), j));
                    us0Var.j0 = g36Var4;
                } else {
                    g36Var4 = g36Var3;
                }
                i6 = i4 & (-458753);
                z6 = z7;
                g36Var5 = g36Var4;
                lq3Var3 = lq3VarU0;
            }
            z92Var.q();
            z92Var.W(1768604058);
            objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new gt3();
                z92Var.g0(objK);
            }
            gt3Var = (gt3) objK;
            z92Var.p(false);
            if (k82Var != null) {
                fg2 fg2Var2 = po2.a;
                lq3VarU0 = pj6.u0(z, gt3Var, z6, new l75(2), k82Var);
            }
            lq3 lq3VarO2 = qt5.o(lq3Var3.y0(lq3VarU0));
            float f7 = c;
            float f8 = d;
            int i10 = i6 << 3;
            b(lq3VarO2.y0(new pt5(f7, f8, f7, f8, false)), z, z6, g36Var5, gt3Var, hq5.a(pj6.U, z92Var), z92Var, ((i6 >> 6) & 896) | (i10 & 112) | (i10 & 57344));
            z5 = z6;
            g36Var2 = g36Var5;
            lq3Var2 = lq3Var3;
        } else {
            z92Var.Q();
            lq3Var2 = lq3Var;
            g36Var2 = g36Var;
            z5 = z3;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.h36
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j36.a(z, k82Var, lq3Var2, z5, g36Var2, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(final lq3 lq3Var, final boolean z, final boolean z2, final g36 g36Var, final gt3 gt3Var, final bq5 bq5Var, z92 z92Var, final int i) {
        int i2;
        long j;
        long j2;
        long j3;
        long j4;
        z92Var.X(-670917213);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.f(g36Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.h(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= z92Var.f(gt3Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= z92Var.f(bq5Var) ? 1048576 : 524288;
        }
        if (z92Var.N(i2 & 1, (599187 & i2) != 599186)) {
            if (z2) {
                j = z ? g36Var.b : g36Var.f;
            } else {
                j = z ? g36Var.j : g36Var.n;
            }
            if (z2) {
                j2 = z ? g36Var.a : g36Var.e;
            } else {
                j2 = z ? g36Var.i : g36Var.m;
            }
            bq5 bq5VarA = hq5.a(pj6.d0, z92Var);
            float f2 = pj6.c0;
            if (z2) {
                j3 = j2;
                j4 = z ? g36Var.c : g36Var.g;
            } else {
                j3 = j2;
                j4 = z ? g36Var.k : g36Var.o;
            }
            lq3 lq3VarN = y75.n(lq3Var.y0(new m60(f2, new lw5(j4), bq5VarA)), j, bq5VarA);
            am3 am3VarC = g70.c(lr0.l, false);
            int iB = y75.B(z92Var);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarN);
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
            qu2.M(tv0Var, z92Var, am3VarC);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var, zl4VarL);
            tv0 tv0Var3 = wz7.q;
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                ps4.s(iB, z92Var, iB, tv0Var3);
            }
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var, lq3VarD0);
            lq3 lq3VarN2 = y75.n(lk2.a(es3.l.m(iq3.k, lr0.o).y0(new md6(gt3Var, z, vp2.A(qr3.l, z92Var))), gt3Var, i75.a(false, pj6.a0 / 2.0f, 4)), j3, bq5Var);
            am3 am3VarC2 = g70.c(lr0.p, false);
            int iB2 = y75.B(z92Var);
            zl4 zl4VarL2 = z92Var.l();
            lq3 lq3VarD1 = he.d0(z92Var, lq3VarN2);
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            qu2.M(tv0Var, z92Var, am3VarC2);
            qu2.M(tv0Var2, z92Var, zl4VarL2);
            if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB2))) {
                ps4.s(iB2, z92Var, iB2, tv0Var3);
            }
            qu2.M(tv0Var4, z92Var, lq3VarD1);
            z92Var.W(1236071411);
            z92Var.p(false);
            z92Var.p(true);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.i36
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j36.b(lq3Var, z, z2, g36Var, gt3Var, bq5Var, (z92) obj, hw2.z(i | 1));
                    return nm6.a;
                }
            };
        }
    }
}
