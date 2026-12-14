package com.aibrowser.runtime;

import android.content.Context;
import android.text.format.Formatter;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jm7 {
    public static hj2 a;

    public static final void a(final ik1 ik1Var, final String str, final z72 z72Var, z92 z92Var, final int i) {
        s05 s05VarR;
        o82 o82Var;
        z92Var.X(2134722307);
        int i2 = i | (z92Var.h(ik1Var) ? 4 : 2) | (z92Var.f(str) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            ga0 ga0Var = (ga0) z92Var.j(ha0.a);
            if (ga0Var.a()) {
                Object objK = z92Var.K();
                Object obj = dx0.a;
                if (objK == obj) {
                    objK = ip2.A(null);
                    z92Var.g0(objK);
                }
                ku3 ku3Var = (ku3) objK;
                Object objK2 = z92Var.K();
                if (objK2 == obj) {
                    objK2 = ip2.A(null);
                    z92Var.g0(objK2);
                }
                ku3 ku3Var2 = (ku3) objK2;
                boolean zH = z92Var.h(ga0Var);
                Object objK3 = z92Var.K();
                if (zH || objK3 == obj) {
                    objK3 = new p6(ga0Var, ku3Var2, ku3Var, (byte) 14);
                    z92Var.g0(objK3);
                }
                rl3.f(ga0Var, (k82) objK3, z92Var);
                ea8.a(z72Var, ds3.e0(1497164857, new j8(z72Var, (byte) 4), z92Var), null, null, ds3.e0(-2035069930, new o80(str, (byte) 5), z92Var), ds3.e0(-349169995, new rk1(ga0Var, ik1Var, ku3Var2, ku3Var, (byte) 0), z92Var), z92Var, 221238, 12);
            } else {
                s05VarR = z92Var.r();
                if (s05VarR == null) {
                    return;
                }
                final byte b = 0;
                o82Var = new o82(ik1Var, str, z72Var, i, b) { // from class: com.aibrowser.runtime.qk1
                    public final /* synthetic */ byte k;
                    public final /* synthetic */ ik1 l;
                    public final /* synthetic */ String m;
                    public final /* synthetic */ z72 n;

                    {
                        this.k = b;
                    }

                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj2, Object obj3) {
                        byte b2 = this.k;
                        nm6 nm6Var = nm6.a;
                        z72 z72Var2 = this.n;
                        String str2 = this.m;
                        ik1 ik1Var2 = this.l;
                        z92 z92Var2 = (z92) obj2;
                        ((Integer) obj3).getClass();
                        switch (b2) {
                            case 0:
                                jm7.a(ik1Var2, str2, z72Var2, z92Var2, hw2.z(385));
                                break;
                            default:
                                jm7.a(ik1Var2, str2, z72Var2, z92Var2, hw2.z(385));
                                break;
                        }
                        return nm6Var;
                    }
                };
            }
            s05VarR.d = o82Var;
        }
        z92Var.Q();
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            final byte b2 = 1;
            o82Var = new o82(ik1Var, str, z72Var, i, b2) { // from class: com.aibrowser.runtime.qk1
                public final /* synthetic */ byte k;
                public final /* synthetic */ ik1 l;
                public final /* synthetic */ String m;
                public final /* synthetic */ z72 n;

                {
                    this.k = b2;
                }

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj2, Object obj3) {
                    byte b3 = this.k;
                    nm6 nm6Var = nm6.a;
                    z72 z72Var2 = this.n;
                    String str2 = this.m;
                    ik1 ik1Var2 = this.l;
                    z92 z92Var2 = (z92) obj2;
                    ((Integer) obj3).getClass();
                    switch (b3) {
                        case 0:
                            jm7.a(ik1Var2, str2, z72Var2, z92Var2, hw2.z(385));
                            break;
                        default:
                            jm7.a(ik1Var2, str2, z72Var2, z92Var2, hw2.z(385));
                            break;
                    }
                    return nm6Var;
                }
            };
            s05VarR.d = o82Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.aibrowser.runtime.z92] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v6, types: [com.aibrowser.runtime.z92] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, byte] */
    public static final void b(jk1 jk1Var, final k82 k82Var, final k82 k82Var2, z92 z92Var, int i) {
        ?? r13;
        int i2;
        final ?? r1;
        ?? r14;
        final jk1 jk1Var2 = jk1Var;
        z92 z92Var2 = z92Var;
        z92Var2.X(2094530784);
        int i3 = i | (z92Var2.h(jk1Var2) ? 4 : 2) | (z92Var2.h(k82Var) ? 32 : 16) | (z92Var2.h(k82Var2) ? 256 : 128);
        if (z92Var2.N(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) z92Var2.j(ie.b);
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
            jk1Var2 = jk1Var;
            String str = jk1Var2.c;
            long j = jk1Var2.g;
            lk1 lk1Var = jk1Var2.e;
            mb6.b(str, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, z92Var, 0, 24960, 241662);
            int iOrdinal = lk1Var.ordinal();
            if (iOrdinal == 0) {
                i2 = R.string.downloads_pending;
            } else if (iOrdinal == 1) {
                i2 = R.string.downloads_running;
            } else if (iOrdinal == 2) {
                i2 = R.string.downloads_paused;
            } else if (iOrdinal == 3) {
                i2 = R.string.downloads_successful;
            } else {
                if (iOrdinal != 4) {
                    bv1.p();
                    return;
                }
                i2 = R.string.downloads_failed;
            }
            String strB = ao2.B(i2, z92Var);
            zn1 zn1Var = bl6.a;
            mb6.b(strB, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).l, z92Var, 0, 0, 131070);
            z92 z92Var3 = z92Var;
            if (j > 0) {
                z92Var3.W(-315556965);
                String shortFileSize = Formatter.formatShortFileSize(context, jk1Var2.f);
                shortFileSize.getClass();
                String shortFileSize2 = Formatter.formatShortFileSize(context, j);
                shortFileSize2.getClass();
                mb6.b(ao2.C(R.string.downloads_size, new Object[]{shortFileSize, shortFileSize2}, z92Var3), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var3.j(zn1Var)).o, z92Var, 0, 0, 131070);
                z92 z92Var4 = z92Var;
                r1 = 0;
                z92Var4.p(false);
                r14 = z92Var4;
            } else {
                r1 = 0;
                z92Var3.W(-315175448);
                z92Var3.p(false);
                r14 = z92Var3;
            }
            r14.p(true);
            lk1 lk1Var2 = lk1.n;
            wz7 wz7Var = dx0.a;
            if (lk1Var == lk1Var2) {
                r14.W(340712556);
                int i4 = (r14.h(jk1Var2) ? 1 : 0) | ((i3 & 896) == 256 ? 1 : r1);
                Object objK = r14.K();
                Object obj = objK;
                if (i4 != 0 || objK == wz7Var) {
                    z72 z72Var = new z72() { // from class: com.aibrowser.runtime.pk1
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b = r1;
                            nm6 nm6Var = nm6.a;
                            jk1 jk1Var3 = jk1Var2;
                            k82 k82Var3 = k82Var2;
                            switch (b) {
                                case 0:
                                    k82Var3.A(jk1Var3);
                                    break;
                                default:
                                    k82Var3.A(Long.valueOf(jk1Var3.a));
                                    break;
                            }
                            return nm6Var;
                        }
                    };
                    r14.g0(z72Var);
                    obj = z72Var;
                }
                y75.l((z72) obj, null, false, null, null, null, jl7.c, r14, 805306368, 510);
                r14.p(r1);
            } else {
                r14.W(340822110);
                r14.p(r1);
            }
            int i5 = (r14.h(jk1Var2) ? 1 : 0) | ((i3 & 112) == 32 ? 1 : r1);
            Object objK2 = r14.K();
            Object obj2 = objK2;
            if (i5 != 0 || objK2 == wz7Var) {
                final byte b = 1;
                z72 z72Var2 = new z72() { // from class: com.aibrowser.runtime.pk1
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b2 = b;
                        nm6 nm6Var = nm6.a;
                        jk1 jk1Var3 = jk1Var2;
                        k82 k82Var3 = k82Var;
                        switch (b2) {
                            case 0:
                                k82Var3.A(jk1Var3);
                                break;
                            default:
                                k82Var3.A(Long.valueOf(jk1Var3.a));
                                break;
                        }
                        return nm6Var;
                    }
                };
                r14.g0(z72Var2);
                obj2 = z72Var2;
            }
            y75.l((z72) obj2, null, false, null, null, null, jl7.d, r14, 805306368, 510);
            r14.p(true);
            r13 = r14;
        } else {
            z92Var2.Q();
            r13 = z92Var2;
        }
        s05 s05VarR = r13.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 8, i, jk1Var2, k82Var, k82Var2);
        }
    }

    public static final void c(z72 z72Var, o82 o82Var, tk1 tk1Var, z92 z92Var, int i) {
        tk1 tk1Var2;
        int i2;
        tk1 tk1Var3;
        ku3 ku3Var;
        z72Var.getClass();
        o82Var.getClass();
        z92Var.X(-2001756484);
        int i3 = i | (z92Var.h(z72Var) ? 4 : 2) | (z92Var.h(o82Var) ? 32 : 16) | 128;
        if (z92Var.N(i3 & 1, (i3 & 147) != 146)) {
            z92Var.S();
            if ((i & 1) == 0 || z92Var.x()) {
                ns6 ns6VarA = oh3.a(z92Var);
                if (ns6VarA == null) {
                    lw.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-897);
                    tk1Var3 = (tk1) vp2.B(f35.a.b(tk1.class), ns6VarA, ds3.f0(hq2.z(ns6VarA), z92Var), hq2.y(ns6VarA), z92Var);
                }
            } else {
                z92Var.Q();
                i2 = i3 & (-897);
                tk1Var3 = tk1Var;
            }
            z92Var.q();
            g84 g84VarC = h84.c(z92Var);
            tb3 tb3VarA = vb3.a(tk1Var3.c, z92Var);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = ip2.A(null);
                z92Var.g0(objK);
            }
            ku3 ku3Var2 = (ku3) objK;
            boolean zH = z92Var.h(tk1Var3);
            Object objK2 = z92Var.K();
            if (zH || objK2 == wz7Var) {
                objK2 = new m8(1, tk1Var3, tk1.class, "remove", "remove(J)V", 0, (byte) 16);
                z92Var.g0(objK2);
            }
            k82 k82Var = (k82) ((zy2) objK2);
            boolean zH2 = z92Var.h(tk1Var3) | ((i2 & 112) == 32) | z92Var.h(g84VarC);
            Object objK3 = z92Var.K();
            if (zH2 || objK3 == wz7Var) {
                ku3Var = ku3Var2;
                wb0 wb0Var = new wb0(tk1Var3, o82Var, ku3Var, g84VarC, (byte) 6);
                z92Var.g0(wb0Var);
                objK3 = wb0Var;
            } else {
                ku3Var = ku3Var2;
            }
            d(tb3VarA, z72Var, k82Var, (k82) objK3, z92Var, (i2 << 3) & 112);
            gh4 gh4Var = (gh4) ku3Var.getValue();
            if (gh4Var == null) {
                z92Var.W(1294735883);
                z92Var.p(false);
            } else {
                z92Var.W(1294735884);
                ik1 ik1Var = (ik1) gh4Var.k;
                String str = (String) gh4Var.l;
                Object objK4 = z92Var.K();
                if (objK4 == wz7Var) {
                    objK4 = new b8(ku3Var, (byte) 18);
                    z92Var.g0(objK4);
                }
                a(ik1Var, str, (z72) objK4, z92Var, 384);
                z92Var.p(false);
            }
            tk1Var2 = tk1Var3;
        } else {
            z92Var.Q();
            tk1Var2 = tk1Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new g8((byte) 9, i, z72Var, o82Var, tk1Var2);
        }
    }

    public static final void d(tb3 tb3Var, z72 z72Var, k82 k82Var, k82 k82Var2, z92 z92Var, int i) {
        int i2;
        z92 z92Var2;
        tb3 tb3Var2 = tb3Var;
        z92Var.X(-671150448);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? z92Var.f(tb3Var2) : z92Var.h(tb3Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(z72Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.h(k82Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= z92Var.h(k82Var2) ? 2048 : 1024;
        }
        if (z92Var.N(i2 & 1, (i2 & 1171) != 1170)) {
            zy1 zy1Var = qt5.c;
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var, 0);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, zy1Var);
            xw0.c.getClass();
            z92Var.Z();
            boolean z = z92Var.S;
            xx0 xx0Var = i63.c0;
            if (z) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            tv0 tv0Var = wz7.p;
            qu2.M(tv0Var, z92Var, gt0VarA);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var3 = wz7.q;
            qu2.M(tv0Var3, z92Var, numValueOf);
            qu2.F(z92Var);
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var, lq3VarD0);
            zy1 zy1Var2 = qt5.a;
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var, 48);
            int iHashCode2 = Long.hashCode(z92Var.T);
            zl4 zl4VarL2 = z92Var.l();
            lq3 lq3VarD1 = he.d0(z92Var, zy1Var2);
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            qu2.M(tv0Var, z92Var, la5VarA);
            qu2.M(tv0Var2, z92Var, zl4VarL2);
            ps4.t(iHashCode2, z92Var, tv0Var3, z92Var);
            qu2.M(tv0Var4, z92Var, lq3VarD1);
            boolean z2 = true;
            y75.l(z72Var, null, false, null, null, null, jl7.b, z92Var, ((i2 >> 3) & 14) | 805306368, 510);
            mb6.b(ao2.B(R.string.downloads_title, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).f, z92Var, 0, 0, 131070);
            z92Var.p(true);
            if (tb3Var2.c().a instanceof kg3) {
                z92Var.W(-1195031623);
                ou4.a(ds3.W(new dg2(lr0.y), 32.0f), 0L, 0.0f, 0L, 0, 0.0f, z92Var, 0, 62);
                z92Var.p(false);
                z92Var2 = z92Var;
            } else {
                boolean z3 = tb3Var2.c().a instanceof jg3;
                wz7 wz7Var = dx0.a;
                if (z3) {
                    z92Var.W(-1195025743);
                    boolean zH = z92Var.h(tb3Var2);
                    Object objK = z92Var.K();
                    if (zH || objK == wz7Var) {
                        n8 n8Var = new n8(0, tb3Var, tb3.class, "retry", "retry()V", 0, (byte) 20);
                        tb3Var2 = tb3Var;
                        z92Var.g0(n8Var);
                        objK = n8Var;
                    }
                    e((z72) ((zy2) objK), z92Var, r2);
                    z92Var.p(false);
                    z92Var2 = z92Var;
                    z2 = true;
                } else if (tb3Var2.b() == 0) {
                    z92Var.W(-1195023732);
                    z2 = true;
                    mb6.b(ao2.B(R.string.downloads_empty, z92Var), ds3.W(iq3.k, 32.0f), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 48, 0, 262140);
                    z92Var2 = z92Var;
                    z92Var2.p(false);
                } else {
                    z92Var2 = z92Var;
                    z2 = true;
                    z92Var2.W(-1195020170);
                    boolean zH2 = z92Var2.h(tb3Var2) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
                    Object objK2 = z92Var2.K();
                    if (zH2 || objK2 == wz7Var) {
                        objK2 = new u50(tb3Var2, k82Var, k82Var2, (byte) 1);
                        z92Var2.g0(objK2);
                    }
                    qu2.b(zy1Var, null, null, null, null, null, false, null, (k82) objK2, z92Var2, 6, 510);
                    z92Var2.p(false);
                }
            }
            z92Var2.p(z2);
        } else {
            z92Var2 = z92Var;
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new v50(tb3Var2, z72Var, k82Var, k82Var2, i, (byte) 1);
        }
    }

    public static final void e(z72 z72Var, z92 z92Var, int i) {
        z92 z92Var2 = z92Var;
        z92Var2.X(-1947238925);
        int i2 = i | (z92Var2.h(z72Var) ? 4 : 2);
        if (z92Var2.N(i2 & 1, (i2 & 3) != 2)) {
            lq3 lq3VarW = ds3.W(qt5.a, 32.0f);
            gt0 gt0VarA = et0.a(ds3.c, lr0.y, z92Var2, 48);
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
            mb6.b(ao2.B(R.string.downloads_load_failed, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            z92Var2 = z92Var;
            y75.l(z72Var, null, false, null, null, null, jl7.e, z92Var2, (i2 & 14) | 805306368, 510);
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new j8(z72Var, i, (byte) 3);
        }
    }
}
