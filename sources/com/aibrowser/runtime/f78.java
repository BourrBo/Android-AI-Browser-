package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f78 {
    public static final void a(l34 l34Var, bb bbVar, mv0 mv0Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-1090171650);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(l34Var) : z92Var.h(l34Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(bbVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(mv0Var) ? 256 : 128;
        }
        boolean z = true;
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & 112) == 32;
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !z92Var.f(l34Var))) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objK = z92Var.K();
            if (z3 || objK == dx0.a) {
                objK = new ld2(bbVar, l34Var);
                z92Var.g0(objK);
            }
            uh.a((ld2) objK, null, new fq4(15, 0), mv0Var, z92Var, ((i2 << 3) & 7168) | 384, 2);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa((byte) 1, i, l34Var, bbVar, mv0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6  */
    public static final void b(final l34 l34Var, final boolean z, final i55 i55Var, final boolean z2, long j, final float f, final lq3 lq3Var, z92 z92Var, final int i, final int i2) {
        int i3;
        long j2;
        final long j3;
        final boolean z3;
        z92Var.X(-466280168);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? z92Var.f(l34Var) : z92Var.h(l34Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= z92Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= z92Var.d(i55Var.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= z92Var.g(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            j2 = j;
            i3 |= ((i2 & 16) == 0 && z92Var.e(j2)) ? 16384 : 8192;
        } else {
            j2 = j;
        }
        if ((1572864 & i) == 0) {
            i3 |= z92Var.f(lq3Var) ? 1048576 : 524288;
        }
        if (z92Var.N(i3 & 1, (533651 & i3) != 533650)) {
            z92Var.S();
            if ((i & 1) != 0 && !z92Var.x()) {
                z92Var.Q();
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
            } else if ((i2 & 16) != 0) {
                i3 &= -57345;
                j2 = 9205357640488583168L;
            }
            z92Var.q();
            i55 i55Var2 = i55.l;
            i55 i55Var3 = i55.k;
            if (z) {
                tm5 tm5Var = ll5.a;
                if ((i55Var != i55Var3 || z2) && !(i55Var == i55Var2 && z2)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            } else {
                tm5 tm5Var2 = ll5.a;
                if ((i55Var != i55Var3 || z2) && !(i55Var == i55Var2 && z2)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            u30 u30Var = z3 ? x60.b : x60.a;
            int i4 = i3 & 14;
            boolean zG = (i4 == 4 || ((i3 & 8) != 0 && z92Var.h(l34Var))) | ((i3 & 112) == 32) | z92Var.g(z3);
            Object objK = z92Var.K();
            if (zG || objK == dx0.a) {
                objK = new k82() { // from class: com.aibrowser.runtime.fi
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj) {
                        um5 um5Var = (um5) obj;
                        long jA = l34Var.a();
                        um5Var.a(ll5.a, new kl5(z ? kd2.l : kd2.m, jA, z3 ? jl5.k : jl5.m, (9223372034707292159L & jA) != 9205357640488583168L));
                        return nm6.a;
                    }
                };
                z92Var.g0(objK);
            }
            final lq3 lq3VarA = jm5.a(lq3Var, false, (k82) objK);
            final as6 as6Var = (as6) z92Var.j(ay0.t);
            long j4 = j2;
            final boolean z4 = z3;
            j3 = j4;
            a(l34Var, u30Var, ds3.e0(1365123137, new o82() { // from class: com.aibrowser.runtime.hi
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    z92 z92Var2 = (z92) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (z92Var2.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                        rx4 rx4VarA = ay0.t.a(as6Var);
                        final long j5 = j3;
                        final boolean z5 = z4;
                        final lq3 lq3Var2 = lq3VarA;
                        final l34 l34Var2 = l34Var;
                        b91.f(rx4VarA, ds3.e0(1260045569, new o82() { // from class: com.aibrowser.runtime.ji
                            @Override // com.aibrowser.runtime.o82
                            public final Object invoke(Object obj3, Object obj4) {
                                z92 z92Var3 = (z92) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                final byte b = 1;
                                final byte b2 = 0;
                                if (z92Var3.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    long j6 = j5;
                                    boolean z6 = z5;
                                    lq3 lq3Var3 = lq3Var2;
                                    final l34 l34Var3 = l34Var2;
                                    wz7 wz7Var = dx0.a;
                                    if (j6 != 9205357640488583168L) {
                                        z92Var3.W(3458246);
                                        ow owVar = z6 ? yk6.b : yk6.a;
                                        lq3 lq3VarG = qt5.g(lq3Var3, yk1.b(j6), yk1.a(j6), 0.0f, 0.0f, 12);
                                        la5 la5VarA = ka5.a(owVar, lr0.u, z92Var3, 0);
                                        int iHashCode = Long.hashCode(z92Var3.T);
                                        zl4 zl4VarL = z92Var3.l();
                                        lq3 lq3VarD0 = he.d0(z92Var3, lq3VarG);
                                        xw0.c.getClass();
                                        z92Var3.Z();
                                        if (z92Var3.S) {
                                            z92Var3.k(i63.c0);
                                        } else {
                                            z92Var3.j0();
                                        }
                                        qu2.M(wz7.p, z92Var3, la5VarA);
                                        qu2.M(wz7.o, z92Var3, zl4VarL);
                                        qu2.M(wz7.q, z92Var3, Integer.valueOf(iHashCode));
                                        qu2.F(z92Var3);
                                        qu2.M(wz7.n, z92Var3, lq3VarD0);
                                        boolean zH = z92Var3.h(l34Var3);
                                        Object objK2 = z92Var3.K();
                                        if (zH || objK2 == wz7Var) {
                                            objK2 = new z72() { // from class: com.aibrowser.runtime.ki
                                                @Override // com.aibrowser.runtime.z72
                                                public final Object a() {
                                                    byte b3 = b2;
                                                    l34 l34Var4 = l34Var3;
                                                    switch (b3) {
                                                        case 0:
                                                            return Boolean.valueOf((9223372034707292159L & l34Var4.a()) != 9205357640488583168L);
                                                        default:
                                                            return Boolean.valueOf((9223372034707292159L & l34Var4.a()) != 9205357640488583168L);
                                                    }
                                                }
                                            };
                                            z92Var3.g0(objK2);
                                        }
                                        f78.c(iq3.k, (z72) objK2, z6, z92Var3, 6);
                                        z92Var3.p(true);
                                        z92Var3.p(false);
                                    } else {
                                        z92Var3.W(4389176);
                                        boolean zH2 = z92Var3.h(l34Var3);
                                        Object objK3 = z92Var3.K();
                                        if (zH2 || objK3 == wz7Var) {
                                            objK3 = new z72() { // from class: com.aibrowser.runtime.ki
                                                @Override // com.aibrowser.runtime.z72
                                                public final Object a() {
                                                    byte b3 = b;
                                                    l34 l34Var4 = l34Var3;
                                                    switch (b3) {
                                                        case 0:
                                                            return Boolean.valueOf((9223372034707292159L & l34Var4.a()) != 9205357640488583168L);
                                                        default:
                                                            return Boolean.valueOf((9223372034707292159L & l34Var4.a()) != 9205357640488583168L);
                                                    }
                                                }
                                            };
                                            z92Var3.g0(objK3);
                                        }
                                        f78.c(lq3Var3, (z72) objK3, z6, z92Var3, 0);
                                        z92Var3.p(false);
                                    }
                                } else {
                                    z92Var3.Q();
                                }
                                return nm6.a;
                            }
                        }, z92Var2), z92Var2, 56);
                    } else {
                        z92Var2.Q();
                    }
                    return nm6.a;
                }
            }, z92Var), z92Var, i4 | 384);
        } else {
            z92Var.Q();
            j3 = j2;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            final long j5 = j3;
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.ii
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    f78.b(l34Var, z, i55Var, z2, j5, f, lq3Var, (z92) obj, hw2.z(i | 1), i2);
                    return nm6.a;
                }
            };
        }
    }

    public static final void c(final lq3 lq3Var, final z72 z72Var, final boolean z, z92 z92Var, final int i) {
        int i2;
        z92Var.X(2111672474);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(lq3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (z92Var.h(z72Var) ? 32 : 16) | (z92Var.g(z) ? 256 : 128);
        byte b = 0;
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            tm5 tm5Var = ll5.a;
            vp2.a(z92Var, he.s(qt5.i(lq3Var, 25.0f, 25.0f), new mi(b, z72Var, z)));
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.li
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(i | 1);
                    f78.c(lq3Var, z72Var, z, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final long d(long j, c15 c15Var) {
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float fIntBitsToFloat2 = c15Var.a;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i);
            fIntBitsToFloat2 = c15Var.c;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i);
            }
        }
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
        float fIntBitsToFloat5 = c15Var.b;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
            fIntBitsToFloat5 = c15Var.d;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i2);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public static final xf e(xi0 xi0Var, float f) {
        int iCeil = ((int) Math.ceil(f)) * 2;
        xf xfVarA = dk8.a;
        uc ucVar = dk8.b;
        rl0 rl0Var = dk8.c;
        if (xfVarA == null || ucVar == null) {
            xfVarA = zk8.a(iCeil, iCeil, 1);
            dk8.a = xfVarA;
            Canvas canvas = vc.a;
            ucVar = new uc();
            ucVar.a = new Canvas(y68.a(xfVarA));
            dk8.b = ucVar;
        } else {
            Bitmap bitmap = xfVarA.a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                xfVarA = zk8.a(iCeil, iCeil, 1);
                dk8.a = xfVarA;
                Canvas canvas2 = vc.a;
                ucVar = new uc();
                ucVar.a = new Canvas(y68.a(xfVarA));
                dk8.b = ucVar;
            }
        }
        xf xfVar = xfVarA;
        uc ucVar2 = ucVar;
        if (rl0Var == null) {
            rl0Var = new rl0();
            dk8.c = rl0Var;
        }
        rl0 rl0Var2 = rl0Var;
        ql0 ql0Var = rl0Var2.k;
        p53 layoutDirection = xi0Var.k.getLayoutDirection();
        Bitmap bitmap2 = xfVar.a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bitmap2.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap2.getHeight())) & 4294967295L);
        wc1 wc1Var = ql0Var.a;
        p53 p53Var = ql0Var.b;
        pl0 pl0Var = ql0Var.c;
        long j = ql0Var.d;
        ql0Var.a = xi0Var;
        ql0Var.b = layoutDirection;
        ql0Var.c = ucVar2;
        ql0Var.d = jFloatToRawIntBits;
        ucVar2.e();
        zm1.j(rl0Var2, ps0.b, 0L, rl0Var2.h(), 0.0f, 58);
        zm1.j(rl0Var2, rl3.d(4278190080L), 0L, (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32), 0.0f, 120);
        zm1.g0(rl0Var2, rl3.d(4278190080L), f, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), 120);
        ucVar2.p();
        ql0Var.a = wc1Var;
        ql0Var.b = p53Var;
        ql0Var.c = pl0Var;
        ql0Var.d = j;
        return xfVar;
    }
}
