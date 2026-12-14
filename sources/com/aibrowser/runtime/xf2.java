package com.aibrowser.runtime;

import android.content.Context;
import com.google.ai.edge.litertlm.R;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xf2 {
    public static final List a = qp2.W(new yf2("Brave Search", "B", "https://search.brave.com"), new yf2("DuckDuckGo", o94.m, "https://duckduckgo.com"), new yf2("Wikipedia", "W", "https://wikipedia.org"), new yf2("YouTube", "Y", "https://youtube.com"));
    public static final float b = 720.0f;

    public static final void a(final float f, z92 z92Var, final int i) {
        z92 z92Var2 = z92Var;
        z92Var2.X(1685481864);
        int i2 = i | (z92Var2.c(f) ? 4 : 2);
        if (z92Var2.N(i2 & 1, (i2 & 3) != 2)) {
            String strB = ao2.B(R.string.home_mark_description, z92Var2);
            lq3 lq3VarH = qt5.h(iq3.k, f);
            zn1 zn1Var = ws0.a;
            lq3 lq3VarM = y75.m(lq3VarH, new oe3(qp2.W(new ps0(((us0) z92Var2.j(zn1Var)).a), new ps0(((us0) z92Var2.j(zn1Var)).j)), 0L, 9187343241974906880L), ba5.a, 4);
            boolean zF = z92Var2.f(strB);
            Object objK = z92Var2.K();
            if (zF || objK == dx0.a) {
                objK = new h30(strB, (byte) 7);
                z92Var2.g0(objK);
            }
            AtomicInteger atomicInteger = jm5.a;
            lq3 lq3VarN0 = he.n0(lq3VarM.y0(new tq0((k82) objK)), "browser_mark");
            am3 am3VarC = g70.c(lr0.p, false);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarN0);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, am3VarC);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            mb6.b(ao2.B(R.string.home_mark_letters, z92Var2), null, ps0.c, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).e, z92Var, 384, 0, 131066);
            z92Var2 = z92Var;
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(i, f) { // from class: com.aibrowser.runtime.of2
                public final /* synthetic */ float k;

                {
                    this.k = f;
                }

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(1);
                    xf2.a(this.k, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void b(zf2 zf2Var, hf2 hf2Var, y5 y5Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-536479855);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(zf2Var) : z92Var.h(zf2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.f(hf2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? z92Var.f(y5Var) : z92Var.h(y5Var) ? 256 : 128;
        }
        boolean z = true;
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            x5 x5Var = y5Var.a;
            x5 x5Var2 = x5.k;
            float f = x5Var == x5Var2 ? 16.0f : 24.0f;
            boolean z2 = x5Var == x5Var2 || y5Var.b;
            float f2 = z2 ? 12.0f : 24.0f;
            zy1 zy1Var = qt5.c;
            ue4 ue4Var = new ue4(f, f2, f, f2);
            v30 v30Var = lr0.y;
            qw qwVar = z2 ? ds3.c : ds3.d;
            boolean zG = z92Var.g(z2) | ((i2 & 14) == 4 || ((i2 & 8) != 0 && z92Var.h(zf2Var))) | ((i2 & 112) == 32);
            if ((i2 & 896) != 256 && ((i2 & 512) == 0 || !z92Var.h(y5Var))) {
                z = false;
            }
            boolean z3 = zG | z;
            Object objK = z92Var.K();
            if (z3 || objK == dx0.a) {
                objK = new gi(z2, zf2Var, hf2Var, y5Var);
                z92Var.g0(objK);
            }
            qu2.b(zy1Var, null, ue4Var, qwVar, v30Var, null, false, null, (k82) objK, z92Var, 196614, 458);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa((byte) 12, i, zf2Var, hf2Var, y5Var);
        }
    }

    public static final void c(zf2 zf2Var, hf2 hf2Var, z92 z92Var, int i) {
        z92Var.X(-1716101945);
        int i2 = (z92Var.f(zf2Var) ? 4 : 2) | i | (z92Var.f(hf2Var) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            lq3 lq3VarY = ds3.Y(qt5.c, 48.0f, 0.0f, 2);
            la5 la5VarA = ka5.a(new pw(48.0f, new lw((byte) 0)), lr0.v, z92Var, 54);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarY);
            xw0.c.getClass();
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(i63.c0);
            } else {
                z92Var.j0();
            }
            qu2.M(wz7.p, z92Var, la5VarA);
            qu2.M(wz7.o, z92Var, zl4VarL);
            qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
            qu2.F(z92Var);
            qu2.M(wz7.n, z92Var, lq3VarD0);
            lq3 lq3VarC = qt5.c(ma5.a(1.0f), 1.0f);
            ue4 ue4VarK = ds3.k(1);
            v30 v30Var = lr0.y;
            wz7 wz7Var = ds3.d;
            Object objK = z92Var.K();
            wz7 wz7Var2 = dx0.a;
            if (objK == wz7Var2) {
                objK = new vm0((byte) 23);
                z92Var.g0(objK);
            }
            qu2.b(lq3VarC, null, ue4VarK, wz7Var, v30Var, null, false, null, (k82) objK, z92Var, 805527936, 458);
            lq3 lq3VarC2 = qt5.c(ma5.a(1.0f), 1.0f);
            ue4 ue4VarK2 = ds3.k(1);
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object objK2 = z92Var.K();
            if (z || objK2 == wz7Var2) {
                objK2 = new gl1(zf2Var, hf2Var, (byte) 4);
                z92Var.g0(objK2);
            }
            qu2.b(lq3VarC2, null, ue4VarK2, wz7Var, null, null, false, null, (k82) objK2, z92Var, 24960, 490);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new jf2(zf2Var, hf2Var, i, (byte) 0);
        }
    }

    public static final void d(final String str, final kg5 kg5Var, final hf2 hf2Var, final boolean z, z92 z92Var, final int i) {
        String str2;
        int i2;
        mv0 mv0VarE0;
        z92 z92Var2 = z92Var;
        z92Var2.X(-268776697);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (z92Var2.f(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var2.d(kg5Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var2.f(hf2Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var2.g(z) ? 2048 : 1024;
        }
        if (z92Var2.N(i2 & 1, (i2 & 1171) != 1170)) {
            k82 k82VarA = hf2Var.a();
            zy1 zy1Var = qt5.a;
            lq3 lq3VarN0 = he.n0(zy1Var, "home_address");
            if (z) {
                z92Var2.W(-1307119105);
                z92Var2.p(false);
                mv0VarE0 = null;
            } else {
                z92Var2.W(-1307072574);
                mv0VarE0 = ds3.e0(2084218924, new ik3(hf2Var, (byte) 22), z92Var2);
                z92Var2.p(false);
            }
            aa5 aa5Var = ba5.a;
            x03 x03Var = new x03(2, 119);
            boolean z2 = (i2 & 896) == 256;
            Object objK = z92Var2.K();
            if (z2 || objK == dx0.a) {
                objK = new rm1(hf2Var, (byte) 4);
                z92Var2.g0(objK);
            }
            ao2.d(str2, k82VarA, lq3VarN0, false, null, null, y75.o, y75.p, mv0VarE0, ds3.e0(1014236782, new pf2(kg5Var, (byte) 0), z92Var2), false, null, x03Var, new v03((k82) objK, null, null, 61), true, 0, 0, aa5Var, null, z92Var2, (i2 & 14) | 113246592, 12779904, 6057080);
            lq3 lq3VarY0 = ds3.Z(iq3.k, 0.0f, 12.0f, 0.0f, 0.0f, 13).y0(zy1Var);
            la5 la5VarA = ka5.a(new pw(10.0f, new lw((byte) 0)), lr0.u, z92Var2, 6);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarY0);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, la5VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            y75.b(hf2Var.b(), ma5.a(1.0f), false, null, null, null, null, y75.q, z92Var, 805306368);
            if (z) {
                z92Var.W(-1848874419);
                ym7.a(hf2Var.c(), null, false, null, null, y75.r, z92Var, 1572864, 62);
                z92Var2 = z92Var;
                ym7.a(hf2Var.g(), null, false, null, null, y75.s, z92Var2, 1572864, 62);
                ym7.a(hf2Var.f(), null, false, null, null, y75.t, z92Var2, 1572864, 62);
                z92Var2.p(false);
            } else {
                z92Var.W(-1848388091);
                y75.b(hf2Var.c(), ma5.a(1.0f), false, null, null, null, null, y75.u, z92Var, 805306368);
                z92Var2 = z92Var;
                z92Var2.p(false);
            }
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.rf2
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    xf2.d(str, kg5Var, hf2Var, z, (z92) obj, hw2.z(i | 1));
                    return nm6.a;
                }
            };
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void e(final zf2 zf2Var, hf2 hf2Var, final boolean z, z92 z92Var, final int i) {
        final hf2 hf2Var2;
        x30 x30Var;
        x30 x30Var2;
        z92 z92Var2 = z92Var;
        z92Var2.X(1593722062);
        int i2 = (z92Var2.f(zf2Var) ? 4 : 2) | i | (z92Var2.f(hf2Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= z92Var2.g(z) ? 256 : 128;
        }
        if (z92Var2.N(i2 & 1, (i2 & 147) != 146)) {
            lq3 lq3VarP = rl3.p(qt5.a);
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarP);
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
            d(zf2Var.a, zf2Var.c, hf2Var, z, z92Var2, (i2 << 3) & 8064);
            hf2Var2 = hf2Var;
            boolean z2 = zf2Var.e;
            iq3 iq3Var = iq3.k;
            if (z2) {
                z92Var2.W(-176188434);
                l(48, hf2Var2.e(), z92Var2, ds3.Z(iq3Var, 0.0f, 20.0f, 0.0f, 0.0f, 13));
                vp2.a(z92Var2, qt5.d(iq3Var, 16.0f));
                z92Var2.p(false);
            } else {
                z92Var2.W(-176050050);
                z92Var2.p(false);
            }
            boolean z3 = zf2Var.f && zf2Var.b;
            pt1 pt1VarD = jt1.d(null, 3);
            Map map = rt6.a;
            qx5 qx5VarR = b91.R(0.0f, 400.0f, new eo2(4294967297L), 1);
            w30 w30Var = lr0.w;
            if (w30Var.equals(lr0.u)) {
                x30Var = lr0.m;
            } else {
                x30Var = w30Var.equals(w30Var) ? lr0.s : lr0.p;
            }
            pt1 pt1VarA = pt1VarD.a(jt1.c(qx5VarR, x30Var, new fl(1, (byte) 7)));
            gw1 gw1VarE = jt1.e(null, 3);
            Map map2 = rt6.a;
            qx5 qx5VarR2 = b91.R(0.0f, 400.0f, new eo2(4294967297L), 1);
            w30 w30Var2 = lr0.w;
            if (w30Var2.equals(lr0.u)) {
                x30Var2 = lr0.m;
            } else {
                x30Var2 = w30Var2.equals(w30Var2) ? lr0.s : lr0.p;
            }
            qp2.d(z3, null, pt1VarA, gw1VarE.a(jt1.g(qx5VarR2, x30Var2, new fl(1, (byte) 8))), null, ds3.e0(388583068, new z50(hf2Var2, (byte) 12), z92Var2), z92Var, 1600518);
            if (zf2Var.g) {
                z92Var.W(-175711220);
                i(ds3.Z(iq3Var, 0.0f, 16.0f, 0.0f, 0.0f, 13), z92Var, 6);
                z92Var.p(false);
            } else {
                z92Var.W(-175632418);
                z92Var.p(false);
            }
            y75.l(hf2Var2.d(), ds3.Z(iq3Var, 0.0f, 8.0f, 0.0f, 0.0f, 13).y0(new dg2(lr0.z)), false, null, null, null, y75.l, z92Var, 805306368, 508);
            z92Var2 = z92Var;
            z92Var2.p(true);
        } else {
            hf2Var2 = hf2Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.mf2
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(i | 1);
                    xf2.e(zf2Var, hf2Var2, z, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void f(final boolean z, z92 z92Var, final int i) {
        int i2;
        zn1 zn1Var;
        jc6 jc6Var;
        z92 z92Var2 = z92Var;
        z92Var2.X(475106574);
        if ((i & 6) == 0) {
            i2 = i | (z92Var2.g(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (z92Var2.N(i2 & 1, (i2 & 3) != 2)) {
            a(z ? 48.0f : 72.0f, z92Var2, 0);
            float f = z ? 8.0f : 18.0f;
            iq3 iq3Var = iq3.k;
            vp2.a(z92Var2, qt5.d(iq3Var, f));
            String strB = ao2.B(R.string.home_title, z92Var2);
            Object objK = z92Var2.K();
            if (objK == dx0.a) {
                objK = new t4((byte) 26);
                z92Var2.g0(objK);
            }
            lq3 lq3VarA = jm5.a(iq3Var, false, (k82) objK);
            if (z) {
                z92Var2.W(1310894428);
                zn1Var = bl6.a;
                jc6Var = ((zk6) z92Var2.j(zn1Var)).e;
            } else {
                z92Var2.W(1310895866);
                zn1Var = bl6.a;
                jc6Var = ((zk6) z92Var2.j(zn1Var)).c;
            }
            z92Var2.p(false);
            jc6 jc6Var2 = jc6Var;
            zn1 zn1Var2 = ws0.a;
            zn1 zn1Var3 = zn1Var;
            mb6.b(strB, lq3VarA, ((us0) z92Var2.j(zn1Var2)).o, 0L, null, 0L, new b66(3), 0L, 0, false, 0, 0, jc6Var2, z92Var, 0, 0, 130040);
            z92Var2 = z92Var;
            if (z) {
                z92Var2.W(1983496340);
                z92Var2.p(false);
            } else {
                z92Var2.W(1983214581);
                mb6.b(ao2.B(R.string.home_tagline, z92Var2), ds3.Z(iq3Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), ((us0) z92Var2.j(zn1Var2)).s, 0L, null, 0L, new b66(3), 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var3)).j, z92Var, 48, 0, 130040);
                z92Var2 = z92Var;
                z92Var2.p(false);
            }
            vp2.a(z92Var2, qt5.d(iq3Var, z ? 10.0f : 24.0f));
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.lf2
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(i | 1);
                    xf2.f(z, (z92) obj, iZ);
                    return nm6.a;
                }
            };
        }
    }

    public static final void g(k82 k82Var, k82 k82Var2, z72 z72Var, cg2 cg2Var, z92 z92Var, int i) {
        cg2 cg2Var2;
        int i2;
        final cg2 cg2Var3;
        Object obj;
        k82Var.getClass();
        k82Var2.getClass();
        z72Var.getClass();
        z92Var.X(1713746646);
        int i3 = i | (z92Var.h(k82Var) ? 4 : 2) | (z92Var.h(k82Var2) ? 32 : 16) | (z92Var.h(z72Var) ? 256 : 128) | 1024;
        final byte b2 = 1;
        final byte b3 = 0;
        if (z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                ns6 ns6VarA = oh3.a(z92Var);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-7169);
                    cg2Var3 = (cg2) vp2.B(f35.a.b(cg2.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var), hq2.y(ns6VarA), z92Var);
                }
            } else {
                z92Var.Q();
                i2 = i3 & (-7169);
                cg2Var3 = cg2Var;
            }
            z92Var.q();
            Object obj2 = (Context) z92Var.j(ie.b);
            ku3 ku3VarY = qp2.y(cg2Var3.g, z92Var);
            boolean zH = z92Var.h(obj2);
            Object objK = z92Var.K();
            Object obj3 = dx0.a;
            if (zH || objK == obj3) {
                objK = new rm1(obj2, (byte) 3);
                z92Var.g0(objK);
            }
            k82 k82Var3 = (k82) objK;
            int i4 = i2 & 14;
            boolean z = ((i2 & 112) == 32) | (i4 == 4);
            Object objK2 = z92Var.K();
            if (z || objK2 == obj3) {
                objK2 = new nf2(k82Var, k82Var2, (byte) 0);
                z92Var.g0(objK2);
            }
            final k82 k82Var4 = (k82) objK2;
            boolean zF = z92Var.f(k82Var4) | z92Var.h(cg2Var3);
            Object objK3 = z92Var.K();
            if (zF || objK3 == obj3) {
                objK3 = new k82() { // from class: com.aibrowser.runtime.qf2
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj4) {
                        byte b4 = b3;
                        nm6 nm6Var = nm6.a;
                        cg2 cg2Var4 = cg2Var3;
                        k82 k82Var5 = k82Var4;
                        String str = (String) obj4;
                        switch (b4) {
                            case 0:
                                str.getClass();
                                k82Var5.A(cg2Var4.e(str));
                                break;
                            default:
                                str.getClass();
                                k82Var5.A(cg2Var4.e(str));
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK3);
            }
            z72 z72VarE = ha8.e((k82) objK3, k82Var3, z92Var, 0);
            boolean zF2 = z92Var.f(k82Var4) | z92Var.h(cg2Var3);
            Object objK4 = z92Var.K();
            if (zF2 || objK4 == obj3) {
                objK4 = new k82() { // from class: com.aibrowser.runtime.qf2
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj4) {
                        byte b4 = b2;
                        nm6 nm6Var = nm6.a;
                        cg2 cg2Var4 = cg2Var3;
                        k82 k82Var5 = k82Var4;
                        String str = (String) obj4;
                        switch (b4) {
                            case 0:
                                str.getClass();
                                k82Var5.A(cg2Var4.e(str));
                                break;
                            default:
                                str.getClass();
                                k82Var5.A(cg2Var4.e(str));
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var.g0(objK4);
            }
            z72 z72VarD = ha8.d((k82) objK4, k82Var3, z92Var);
            zf2 zf2Var = (zf2) ku3VarY.getValue();
            boolean zH2 = z92Var.h(cg2Var3);
            Object objK5 = z92Var.K();
            if (zH2 || objK5 == obj3) {
                obj = obj3;
                Object xVar = new x(1, cg2Var3, cg2.class, "updateAddress", "updateAddress(Ljava/lang/String;)V", 0, (byte) 1);
                z92Var.g0(xVar);
                objK5 = xVar;
            } else {
                obj = obj3;
            }
            k82 k82Var5 = (k82) ((zy2) objK5);
            boolean zF3 = z92Var.f(k82Var4) | z92Var.h(cg2Var3);
            Object objK6 = z92Var.K();
            if (zF3 || objK6 == obj) {
                objK6 = new vf2(k82Var4, cg2Var3);
                z92Var.g0(objK6);
            }
            z72 z72Var2 = (z72) objK6;
            boolean zH3 = z92Var.h(cg2Var3) | (i4 == 4);
            Object objK7 = z92Var.K();
            if (zH3 || objK7 == obj) {
                objK7 = new vf2(cg2Var3, k82Var);
                z92Var.g0(objK7);
            }
            z72 z72Var3 = (z72) objK7;
            boolean zH4 = z92Var.h(cg2Var3);
            Object objK8 = z92Var.K();
            if (zH4 || objK8 == obj) {
                objK8 = new n8(cg2Var3);
                z92Var.g0(objK8);
            }
            h(zf2Var, new hf2(k82Var5, z72Var2, z72VarE, z72VarD, z72Var3, k82Var, (z72) ((zy2) objK8), z72Var), z92Var, 0);
            cg2Var2 = cg2Var3;
        } else {
            z92Var.Q();
            cg2Var2 = cg2Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new rk1(k82Var, k82Var2, z72Var, cg2Var2, i, (byte) 4);
        }
    }

    public static final void h(zf2 zf2Var, hf2 hf2Var, z92 z92Var, int i) {
        zf2Var.getClass();
        z92Var.X(-1828364300);
        int i2 = (z92Var.f(zf2Var) ? 4 : 2) | i | (z92Var.f(hf2Var) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            us0 us0Var = (us0) z92Var.j(ws0.a);
            boolean zF = z92Var.f(us0Var);
            Object objK = z92Var.K();
            if (zF || objK == dx0.a) {
                long j = us0Var.c;
                long j2 = us0Var.n;
                Object oe3Var = new oe3(qp2.W(new ps0(ps0.b(0.42f, j)), new ps0(j2), new ps0(j2)), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L));
                z92Var.g0(oe3Var);
                objK = oe3Var;
            }
            qp2.a(y75.m(qt5.c, (ed0) objK, null, 6), ds3.e0(1472526862, new kf2(zf2Var, hf2Var, (byte) 1), z92Var), z92Var, 48);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new jf2(zf2Var, hf2Var, i, (byte) 1);
        }
    }

    public static final void i(lq3 lq3Var, z92 z92Var, int i) {
        z92Var.X(504285072);
        if (z92Var.N(i & 1, (i & 3) != 2)) {
            q26.a(lq3Var.y0(qt5.a), ((gq5) z92Var.j(hq5.a)).d, ps0.b(0.88f, ((us0) z92Var.j(ws0.a)).p), 0L, 2.0f, 0.0f, y75.w, z92Var, 12607488, 104);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new uf2(lq3Var, i, (byte) 0);
        }
    }

    public static final void j(z72 z72Var, z92 z92Var, int i) {
        z92 z92Var2;
        z92Var.X(1615280787);
        int i2 = (z92Var.h(z72Var) ? 4 : 2) | i;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            z92Var2 = z92Var;
            b91.e(he.n0(qt5.a, "privacy_notice"), null, t60.o(((us0) z92Var.j(ws0.a)).G, z92Var), null, ds3.e0(1477706593, new sf2(z72Var, (byte) 0), z92Var), z92Var2, 196614, 26);
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new tf2(z72Var, i, (byte) 0);
        }
    }

    public static final void k(hj2 hj2Var, String str, z92 z92Var, int i) {
        z92 z92Var2;
        z92Var.X(568490561);
        int i2 = (z92Var.f(hj2Var) ? 4 : 2) | i | (z92Var.f(str) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            z92Var2 = z92Var;
            vp8.a(ds3.e0(-1805742689, new o80(str, (byte) 6), z92Var), null, null, ds3.e0(-1794496349, new p80(hj2Var, (byte) 3), z92Var), null, null, z92Var2, 24582, 494);
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new wa0((byte) 26, i, hj2Var, str);
        }
    }

    public static final void l(int i, k82 k82Var, z92 z92Var, lq3 lq3Var) {
        boolean z;
        z92 z92Var2 = z92Var;
        z92Var2.X(1498618630);
        int i2 = i | (z92Var2.h(k82Var) ? 4 : 2);
        if (z92Var2.N(i2 & 1, (i2 & 19) != 18)) {
            zy1 zy1Var = qt5.a;
            lq3 lq3VarY0 = lq3Var.y0(zy1Var);
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarY0);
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
            mb6.b(ao2.B(R.string.home_quick_access, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(bl6.a)).h, z92Var, 0, 0, 131070);
            lq3 lq3VarZ = ds3.Z(zy1Var, 0.0f, 10.0f, 0.0f, 0.0f, 13);
            pw pwVar = new pw(10.0f, new lw((byte) 0));
            boolean z2 = (i2 & 14) == 4;
            Object objK = z92Var.K();
            if (z2 || objK == dx0.a) {
                z = true;
                objK = new eb2(k82Var, (byte) 1);
                z92Var.g0(objK);
            } else {
                z = true;
            }
            z92Var2 = z92Var;
            qu2.c(lq3VarZ, null, null, pwVar, null, null, false, null, (k82) objK, z92Var2, 24582, 494);
            z92Var2.p(z);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new wa0((byte) 25, i, k82Var, lq3Var);
        }
    }
}
