package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lp0 {
    public static final ue4 a;
    public static final ue4 b;

    static {
        ds3.k(2);
        a = ds3.k(2);
        b = ds3.k(2);
    }

    public static final void a(final mv0 mv0Var, final jc6 jc6Var, final long j, final long j2, final long j3, final float f, final se4 se4Var, z92 z92Var, final int i) {
        z92Var.X(-2070754602);
        int i2 = i | (z92Var.h(mv0Var) ? 4 : 2) | (z92Var.f(jc6Var) ? 32 : 16) | (z92Var.e(j) ? 256 : 128) | (z92Var.h(null) ? 2048 : 1024) | (z92Var.h(null) ? 16384 : 8192) | (z92Var.h(null) ? 131072 : 65536) | (z92Var.e(j2) ? 1048576 : 524288) | (z92Var.e(j3) ? 8388608 : 4194304) | (z92Var.c(f) ? 67108864 : 33554432) | (z92Var.f(se4Var) ? 536870912 : 268435456);
        if (z92Var.N(i2 & 1, (306783379 & i2) != 306783378)) {
            b91.g(new rx4[]{e01.a.a(new ps0(j)), mb6.a.a(jc6Var)}, ds3.e0(-668234218, new hp0(f, se4Var, j2, mv0Var, j3), z92Var), z92Var, 56);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(jc6Var, j, j2, j3, f, se4Var, i) { // from class: com.aibrowser.runtime.fp0
                public final /* synthetic */ jc6 l;
                public final /* synthetic */ long m;
                public final /* synthetic */ long n;
                public final /* synthetic */ long o;
                public final /* synthetic */ float p;
                public final /* synthetic */ se4 q;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(1);
                    lp0.a(this.k, this.l, this.m, this.n, this.o, this.p, this.q, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(final lq3 lq3Var, final z72 z72Var, final boolean z, final mv0 mv0Var, final jc6 jc6Var, final long j, final bq5 bq5Var, final ap0 ap0Var, final bp0 bp0Var, final n60 n60Var, final float f, final se4 se4Var, z92 z92Var, final int i, final int i2) {
        int i3;
        int i4;
        float f2;
        se4 se4Var2;
        om omVarA;
        z92Var.X(892465622);
        if ((i & 6) == 0) {
            i3 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= z92Var.h(z72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= z92Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= z92Var.h(mv0Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= z92Var.f(jc6Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= z92Var.e(j) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= z92Var.h(null) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= z92Var.h(null) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= z92Var.f(bq5Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= z92Var.f(ap0Var) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (z92Var.f(bp0Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= z92Var.f(n60Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            f2 = f;
            i4 |= z92Var.c(f2) ? 256 : 128;
        } else {
            f2 = f;
        }
        if ((i2 & 3072) == 0) {
            se4Var2 = se4Var;
            i4 |= z92Var.f(se4Var2) ? 2048 : 1024;
        } else {
            se4Var2 = se4Var;
        }
        int i5 = i3;
        if ((i2 & 24576) == 0) {
            i4 |= z92Var.f(null) ? 16384 : 8192;
        }
        int i6 = i4;
        if (z92Var.N(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 9363) == 9362) ? false : true)) {
            z92Var.W(1596346437);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = new gt3();
                z92Var.g0(objK);
            }
            gt3 gt3Var = (gt3) objK;
            z92Var.p(false);
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = new vm0((byte) 3);
                z92Var.g0(objK2);
            }
            lq3 lq3VarA = jm5.a(lq3Var, false, (k82) objK2);
            long jA = ap0Var.a(z);
            if (bp0Var == null) {
                z92Var.W(1596621344);
                z92Var.p(false);
                omVarA = null;
            } else {
                z92Var.W(-1333969407);
                omVarA = bp0Var.a(z, gt3Var, z92Var, ((i5 >> 6) & 14) | ((i6 << 6) & 896));
                z92Var.p(false);
            }
            q26.b(z72Var, lq3VarA, z, bq5Var, jA, 0L, omVarA != null ? ((vk1) omVarA.l.getValue()).k : 0.0f, n60Var, gt3Var, ds3.e0(-70915349, new ip0(mv0Var, jc6Var, j, ap0Var, z, f2, se4Var2), z92Var), z92Var, ((i5 >> 15) & 7168) | ((i5 >> 3) & 14) | (i5 & 896) | ((i6 << 21) & 234881024), 96);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.dp0
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(i | 1);
                    int iZ2 = hw2.z(i2);
                    lp0.b(lq3Var, z72Var, z, mv0Var, jc6Var, j, bq5Var, ap0Var, bp0Var, n60Var, f, se4Var, (z92) obj, iZ, iZ2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void c(final mv0 mv0Var, final jc6 jc6Var, final long j, final long j2, final long j3, final float f, final se4 se4Var, z92 z92Var, final int i) {
        z92Var.X(1105630840);
        int i2 = i | (z92Var.h(mv0Var) ? 4 : 2) | (z92Var.f(jc6Var) ? 32 : 16) | (z92Var.e(j) ? 256 : 128) | (z92Var.h(null) ? 2048 : 1024) | (z92Var.h(null) ? 131072 : 65536) | (z92Var.e(j2) ? 1048576 : 524288) | (z92Var.e(j3) ? 8388608 : 4194304) | (z92Var.c(f) ? 67108864 : 33554432) | (z92Var.f(se4Var) ? 536870912 : 268435456);
        if (z92Var.N(i2 & 1, (306783379 & i2) != 306783378)) {
            b91.g(new rx4[]{e01.a.a(new ps0(j)), mb6.a.a(jc6Var)}, ds3.e0(-2130105544, new jp0(f, se4Var, j2, mv0Var, j3), z92Var), z92Var, 56);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(jc6Var, j, j2, j3, f, se4Var, i) { // from class: com.aibrowser.runtime.gp0
                public final /* synthetic */ jc6 l;
                public final /* synthetic */ long m;
                public final /* synthetic */ long n;
                public final /* synthetic */ long o;
                public final /* synthetic */ float p;
                public final /* synthetic */ se4 q;

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(24577);
                    lp0.c(this.k, this.l, this.m, this.n, this.o, this.p, this.q, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:77:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0178  */
    /* JADX WARN: Code duplicated, block: B:79:0x017b  */
    /* JADX WARN: Code duplicated, block: B:80:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0183  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final void d(final boolean z, final z72 z72Var, final mv0 mv0Var, lq3 lq3Var, boolean z2, bq5 bq5Var, gk5 gk5Var, hk5 hk5Var, n60 n60Var, z92 z92Var, final int i, final int i2) {
        int i3;
        z72 z72Var2;
        lq3 lq3Var2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        boolean z4;
        final bq5 bq5Var2;
        final hk5 hk5Var2;
        final n60 n60VarD;
        final lq3 lq3Var3;
        final boolean z5;
        final gk5 gk5Var2;
        s05 s05VarR;
        us0 us0Var;
        gk5 gk5Var3;
        long jE;
        long j;
        long jB;
        float f;
        lq3 lq3Var4;
        int i7;
        boolean z6;
        z92Var.X(-1385473344);
        if ((i & 6) == 0) {
            i3 = (z92Var.g(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            z72Var2 = z72Var;
            i3 |= z92Var.h(z72Var2) ? 32 : 16;
        } else {
            z72Var2 = z72Var;
        }
        if ((i & 384) == 0) {
            i3 |= z92Var.h(mv0Var) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                lq3Var2 = lq3Var;
                i3 |= z92Var.f(lq3Var2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    z3 = z2;
                    if (z92Var.g(z3)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = 1769472 | i3;
                if ((i & 12582912) == 0) {
                    i6 = 5963776 | i3;
                }
                if ((100663296 & i) == 0) {
                    i6 |= 33554432;
                }
                if ((805306368 & i) == 0) {
                    i6 |= 268435456;
                }
                if ((306783379 & i6) == 306783378) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z92Var.N(i6 & 1, z4)) {
                    z92Var.S();
                    if ((i & 1) != 0 || z92Var.x()) {
                        if (i8 != 0) {
                            lq3Var2 = iq3.k;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        bq5 bq5VarA = hq5.a(he.e, z92Var);
                        us0Var = (us0) z92Var.j(ws0.a);
                        gk5Var3 = us0Var.d0;
                        if (gk5Var3 == null) {
                            long j2 = ps0.f;
                            gk5Var3 = new gk5(j2, ws0.d(us0Var, he.s), ws0.d(us0Var, he.w), ws0.d(us0Var, he.A), j2, ps0.b(he.g, ws0.d(us0Var, he.f)), ps0.b(he.u, ws0.d(us0Var, he.t)), ps0.b(he.y, ws0.d(us0Var, he.x)), ws0.d(us0Var, he.m), ps0.b(he.j, ws0.d(us0Var, he.i)), ws0.d(us0Var, he.r), ws0.d(us0Var, he.v), ws0.d(us0Var, he.z));
                            us0Var.d0 = gk5Var3;
                        }
                        hk5 hk5Var3 = new hk5(he.n, he.h);
                        int i9 = i6 & (-2143289345);
                        jE = ws0.e(he.o, z92Var);
                        j = ps0.f;
                        jB = ps0.b(he.l, ws0.e(he.k, z92Var));
                        f = he.p;
                        if (z3) {
                            if (z) {
                                jB = j;
                            } else {
                                jB = jE;
                            }
                        } else if (z) {
                            jB = j;
                        }
                        if (z) {
                            f = 0.0f;
                        }
                        gk5 gk5Var4 = gk5Var3;
                        bq5Var2 = bq5VarA;
                        lq3Var4 = lq3Var2;
                        i7 = i9;
                        z6 = z3;
                        gk5Var2 = gk5Var4;
                        n60VarD = t60.d(f, jB);
                        hk5Var2 = hk5Var3;
                    } else {
                        z92Var.Q();
                        lq3 lq3Var5 = lq3Var2;
                        i7 = i6 & (-2143289345);
                        lq3Var4 = lq3Var5;
                        bq5Var2 = bq5Var;
                        hk5Var2 = hk5Var;
                        z6 = z3;
                        gk5Var2 = gk5Var;
                        n60VarD = n60Var;
                    }
                    z92Var.q();
                    int i10 = i7 << 3;
                    int i11 = (i7 & 14) | 12582912 | ((i7 >> 6) & 112) | (i10 & 896) | ((i7 >> 3) & 7168);
                    int i12 = i7 << 6;
                    e(z, lq3Var4, z72Var2, z6, mv0Var, bl6.a(he.q, z92Var), bq5Var2, gk5Var2, hk5Var2, n60VarD, 32.0f, a, z92Var, i11 | (57344 & i12) | (i10 & 3670016) | (i12 & 234881024), 224256);
                    lq3Var3 = lq3Var4;
                    z5 = z6;
                } else {
                    z92Var.Q();
                    bq5Var2 = bq5Var;
                    hk5Var2 = hk5Var;
                    n60VarD = n60Var;
                    lq3Var3 = lq3Var2;
                    z5 = z3;
                    gk5Var2 = gk5Var;
                }
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new o82() { // from class: com.aibrowser.runtime.cp0
                        @Override // com.aibrowser.runtime.o82
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            lp0.d(z, z72Var, mv0Var, lq3Var3, z5, bq5Var2, gk5Var2, hk5Var2, n60VarD, (z92) obj, hw2.z(i | 1), i2);
                            return nm6.a;
                        }
                    };
                }
            }
            i3 |= 24576;
            z3 = z2;
            i6 = 1769472 | i3;
            if ((i & 12582912) == 0) {
                i6 = 5963776 | i3;
            }
            if ((100663296 & i) == 0) {
                i6 |= 33554432;
            }
            if ((805306368 & i) == 0) {
                i6 |= 268435456;
            }
            if ((306783379 & i6) == 306783378) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z92Var.N(i6 & 1, z4)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        lq3Var2 = iq3.k;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    bq5 bq5VarA2 = hq5.a(he.e, z92Var);
                    us0Var = (us0) z92Var.j(ws0.a);
                    gk5Var3 = us0Var.d0;
                    if (gk5Var3 == null) {
                        long j3 = ps0.f;
                        gk5Var3 = new gk5(j3, ws0.d(us0Var, he.s), ws0.d(us0Var, he.w), ws0.d(us0Var, he.A), j3, ps0.b(he.g, ws0.d(us0Var, he.f)), ps0.b(he.u, ws0.d(us0Var, he.t)), ps0.b(he.y, ws0.d(us0Var, he.x)), ws0.d(us0Var, he.m), ps0.b(he.j, ws0.d(us0Var, he.i)), ws0.d(us0Var, he.r), ws0.d(us0Var, he.v), ws0.d(us0Var, he.z));
                        us0Var.d0 = gk5Var3;
                    }
                    hk5 hk5Var4 = new hk5(he.n, he.h);
                    int i13 = i6 & (-2143289345);
                    jE = ws0.e(he.o, z92Var);
                    j = ps0.f;
                    jB = ps0.b(he.l, ws0.e(he.k, z92Var));
                    f = he.p;
                    if (z3) {
                        if (z) {
                            jB = j;
                        } else {
                            jB = jE;
                        }
                    } else if (z) {
                        jB = j;
                    }
                    if (z) {
                        f = 0.0f;
                    }
                    gk5 gk5Var5 = gk5Var3;
                    bq5Var2 = bq5VarA2;
                    lq3Var4 = lq3Var2;
                    i7 = i13;
                    z6 = z3;
                    gk5Var2 = gk5Var5;
                    n60VarD = t60.d(f, jB);
                    hk5Var2 = hk5Var4;
                } else {
                    if (i8 != 0) {
                        lq3Var2 = iq3.k;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    bq5 bq5VarA3 = hq5.a(he.e, z92Var);
                    us0Var = (us0) z92Var.j(ws0.a);
                    gk5Var3 = us0Var.d0;
                    if (gk5Var3 == null) {
                        long j4 = ps0.f;
                        gk5Var3 = new gk5(j4, ws0.d(us0Var, he.s), ws0.d(us0Var, he.w), ws0.d(us0Var, he.A), j4, ps0.b(he.g, ws0.d(us0Var, he.f)), ps0.b(he.u, ws0.d(us0Var, he.t)), ps0.b(he.y, ws0.d(us0Var, he.x)), ws0.d(us0Var, he.m), ps0.b(he.j, ws0.d(us0Var, he.i)), ws0.d(us0Var, he.r), ws0.d(us0Var, he.v), ws0.d(us0Var, he.z));
                        us0Var.d0 = gk5Var3;
                    }
                    hk5 hk5Var5 = new hk5(he.n, he.h);
                    int i14 = i6 & (-2143289345);
                    jE = ws0.e(he.o, z92Var);
                    j = ps0.f;
                    jB = ps0.b(he.l, ws0.e(he.k, z92Var));
                    f = he.p;
                    if (z3) {
                        if (z) {
                            jB = j;
                        } else {
                            jB = jE;
                        }
                    } else if (z) {
                        jB = j;
                    }
                    if (z) {
                        f = 0.0f;
                    }
                    gk5 gk5Var6 = gk5Var3;
                    bq5Var2 = bq5VarA3;
                    lq3Var4 = lq3Var2;
                    i7 = i14;
                    z6 = z3;
                    gk5Var2 = gk5Var6;
                    n60VarD = t60.d(f, jB);
                    hk5Var2 = hk5Var5;
                }
                z92Var.q();
                int i15 = i7 << 3;
                int i16 = (i7 & 14) | 12582912 | ((i7 >> 6) & 112) | (i15 & 896) | ((i7 >> 3) & 7168);
                int i17 = i7 << 6;
                e(z, lq3Var4, z72Var2, z6, mv0Var, bl6.a(he.q, z92Var), bq5Var2, gk5Var2, hk5Var2, n60VarD, 32.0f, a, z92Var, i16 | (57344 & i17) | (i15 & 3670016) | (i17 & 234881024), 224256);
                lq3Var3 = lq3Var4;
                z5 = z6;
            } else {
                z92Var.Q();
                bq5Var2 = bq5Var;
                hk5Var2 = hk5Var;
                n60VarD = n60Var;
                lq3Var3 = lq3Var2;
                z5 = z3;
                gk5Var2 = gk5Var;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.cp0
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        lp0.d(z, z72Var, mv0Var, lq3Var3, z5, bq5Var2, gk5Var2, hk5Var2, n60VarD, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i3 |= 3072;
        lq3Var2 = lq3Var;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                z3 = z2;
                if (z92Var.g(z3)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = 1769472 | i3;
            if ((i & 12582912) == 0) {
                i6 = 5963776 | i3;
            }
            if ((100663296 & i) == 0) {
                i6 |= 33554432;
            }
            if ((805306368 & i) == 0) {
                i6 |= 268435456;
            }
            if ((306783379 & i6) == 306783378) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z92Var.N(i6 & 1, z4)) {
                z92Var.S();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        lq3Var2 = iq3.k;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    bq5 bq5VarA4 = hq5.a(he.e, z92Var);
                    us0Var = (us0) z92Var.j(ws0.a);
                    gk5Var3 = us0Var.d0;
                    if (gk5Var3 == null) {
                        long j5 = ps0.f;
                        gk5Var3 = new gk5(j5, ws0.d(us0Var, he.s), ws0.d(us0Var, he.w), ws0.d(us0Var, he.A), j5, ps0.b(he.g, ws0.d(us0Var, he.f)), ps0.b(he.u, ws0.d(us0Var, he.t)), ps0.b(he.y, ws0.d(us0Var, he.x)), ws0.d(us0Var, he.m), ps0.b(he.j, ws0.d(us0Var, he.i)), ws0.d(us0Var, he.r), ws0.d(us0Var, he.v), ws0.d(us0Var, he.z));
                        us0Var.d0 = gk5Var3;
                    }
                    hk5 hk5Var6 = new hk5(he.n, he.h);
                    int i18 = i6 & (-2143289345);
                    jE = ws0.e(he.o, z92Var);
                    j = ps0.f;
                    jB = ps0.b(he.l, ws0.e(he.k, z92Var));
                    f = he.p;
                    if (z3) {
                        if (z) {
                            jB = j;
                        } else {
                            jB = jE;
                        }
                    } else if (z) {
                        jB = j;
                    }
                    if (z) {
                        f = 0.0f;
                    }
                    gk5 gk5Var7 = gk5Var3;
                    bq5Var2 = bq5VarA4;
                    lq3Var4 = lq3Var2;
                    i7 = i18;
                    z6 = z3;
                    gk5Var2 = gk5Var7;
                    n60VarD = t60.d(f, jB);
                    hk5Var2 = hk5Var6;
                } else {
                    if (i8 != 0) {
                        lq3Var2 = iq3.k;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    bq5 bq5VarA5 = hq5.a(he.e, z92Var);
                    us0Var = (us0) z92Var.j(ws0.a);
                    gk5Var3 = us0Var.d0;
                    if (gk5Var3 == null) {
                        long j6 = ps0.f;
                        gk5Var3 = new gk5(j6, ws0.d(us0Var, he.s), ws0.d(us0Var, he.w), ws0.d(us0Var, he.A), j6, ps0.b(he.g, ws0.d(us0Var, he.f)), ps0.b(he.u, ws0.d(us0Var, he.t)), ps0.b(he.y, ws0.d(us0Var, he.x)), ws0.d(us0Var, he.m), ps0.b(he.j, ws0.d(us0Var, he.i)), ws0.d(us0Var, he.r), ws0.d(us0Var, he.v), ws0.d(us0Var, he.z));
                        us0Var.d0 = gk5Var3;
                    }
                    hk5 hk5Var7 = new hk5(he.n, he.h);
                    int i19 = i6 & (-2143289345);
                    jE = ws0.e(he.o, z92Var);
                    j = ps0.f;
                    jB = ps0.b(he.l, ws0.e(he.k, z92Var));
                    f = he.p;
                    if (z3) {
                        if (z) {
                            jB = j;
                        } else {
                            jB = jE;
                        }
                    } else if (z) {
                        jB = j;
                    }
                    if (z) {
                        f = 0.0f;
                    }
                    gk5 gk5Var8 = gk5Var3;
                    bq5Var2 = bq5VarA5;
                    lq3Var4 = lq3Var2;
                    i7 = i19;
                    z6 = z3;
                    gk5Var2 = gk5Var8;
                    n60VarD = t60.d(f, jB);
                    hk5Var2 = hk5Var7;
                }
                z92Var.q();
                int i110 = i7 << 3;
                int i111 = (i7 & 14) | 12582912 | ((i7 >> 6) & 112) | (i110 & 896) | ((i7 >> 3) & 7168);
                int i112 = i7 << 6;
                e(z, lq3Var4, z72Var2, z6, mv0Var, bl6.a(he.q, z92Var), bq5Var2, gk5Var2, hk5Var2, n60VarD, 32.0f, a, z92Var, i111 | (57344 & i112) | (i110 & 3670016) | (i112 & 234881024), 224256);
                lq3Var3 = lq3Var4;
                z5 = z6;
            } else {
                z92Var.Q();
                bq5Var2 = bq5Var;
                hk5Var2 = hk5Var;
                n60VarD = n60Var;
                lq3Var3 = lq3Var2;
                z5 = z3;
                gk5Var2 = gk5Var;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82() { // from class: com.aibrowser.runtime.cp0
                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        lp0.d(z, z72Var, mv0Var, lq3Var3, z5, bq5Var2, gk5Var2, hk5Var2, n60VarD, (z92) obj, hw2.z(i | 1), i2);
                        return nm6.a;
                    }
                };
            }
        }
        i3 |= 24576;
        z3 = z2;
        i6 = 1769472 | i3;
        if ((i & 12582912) == 0) {
            i6 = 5963776 | i3;
        }
        if ((100663296 & i) == 0) {
            i6 |= 33554432;
        }
        if ((805306368 & i) == 0) {
            i6 |= 268435456;
        }
        if ((306783379 & i6) == 306783378) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z92Var.N(i6 & 1, z4)) {
            z92Var.S();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    lq3Var2 = iq3.k;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                bq5 bq5VarA6 = hq5.a(he.e, z92Var);
                us0Var = (us0) z92Var.j(ws0.a);
                gk5Var3 = us0Var.d0;
                if (gk5Var3 == null) {
                    long j7 = ps0.f;
                    gk5Var3 = new gk5(j7, ws0.d(us0Var, he.s), ws0.d(us0Var, he.w), ws0.d(us0Var, he.A), j7, ps0.b(he.g, ws0.d(us0Var, he.f)), ps0.b(he.u, ws0.d(us0Var, he.t)), ps0.b(he.y, ws0.d(us0Var, he.x)), ws0.d(us0Var, he.m), ps0.b(he.j, ws0.d(us0Var, he.i)), ws0.d(us0Var, he.r), ws0.d(us0Var, he.v), ws0.d(us0Var, he.z));
                    us0Var.d0 = gk5Var3;
                }
                hk5 hk5Var8 = new hk5(he.n, he.h);
                int i113 = i6 & (-2143289345);
                jE = ws0.e(he.o, z92Var);
                j = ps0.f;
                jB = ps0.b(he.l, ws0.e(he.k, z92Var));
                f = he.p;
                if (z3) {
                    if (z) {
                        jB = j;
                    } else {
                        jB = jE;
                    }
                } else if (z) {
                    jB = j;
                }
                if (z) {
                    f = 0.0f;
                }
                gk5 gk5Var9 = gk5Var3;
                bq5Var2 = bq5VarA6;
                lq3Var4 = lq3Var2;
                i7 = i113;
                z6 = z3;
                gk5Var2 = gk5Var9;
                n60VarD = t60.d(f, jB);
                hk5Var2 = hk5Var8;
            } else {
                if (i8 != 0) {
                    lq3Var2 = iq3.k;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                bq5 bq5VarA7 = hq5.a(he.e, z92Var);
                us0Var = (us0) z92Var.j(ws0.a);
                gk5Var3 = us0Var.d0;
                if (gk5Var3 == null) {
                    long j8 = ps0.f;
                    gk5Var3 = new gk5(j8, ws0.d(us0Var, he.s), ws0.d(us0Var, he.w), ws0.d(us0Var, he.A), j8, ps0.b(he.g, ws0.d(us0Var, he.f)), ps0.b(he.u, ws0.d(us0Var, he.t)), ps0.b(he.y, ws0.d(us0Var, he.x)), ws0.d(us0Var, he.m), ps0.b(he.j, ws0.d(us0Var, he.i)), ws0.d(us0Var, he.r), ws0.d(us0Var, he.v), ws0.d(us0Var, he.z));
                    us0Var.d0 = gk5Var3;
                }
                hk5 hk5Var9 = new hk5(he.n, he.h);
                int i114 = i6 & (-2143289345);
                jE = ws0.e(he.o, z92Var);
                j = ps0.f;
                jB = ps0.b(he.l, ws0.e(he.k, z92Var));
                f = he.p;
                if (z3) {
                    if (z) {
                        jB = j;
                    } else {
                        jB = jE;
                    }
                } else if (z) {
                    jB = j;
                }
                if (z) {
                    f = 0.0f;
                }
                gk5 gk5Var10 = gk5Var3;
                bq5Var2 = bq5VarA7;
                lq3Var4 = lq3Var2;
                i7 = i114;
                z6 = z3;
                gk5Var2 = gk5Var10;
                n60VarD = t60.d(f, jB);
                hk5Var2 = hk5Var9;
            }
            z92Var.q();
            int i115 = i7 << 3;
            int i116 = (i7 & 14) | 12582912 | ((i7 >> 6) & 112) | (i115 & 896) | ((i7 >> 3) & 7168);
            int i117 = i7 << 6;
            e(z, lq3Var4, z72Var2, z6, mv0Var, bl6.a(he.q, z92Var), bq5Var2, gk5Var2, hk5Var2, n60VarD, 32.0f, a, z92Var, i116 | (57344 & i117) | (i115 & 3670016) | (i117 & 234881024), 224256);
            lq3Var3 = lq3Var4;
            z5 = z6;
        } else {
            z92Var.Q();
            bq5Var2 = bq5Var;
            hk5Var2 = hk5Var;
            n60VarD = n60Var;
            lq3Var3 = lq3Var2;
            z5 = z3;
            gk5Var2 = gk5Var;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.cp0
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    lp0.d(z, z72Var, mv0Var, lq3Var3, z5, bq5Var2, gk5Var2, hk5Var2, n60VarD, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:158:0x022a  */
    public static final void e(final boolean z, final lq3 lq3Var, final z72 z72Var, final boolean z2, final mv0 mv0Var, final jc6 jc6Var, final bq5 bq5Var, final gk5 gk5Var, final hk5 hk5Var, final n60 n60Var, final float f, final se4 se4Var, z92 z92Var, final int i, final int i2) {
        int i3;
        int i4;
        long j;
        float f2;
        al alVar;
        Object obj;
        boolean z3;
        om omVar;
        z92Var.X(1786844928);
        if ((i & 6) == 0) {
            i3 = (z92Var.g(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= z92Var.f(lq3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= z92Var.h(z72Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= z92Var.g(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= z92Var.h(mv0Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= z92Var.f(jc6Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= z92Var.h(null) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= z92Var.h(null) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= z92Var.h(null) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= z92Var.f(bq5Var) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (z92Var.f(gk5Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= z92Var.f(hk5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= z92Var.f(n60Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= z92Var.c(f) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= z92Var.f(se4Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= z92Var.f(null) ? 131072 : 65536;
        }
        int i5 = i3;
        if (z92Var.N(i5 & 1, ((306783379 & i3) == 306783378 && (i4 & 74899) == 74898) ? false : true)) {
            z92Var.W(73215547);
            Object objK = z92Var.K();
            Object obj2 = dx0.a;
            if (objK == obj2) {
                objK = new gt3();
                z92Var.g0(objK);
            }
            gt3 gt3Var = (gt3) objK;
            z92Var.p(false);
            Object objK2 = z92Var.K();
            if (objK2 == obj2) {
                objK2 = new t4((byte) 15);
                z92Var.g0(objK2);
            }
            lq3 lq3VarA = jm5.a(lq3Var, false, (k82) objK2);
            if (z2) {
                j = !z ? gk5Var.a : gk5Var.i;
            } else {
                j = z ? gk5Var.j : gk5Var.e;
            }
            if (hk5Var == null) {
                z92Var.W(73531126);
                z92Var.p(false);
                gt3Var = gt3Var;
                obj = obj2;
                j = j;
                omVar = null;
            } else {
                z92Var.W(-828912021);
                int i6 = ((i4 << 3) & 896) | ((i5 >> 9) & 14);
                Object objK3 = z92Var.K();
                if (objK3 == obj2) {
                    objK3 = new cw5();
                    z92Var.g0(objK3);
                }
                cw5 cw5Var = (cw5) objK3;
                Object objK4 = z92Var.K();
                if (objK4 == obj2) {
                    objK4 = ip2.A(null);
                    z92Var.g0(objK4);
                }
                ku3 ku3Var = (ku3) objK4;
                boolean zF = z92Var.f(gt3Var);
                Object objK5 = z92Var.K();
                if (zF || objK5 == obj2) {
                    objK5 = new bf0(gt3Var, cw5Var, null, (byte) 1);
                    z92Var.g0(objK5);
                }
                rl3.i((o82) objK5, z92Var, gt3Var);
                mo2 mo2Var = (mo2) is0.O0(cw5Var);
                if (!z2 || (mo2Var instanceof at4)) {
                    f2 = 0.0f;
                } else if (mo2Var instanceof rg2) {
                    f2 = hk5Var.a;
                } else if (!(mo2Var instanceof c32) && (mo2Var instanceof lm1)) {
                    f2 = hk5Var.b;
                } else {
                    f2 = 0.0f;
                }
                Object objK6 = z92Var.K();
                if (objK6 == obj2) {
                    objK6 = new al(new vk1(f2), t60.O, null, 12);
                    z92Var.g0(objK6);
                }
                al alVar2 = (al) objK6;
                vk1 vk1Var = new vk1(f2);
                boolean zH = z92Var.h(alVar2) | z92Var.c(f2) | ((((i6 & 14) ^ 6) > 4 && z92Var.g(z2)) || (i6 & 6) == 4) | z92Var.h(mo2Var);
                Object objK7 = z92Var.K();
                if (zH || objK7 == obj2) {
                    alVar = alVar2;
                    obj = obj2;
                    z3 = false;
                    Object cf0Var = new cf0(alVar, f2, z2, mo2Var, ku3Var, (g11) null);
                    z92Var.g0(cf0Var);
                    objK7 = cf0Var;
                } else {
                    obj = obj2;
                    alVar = alVar2;
                    z3 = false;
                }
                rl3.i((o82) objK7, z92Var, vk1Var);
                omVar = alVar.c;
                z92Var.p(z3);
            }
            float f3 = omVar != null ? ((vk1) omVar.l.getValue()).k : 0.0f;
            Object obj3 = obj;
            mv0 mv0VarE0 = ds3.e0(-990050154, new kp0(gk5Var, z2, z, mv0Var, jc6Var, f, se4Var), z92Var);
            zn1 zn1Var = q26.a;
            long jB = ws0.b(j, z92Var);
            if (gt3Var == null) {
                z92Var.W(1528143336);
                Object objK8 = z92Var.K();
                if (objK8 == obj3) {
                    objK8 = new gt3();
                    z92Var.g0(objK8);
                }
                z92Var.p(false);
                gt3Var = (gt3) objK8;
            } else {
                z92Var.W(-227800369);
                z92Var.p(false);
            }
            ox4 ox4Var = q26.a;
            float f4 = ((vk1) z92Var.j(ox4Var)).k + 0.0f;
            b91.g(new rx4[]{e01.a.a(new ps0(jB)), ox4Var.a(new vk1(f4))}, ds3.e0(1508735219, new p26(lq3VarA, bq5Var, j, f4, n60Var, z, gt3Var, z2, z72Var, f3, mv0VarE0), z92Var), z92Var, 56);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ep0
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iZ = hw2.z(i | 1);
                    int iZ2 = hw2.z(i2);
                    lp0.e(z, lq3Var, z72Var, z2, mv0Var, jc6Var, bq5Var, gk5Var, hk5Var, n60Var, f, se4Var, (z92) obj4, iZ, iZ2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void f(z72 z72Var, mv0 mv0Var, lq3 lq3Var, boolean z, bq5 bq5Var, ap0 ap0Var, bp0 bp0Var, n60 n60Var, z92 z92Var, int i) {
        lq3 lq3Var2;
        boolean z2;
        bq5 bq5Var2;
        ap0 ap0Var2;
        bp0 bp0Var2;
        n60 n60Var2;
        int i2;
        lq3 lq3Var3;
        ap0 ap0Var3;
        bp0 bp0Var3;
        n60 n60Var3;
        bq5 bq5Var3;
        boolean z3;
        z92Var.X(-252243183);
        int i3 = i | (z92Var.h(z72Var) ? 4 : 2) | 843672960;
        if (z92Var.N(i3 & 1, (306783379 & i3) != 306783378)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                bq5 bq5VarC = u48.c(z92Var);
                ap0 ap0VarE = u48.e(z92Var);
                bp0 bp0VarF = u48.f();
                n60 n60VarD = u48.d(z92Var);
                i2 = i3 & (-268369921);
                lq3Var3 = iq3.k;
                ap0Var3 = ap0VarE;
                bp0Var3 = bp0VarF;
                n60Var3 = n60VarD;
                bq5Var3 = bq5VarC;
                z3 = true;
            } else {
                z92Var.Q();
                z3 = z;
                bq5Var3 = bq5Var;
                ap0Var3 = ap0Var;
                bp0Var3 = bp0Var;
                n60Var3 = n60Var;
                i2 = i3 & (-268369921);
                lq3Var3 = lq3Var;
            }
            z92Var.q();
            b(lq3Var3, z72Var, z3, mv0Var, bl6.a(au7.b(), z92Var), ap0Var3.b(z3), bq5Var3, ap0Var3, bp0Var3, n60Var3, u48.a(), b, z92Var, ((i2 << 3) & 112) | 14159238, 28032);
            lq3Var2 = lq3Var3;
            z2 = z3;
            bq5Var2 = bq5Var3;
            ap0Var2 = ap0Var3;
            bp0Var2 = bp0Var3;
            n60Var2 = n60Var3;
        } else {
            z92Var.Q();
            lq3Var2 = lq3Var;
            z2 = z;
            bq5Var2 = bq5Var;
            ap0Var2 = ap0Var;
            bp0Var2 = bp0Var;
            n60Var2 = n60Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new dt(z72Var, mv0Var, lq3Var2, z2, bq5Var2, ap0Var2, bp0Var2, n60Var2, i);
        }
    }

    public static final o82 g(z92 z92Var) {
        z92Var.W(1575618259);
        z92Var.p(false);
        return null;
    }

    public static final mv0 h(z92 z92Var) {
        z92Var.W(-1218863531);
        z92Var.p(false);
        return null;
    }
}
