package com.aibrowser.runtime;

import android.graphics.Bitmap;
import com.google.ai.edge.litertlm.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lr7 {
    public static final void a(int i, z72 z72Var, z92 z92Var, String str) {
        byte b;
        z92 z92Var2 = z92Var;
        z92Var2.X(1902823062);
        int i2 = i | (z92Var.f(str) ? 4 : 2) | (z92Var2.h(z72Var) ? 32 : 16);
        if (z92Var2.N(i2 & 1, (i2 & 19) != 18)) {
            lq3 lq3VarW = ds3.W(qt5.c, 32.0f);
            gt0 gt0VarA = et0.a(ds3.d, lr0.y, z92Var2, 54);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarW);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, gt0VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            b = 1;
            mb6.b(ao2.B(R.string.pdf_open_failed, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).f, z92Var, 0, 0, 131070);
            mb6.b(str, ds3.Y(iq3.k, 0.0f, 12.0f, 1), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, (i2 & 14) | 48, 0, 262140);
            z92Var2 = z92Var;
            y75.l(z72Var, null, false, null, null, null, wl7.f, z92Var2, ((i2 >> 3) & 14) | 805306368, 510);
            z92Var2.p(true);
        } else {
            b = 1;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new kk3(str, z72Var, i, b);
        }
    }

    public static final void b(final int i, final Bitmap bitmap, final float f, final o82 o82Var, z92 z92Var, final int i2) {
        int i3;
        z92Var.X(-1404710248);
        if ((i2 & 6) == 0) {
            i3 = (z92Var.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= z92Var.h(bitmap) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= z92Var.c(f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= z92Var.h(o82Var) ? 2048 : 1024;
        }
        if (z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
            b91.c(qt5.a, null, ds3.e0(743023726, new p82() { // from class: com.aibrowser.runtime.cl4
                @Override // com.aibrowser.runtime.p82
                public final Object f(Object obj, Object obj2, Object obj3) {
                    m70 m70Var = (m70) obj;
                    z92 z92Var2 = (z92) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    m70Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= z92Var2.f(m70Var) ? 4 : 2;
                    }
                    if (z92Var2.N(iIntValue & 1, (iIntValue & 19) != 18)) {
                        int iB0 = ((wc1) z92Var2.j(ay0.h)).B0(m70Var.a());
                        final float fA = m70Var.a() * f;
                        final int i4 = i;
                        Integer numValueOf = Integer.valueOf(i4);
                        Integer numValueOf2 = Integer.valueOf(iB0);
                        o82 o82Var2 = o82Var;
                        boolean zF = z92Var2.f(o82Var2) | z92Var2.d(i4) | z92Var2.d(iB0);
                        Object objK = z92Var2.K();
                        if (zF || objK == dx0.a) {
                            objK = new gl4(o82Var2, i4, iB0, null);
                            z92Var2.g0(objK);
                        }
                        rl3.j(numValueOf, numValueOf2, (o82) objK, z92Var2);
                        lq3 lq3VarF = qt5.f(ds3.Y(iq3.k, 8.0f, 0.0f, 2).y0(qt5.a), 240.0f, 2);
                        aa5 aa5VarA = ba5.a(6.0f);
                        final Bitmap bitmap2 = bitmap;
                        b91.j(lq3VarF, aa5VarA, null, null, ds3.e0(2044129129, new p82() { // from class: com.aibrowser.runtime.el4
                            @Override // com.aibrowser.runtime.p82
                            public final Object f(Object obj4, Object obj5, Object obj6) {
                                tv0 tv0Var = wz7.n;
                                tv0 tv0Var2 = wz7.q;
                                tv0 tv0Var3 = wz7.o;
                                tv0 tv0Var4 = wz7.p;
                                z92 z92Var3 = (z92) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                ((ht0) obj4).getClass();
                                if (z92Var3.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                    Bitmap bitmap3 = bitmap2;
                                    xx0 xx0Var = i63.c0;
                                    if (bitmap3 == null) {
                                        z92Var3.W(-1690368387);
                                        lq3 lq3VarF2 = qt5.f(qt5.a, 360.0f, 2);
                                        am3 am3VarC = g70.c(lr0.p, false);
                                        int iHashCode = Long.hashCode(z92Var3.T);
                                        zl4 zl4VarL = z92Var3.l();
                                        lq3 lq3VarD0 = he.d0(z92Var3, lq3VarF2);
                                        xw0.c.getClass();
                                        z92Var3.Z();
                                        if (z92Var3.S) {
                                            z92Var3.k(xx0Var);
                                        } else {
                                            z92Var3.j0();
                                        }
                                        qu2.M(tv0Var4, z92Var3, am3VarC);
                                        qu2.M(tv0Var3, z92Var3, zl4VarL);
                                        qu2.M(tv0Var2, z92Var3, Integer.valueOf(iHashCode));
                                        qu2.F(z92Var3);
                                        qu2.M(tv0Var, z92Var3, lq3VarD0);
                                        ou4.a(null, 0L, 0.0f, 0L, 0, 0.0f, z92Var3, 0, 63);
                                        z92Var3.p(true);
                                        z92Var3.p(false);
                                    } else {
                                        z92Var3.W(-1690167259);
                                        lq3 lq3VarB = ys7.b(qt5.a, ys7.a(z92Var3), false);
                                        am3 am3VarC2 = g70.c(lr0.l, false);
                                        int iHashCode2 = Long.hashCode(z92Var3.T);
                                        zl4 zl4VarL2 = z92Var3.l();
                                        lq3 lq3VarD1 = he.d0(z92Var3, lq3VarB);
                                        xw0.c.getClass();
                                        z92Var3.Z();
                                        if (z92Var3.S) {
                                            z92Var3.k(xx0Var);
                                        } else {
                                            z92Var3.j0();
                                        }
                                        qu2.M(tv0Var4, z92Var3, am3VarC2);
                                        qu2.M(tv0Var3, z92Var3, zl4VarL2);
                                        qu2.M(tv0Var2, z92Var3, Integer.valueOf(iHashCode2));
                                        qu2.F(z92Var3);
                                        qu2.M(tv0Var, z92Var3, lq3VarD1);
                                        bl8.b(new xf(bitmap3), ao2.C(R.string.pdf_page_description, new Object[]{Integer.valueOf(i4 + 1)}, z92Var3), qt5.l(fA), z92Var3, 24576, 232);
                                        z92Var3.p(true);
                                        z92Var3.p(false);
                                    }
                                } else {
                                    z92Var3.Q();
                                }
                                return nm6.a;
                            }
                        }, z92Var2), z92Var2, 24582, 12);
                    } else {
                        z92Var2.Q();
                    }
                    return nm6.a;
                }
            }, z92Var), z92Var, 3078);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.dl4
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    lr7.b(i, bitmap, f, o82Var, (z92) obj, hw2.z(i2 | 1));
                    return nm6.a;
                }
            };
        }
    }

    public static final void c(String str, z72 z72Var, z72 z72Var2, pl4 pl4Var, z92 z92Var, int i) {
        pl4 pl4Var2;
        int i2;
        pl4 pl4Var3;
        str.getClass();
        z72Var.getClass();
        z72Var2.getClass();
        z92Var.X(-1825325147);
        int i3 = i | (z92Var.f(str) ? 4 : 2) | (z92Var.h(z72Var) ? 32 : 16) | (z92Var.h(z72Var2) ? 256 : 128) | 1024;
        if (z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                ns6 ns6VarA = oh3.a(z92Var);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-7169);
                    pl4Var3 = (pl4) vp2.B(f35.a.b(pl4.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var), hq2.y(ns6VarA), z92Var);
                }
            } else {
                z92Var.Q();
                i2 = i3 & (-7169);
                pl4Var3 = pl4Var;
            }
            z92Var.q();
            ku3 ku3VarY = qp2.y(pl4Var3.l, z92Var);
            boolean zH = ((i2 & 14) == 4) | z92Var.h(pl4Var3);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (zH || objK == wz7Var) {
                objK = new tu(pl4Var3, str, null, (byte) 12);
                z92Var.g0(objK);
            }
            rl3.i((o82) objK, z92Var, str);
            Boolean boolValueOf = Boolean.valueOf(((ml4) ku3VarY.getValue()).i);
            boolean zF = z92Var.f(ku3VarY) | ((i2 & 896) == 256) | z92Var.h(pl4Var3);
            Object objK2 = z92Var.K();
            if (zF || objK2 == wz7Var) {
                objK2 = new q6(z72Var2, pl4Var3, ku3VarY, (g11) null);
                z92Var.g0(objK2);
            }
            rl3.i((o82) objK2, z92Var, boolValueOf);
            ml4 ml4Var = (ml4) ku3VarY.getValue();
            boolean zH2 = z92Var.h(pl4Var3);
            Object objK3 = z92Var.K();
            if (zH2 || objK3 == wz7Var) {
                Object m8Var = new m8(1, pl4Var3, pl4.class, "updateSearchQuery", "updateSearchQuery(Ljava/lang/String;)V", 0, (byte) 28);
                z92Var.g0(m8Var);
                objK3 = m8Var;
            }
            k82 k82Var = (k82) ((zy2) objK3);
            boolean zH3 = z92Var.h(pl4Var3);
            Object objK4 = z92Var.K();
            if (zH3 || objK4 == wz7Var) {
                Object lf4Var = new lf4(0, pl4Var3, pl4.class, "search", "search()V", 0, (byte) 2);
                z92Var.g0(lf4Var);
                objK4 = lf4Var;
            }
            z72 z72Var3 = (z72) ((zy2) objK4);
            boolean zH4 = z92Var.h(pl4Var3);
            Object objK5 = z92Var.K();
            if (zH4 || objK5 == wz7Var) {
                Object uw1Var = new uw1(2, pl4Var3, pl4.class, "renderPage", "renderPage(II)V", 0, (byte) 4);
                z92Var.g0(uw1Var);
                objK5 = uw1Var;
            }
            o82 o82Var = (o82) ((zy2) objK5);
            boolean zH5 = z92Var.h(pl4Var3);
            Object objK6 = z92Var.K();
            if (zH5 || objK6 == wz7Var) {
                objK6 = new lf4(0, pl4Var3, pl4.class, "shareWithAi", "shareWithAi()V", 0, (byte) 3);
                z92Var.g0(objK6);
            }
            d(ml4Var, z72Var, k82Var, z72Var3, o82Var, (z72) ((zy2) objK6), z92Var, i2 & 112);
            pl4Var2 = pl4Var3;
        } else {
            z92Var.Q();
            pl4Var2 = pl4Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new rk1(str, z72Var, z72Var2, pl4Var2, i, (byte) 8);
        }
    }

    public static final void d(final ml4 ml4Var, final z72 z72Var, final k82 k82Var, final z72 z72Var2, final o82 o82Var, z72 z72Var3, z92 z92Var, int i) {
        int i2;
        Object obj;
        Object obj2;
        z92Var.X(-298964875);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(ml4Var) : z92Var.h(ml4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            obj = z72Var;
            i2 |= z92Var.h(obj) ? 32 : 16;
        } else {
            obj = z72Var;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(k82Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.h(z72Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= z92Var.h(o82Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            obj2 = z72Var3;
            i2 |= z92Var.h(obj2) ? 131072 : 65536;
        } else {
            obj2 = z72Var3;
        }
        if (z92Var.N(i2 & 1, (74899 & i2) != 74898)) {
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = new di4(1.0f);
                z92Var.g0(objK);
            }
            final di4 di4Var = (di4) objK;
            final nb3 nb3VarA = pb3.a(z92Var);
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = rl3.A(z92Var);
                z92Var.g0(objK2);
            }
            final d31 d31Var = (d31) objK2;
            hw2.b(null, ds3.e0(179232313, new rk1(ml4Var, obj, obj2, di4Var, (byte) 9), z92Var), null, null, null, 0, 0L, 0L, null, ds3.e0(-714542140, new p82() { // from class: com.aibrowser.runtime.fl4
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v18 */
                /* JADX WARN: Type inference failed for: r2v7 */
                /* JADX WARN: Type inference failed for: r2v8, types: [boolean, byte, int] */
                @Override // com.aibrowser.runtime.p82
                public final Object f(Object obj3, Object obj4, Object obj5) {
                    zy1 zy1Var;
                    tv0 tv0Var;
                    tv0 tv0Var2;
                    xx0 xx0Var;
                    nb3 nb3Var;
                    Object obj6;
                    ?? r2;
                    tv0 tv0Var3;
                    z92 z92Var2;
                    se4 se4Var = (se4) obj3;
                    z92 z92Var3 = (z92) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    se4Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= z92Var3.f(se4Var) ? 4 : 2;
                    }
                    if (z92Var3.N(iIntValue & 1, (iIntValue & 19) != 18)) {
                        zy1 zy1Var2 = qt5.c;
                        lq3 lq3VarV = ds3.V(zy1Var2, se4Var);
                        gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var3, 0);
                        int iHashCode = Long.hashCode(z92Var3.T);
                        zl4 zl4VarL = z92Var3.l();
                        lq3 lq3VarD0 = he.d0(z92Var3, lq3VarV);
                        xw0.c.getClass();
                        z92Var3.Z();
                        boolean z = z92Var3.S;
                        xx0 xx0Var2 = i63.c0;
                        if (z) {
                            z92Var3.k(xx0Var2);
                        } else {
                            z92Var3.j0();
                        }
                        tv0 tv0Var4 = wz7.p;
                        qu2.M(tv0Var4, z92Var3, gt0VarA);
                        tv0 tv0Var5 = wz7.o;
                        qu2.M(tv0Var5, z92Var3, zl4VarL);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        tv0 tv0Var6 = wz7.q;
                        qu2.M(tv0Var6, z92Var3, numValueOf);
                        qu2.F(z92Var3);
                        tv0 tv0Var7 = wz7.n;
                        qu2.M(tv0Var7, z92Var3, lq3VarD0);
                        ml4 ml4Var2 = ml4Var;
                        lr7.e(ml4Var2, k82Var, z72Var2, z92Var3, 0);
                        List list = ml4Var2.g;
                        String str = ml4Var2.j;
                        boolean zIsEmpty = list.isEmpty();
                        nb3 nb3Var2 = nb3VarA;
                        Object obj7 = dx0.a;
                        if (zIsEmpty) {
                            zy1Var = zy1Var2;
                            tv0Var = tv0Var7;
                            tv0Var2 = tv0Var6;
                            xx0Var = xx0Var2;
                            nb3Var = nb3Var2;
                            obj6 = obj7;
                            r2 = 0;
                            tv0Var3 = tv0Var4;
                            z92Var3.W(883150004);
                            z92Var3.p(false);
                        } else {
                            z92Var3.W(882682958);
                            lq3 lq3VarY = ds3.Y(qt5.a, 8.0f, 0.0f, 2);
                            boolean zH = z92Var3.h(ml4Var2);
                            d31 d31Var2 = d31Var;
                            boolean zH2 = zH | z92Var3.h(d31Var2) | z92Var3.f(nb3Var2);
                            Object objK3 = z92Var3.K();
                            if (zH2 || objK3 == obj7) {
                                objK3 = new p6(ml4Var2, d31Var2, nb3Var2, (byte) 25);
                                z92Var3.g0(objK3);
                            }
                            k82 k82Var2 = (k82) objK3;
                            nb3Var = nb3Var2;
                            obj6 = obj7;
                            zy1Var = zy1Var2;
                            tv0Var = tv0Var7;
                            tv0Var2 = tv0Var6;
                            tv0Var3 = tv0Var4;
                            xx0Var = xx0Var2;
                            qu2.c(lq3VarY, null, null, null, null, null, false, null, k82Var2, z92Var3, 6, 510);
                            r2 = 0;
                            z92Var3.p(false);
                        }
                        if (ml4Var2.a) {
                            z92Var3.W(305585266);
                            am3 am3VarC = g70.c(lr0.p, r2);
                            int iHashCode2 = Long.hashCode(z92Var3.T);
                            zl4 zl4VarL2 = z92Var3.l();
                            lq3 lq3VarD1 = he.d0(z92Var3, zy1Var);
                            z92Var3.Z();
                            if (z92Var3.S) {
                                z92Var3.k(xx0Var);
                            } else {
                                z92Var3.j0();
                            }
                            qu2.M(tv0Var3, z92Var3, am3VarC);
                            qu2.M(tv0Var5, z92Var3, zl4VarL2);
                            ps4.t(iHashCode2, z92Var3, tv0Var2, z92Var3);
                            qu2.M(tv0Var, z92Var3, lq3VarD1);
                            ou4.a(null, 0L, 0.0f, 0L, 0, 0.0f, z92Var3, 0, 63);
                            z92 z92Var4 = z92Var3;
                            z92Var4.p(true);
                            z92Var4.p(false);
                            z92Var2 = z92Var4;
                        } else if (str != null) {
                            z92Var3.W(305590930);
                            lr7.a(r2, z72Var, z92Var3, str);
                            z92Var3.p(r2);
                            z92Var2 = z92Var3;
                        } else {
                            z92Var3.W(883456935);
                            pw pwVar = new pw(12.0f, new lw(r2));
                            boolean zH3 = z92Var3.h(ml4Var2);
                            o82 o82Var2 = o82Var;
                            boolean zF = zH3 | z92Var3.f(o82Var2);
                            Object objK4 = z92Var3.K();
                            if (zF || objK4 == obj6) {
                                objK4 = new p6(ml4Var2, o82Var2, di4Var, (byte) 26);
                                z92Var3.g0(objK4);
                            }
                            qu2.b(zy1Var, nb3Var, null, pwVar, null, null, false, null, (k82) objK4, z92Var3, 24582, 492);
                            z92Var3.p(false);
                            z92Var2 = z92Var3;
                        }
                        z92Var2.p(true);
                    } else {
                        z92Var3.Q();
                    }
                    return nm6.a;
                }
            }, z92Var), z92Var, 805306416, 509);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new nb0(ml4Var, z72Var, k82Var, z72Var2, o82Var, z72Var3, i, (byte) 3);
        }
    }

    public static final void e(ml4 ml4Var, k82 k82Var, z72 z72Var, z92 z92Var, int i) {
        z92Var.X(88822450);
        int i2 = i | (z92Var.f(ml4Var) ? 4 : 2) | (z92Var.h(k82Var) ? 32 : 16) | (z92Var.h(z72Var) ? 256 : 128);
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            String str = ml4Var.e;
            lq3 lq3VarX = ds3.X(qt5.a, 12.0f, 8.0f);
            x03 x03Var = new x03(3, 119);
            boolean z = (i2 & 896) == 256;
            Object objK = z92Var.K();
            if (z || objK == dx0.a) {
                objK = new i8(z72Var, (byte) 6);
                z92Var.g0(objK);
            }
            ao2.d(str, k82Var, lq3VarX, false, null, wl7.d, null, null, ds3.e0(-1265308197, new ow3(ml4Var, z72Var, (byte) 4), z92Var), null, false, null, x03Var, new v03(null, (k82) objK, null, 47), true, 0, 0, null, null, z92Var, (i2 & 112) | 806879616, 12779520, 8158648);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 18, i, ml4Var, k82Var, z72Var);
        }
    }

    public static final int f(va5 va5Var) {
        va5Var.getClass();
        ab5 ab5VarD0 = va5Var.d0("SELECT changes()");
        try {
            ab5VarD0.Y();
            int i = (int) ab5VarD0.getLong(0);
            a98.a(ab5VarD0, null);
            return i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a98.a(ab5VarD0, th);
                throw th2;
            }
        }
    }
}
