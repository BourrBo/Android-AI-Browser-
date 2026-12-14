package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;
import java.time.Instant;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d8 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ d8(String str, k82 k82Var, z72 z72Var) {
        this.k = (byte) 7;
        this.n = str;
        this.l = k82Var;
        this.m = z72Var;
    }

    private final Object d(Object obj, Object obj2, Object obj3) {
        z72 z72Var = (z72) this.l;
        ml4 ml4Var = (ml4) this.m;
        di4 di4Var = (di4) this.n;
        z92 z92Var = (z92) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ma5) obj).getClass();
        byte b = 0;
        if (z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
            ym7.a(z72Var, null, (ml4Var.a || ml4Var.h) ? false : true, null, null, ds3.e0(219587272, new al4(ml4Var, b), z92Var), z92Var, 1572864, 58);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (objK == wz7Var) {
                objK = new bl4(di4Var, (byte) 0);
                z92Var.g0(objK);
            }
            ym7.a((z72) objK, null, false, null, null, wl7.b, z92Var, 1572870, 62);
            mb6.b(ao2.C(R.string.pdf_zoom_percent, new Object[]{Integer.valueOf((int) (di4Var.g() * 100.0f))}, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = new bl4(di4Var, (byte) 1);
                z92Var.g0(objK2);
            }
            ym7.a((z72) objK2, null, false, null, null, wl7.c, z92Var, 1572870, 62);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        ki5 ki5Var = (ki5) this.l;
        g53 g53Var = (g53) this.m;
        lf5 lf5Var = (lf5) this.n;
        z92 z92Var = (z92) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((h83) obj).getClass();
        if (z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
            bt7.c(ki5Var, g53Var, lf5Var, z92Var, 8);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }

    private final Object g(Object obj, Object obj2, Object obj3) {
        final k82 k82Var = (k82) this.l;
        final zb5 zb5Var = (zb5) this.m;
        final k82 k82Var2 = (k82) this.n;
        z92 z92Var = (z92) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ht0) obj).getClass();
        final byte b = 0;
        if (z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
            lq3 lq3VarW = ds3.W(qt5.a, 14.0f);
            la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var, 48);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarW);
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
            qu2.M(tv0Var, z92Var, la5VarA);
            tv0 tv0Var2 = wz7.o;
            qu2.M(tv0Var2, z92Var, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var3 = wz7.q;
            qu2.M(tv0Var3, z92Var, numValueOf);
            qu2.F(z92Var);
            tv0 tv0Var4 = wz7.n;
            qu2.M(tv0Var4, z92Var, lq3VarD0);
            y63 y63Var = new y63(1.0f, true);
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var, 0);
            int iHashCode2 = Long.hashCode(z92Var.T);
            zl4 zl4VarL2 = z92Var.l();
            lq3 lq3VarD1 = he.d0(z92Var, y63Var);
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(xx0Var);
            } else {
                z92Var.j0();
            }
            qu2.M(tv0Var, z92Var, gt0VarA);
            qu2.M(tv0Var2, z92Var, zl4VarL2);
            ps4.t(iHashCode2, z92Var, tv0Var3, z92Var);
            qu2.M(tv0Var4, z92Var, lq3VarD1);
            String str = zb5Var.b;
            zn1 zn1Var = bl6.a;
            mb6.b(str, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).i, z92Var, 0, 0, 131070);
            mb6.b(zb5Var.c, null, 0L, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((zk6) z92Var.j(zn1Var)).k, z92Var, 0, 24960, 110590);
            z92 z92Var2 = z92Var;
            String str2 = zb5Var.g;
            if (str2 == null) {
                z92Var2.W(1562924456);
                z92Var2.p(false);
            } else {
                z92Var2.W(1562924457);
                mb6.b(ao2.C(R.string.search_workspace_domain, new Object[]{str2}, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var)).o, z92Var2, 0, 0, 131070);
                z92Var2 = z92Var2;
                z92Var2.p(false);
            }
            final byte b2 = 1;
            z92Var2.p(true);
            boolean zF = z92Var2.f(k82Var) | z92Var2.h(zb5Var);
            Object objK = z92Var2.K();
            wz7 wz7Var = dx0.a;
            if (zF || objK == wz7Var) {
                objK = new z72() { // from class: com.aibrowser.runtime.ph5
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b3 = b;
                        nm6 nm6Var = nm6.a;
                        zb5 zb5Var2 = zb5Var;
                        k82 k82Var3 = k82Var;
                        switch (b3) {
                            case 0:
                                k82Var3.A(zb5Var2.a);
                                break;
                            default:
                                k82Var3.A(zb5Var2.a);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var2.g0(objK);
            }
            y75.l((z72) objK, null, false, null, null, null, am7.u, z92Var2, 805306368, 510);
            boolean zF2 = z92Var2.f(k82Var2) | z92Var2.h(zb5Var);
            Object objK2 = z92Var2.K();
            if (zF2 || objK2 == wz7Var) {
                objK2 = new z72() { // from class: com.aibrowser.runtime.ph5
                    @Override // com.aibrowser.runtime.z72
                    public final Object a() {
                        byte b3 = b2;
                        nm6 nm6Var = nm6.a;
                        zb5 zb5Var2 = zb5Var;
                        k82 k82Var3 = k82Var2;
                        switch (b3) {
                            case 0:
                                k82Var3.A(zb5Var2.a);
                                break;
                            default:
                                k82Var3.A(zb5Var2.a);
                                break;
                        }
                        return nm6Var;
                    }
                };
                z92Var2.g0(objK2);
            }
            y75.l((z72) objK2, null, false, null, null, null, am7.v, z92Var2, 805306368, 510);
            z92Var2.p(true);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        String str = (String) this.n;
        k82 k82Var = (k82) this.l;
        z72 z72Var = (z72) this.m;
        z92 z92Var = (z92) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((ht0) obj).getClass();
        if (z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
            zy1 zy1Var = qt5.a;
            lq3 lq3VarW = ds3.W(zy1Var, 14.0f);
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var, 0);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarW);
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
            String strB = ao2.B(R.string.search_save_workspace, z92Var);
            zn1 zn1Var = bl6.a;
            mb6.b(strB, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).i, z92Var, 0, 0, 131070);
            mb6.b(ao2.B(R.string.search_workspace_privacy, z92Var), null, ((us0) z92Var.j(ws0.a)).s, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).l, z92Var, 0, 0, 131066);
            ao2.d(str, k82Var, he.n0(ds3.Z(zy1Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), "search_workspace_name"), false, null, am7.s, null, null, ds3.e0(-1305617715, new kk3(z72Var, str), z92Var), null, false, null, null, null, true, 0, 0, null, null, z92Var, 806879616, 12582912, 8256952);
            z92Var.p(true);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object k(Object obj, Object obj2, Object obj3) {
        byte b;
        ox4 ox4Var;
        Object obj4;
        byte b2;
        boolean z;
        zy2 zy2Var;
        Object obj5 = (wg6) this.l;
        z72 z72Var = (z72) this.m;
        uy5 uy5Var = (uy5) this.n;
        se4 se4Var = (se4) obj;
        z92 z92Var = (z92) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        se4Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= z92Var.f(se4Var) ? 4 : 2;
        }
        if (z92Var.N(iIntValue & 1, (iIntValue & 19) != 18)) {
            lq3 lq3VarB = ys7.b(ds3.W(ds3.V(qt5.c, se4Var), 16.0f), ys7.a(z92Var), true);
            gt0 gt0VarA = et0.a(new pw(12.0f, new lw((byte) 0)), lr0.x, z92Var, 6);
            int iHashCode = Long.hashCode(z92Var.T);
            zl4 zl4VarL = z92Var.l();
            lq3 lq3VarD0 = he.d0(z92Var, lq3VarB);
            xw0.c.getClass();
            z92Var.Z();
            boolean z2 = z92Var.S;
            z72 z72Var2 = i63.c0;
            if (z2) {
                z92Var.k(z72Var2);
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
            zy1 zy1Var = qt5.a;
            la5 la5VarA = ka5.a(ds3.f, lr0.u, z92Var, 6);
            int iHashCode2 = Long.hashCode(z92Var.T);
            zl4 zl4VarL2 = z92Var.l();
            lq3 lq3VarD1 = he.d0(z92Var, zy1Var);
            z92Var.Z();
            if (z92Var.S) {
                z92Var.k(z72Var2);
            } else {
                z92Var.j0();
            }
            qu2.M(tv0Var, z92Var, la5VarA);
            qu2.M(tv0Var2, z92Var, zl4VarL2);
            ps4.t(iHashCode2, z92Var, tv0Var3, z92Var);
            qu2.M(tv0Var4, z92Var, lq3VarD1);
            y75.l(z72Var, null, false, null, null, null, bm7.a, z92Var, 805306368, 510);
            String strB = ao2.B(R.string.translate_title, z92Var);
            ox4 ox4Var2 = bl6.a;
            mb6.b(strB, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(ox4Var2)).g, z92Var, 0, 0, 131070);
            z92Var.p(true);
            String str = ((vg6) uy5Var.getValue()).a;
            boolean zH = z92Var.h(obj5);
            Object objK = z92Var.K();
            Object obj6 = dx0.a;
            if (zH || objK == obj6) {
                b = 1;
                ox4Var = ox4Var2;
                Object fi5Var = new fi5(1, obj5, wg6.class, "updateSource", "updateSource(Ljava/lang/String;)V", 0, (byte) 22);
                z92Var.g0(fi5Var);
                objK = fi5Var;
            } else {
                b = 1;
                ox4Var = ox4Var2;
            }
            byte b3 = b;
            ox4 ox4Var3 = ox4Var;
            ao2.d(str, (k82) ((zy2) objK), zy1Var, false, null, bm7.b, null, null, null, null, false, null, null, null, false, 0, 6, null, null, z92Var, 1573248, 805306368, 7864248);
            String str2 = ((vg6) uy5Var.getValue()).b;
            boolean zH2 = z92Var.h(obj5);
            Object objK2 = z92Var.K();
            if (zH2 || objK2 == obj6) {
                obj4 = obj6;
                Object fi5Var2 = new fi5(1, obj5, wg6.class, "updateTargetLanguage", "updateTargetLanguage(Ljava/lang/String;)V", 0, (byte) 23);
                z92Var.g0(fi5Var2);
                objK2 = fi5Var2;
            } else {
                obj4 = obj6;
            }
            Object obj7 = obj4;
            ao2.d(str2, (k82) ((zy2) objK2), zy1Var, false, null, bm7.c, null, null, null, null, false, null, null, null, true, 0, 0, null, null, z92Var, 1573248, 12582912, 8257464);
            if (((vg6) uy5Var.getValue()).d) {
                z92Var.W(-1475169858);
                boolean zH3 = z92Var.h(obj5);
                Object objK3 = z92Var.K();
                if (zH3 || objK3 == obj7) {
                    b2 = b3;
                    z = false;
                    Object lf4Var = new lf4(0, obj5, wg6.class, "stop", "stop()V", 0, (byte) 20);
                    z92Var.g0(lf4Var);
                    objK3 = lf4Var;
                } else {
                    b2 = b3;
                    z = false;
                }
                zy2Var = (zy2) objK3;
            } else {
                b2 = b3;
                z = false;
                z92Var.W(-1475148871);
                boolean zH4 = z92Var.h(obj5);
                Object objK4 = z92Var.K();
                if (zH4 || objK4 == obj7) {
                    Object lf4Var2 = new lf4(0, obj5, wg6.class, "translate", "translate()V", 0, (byte) 21);
                    z92Var.g0(lf4Var2);
                    objK4 = lf4Var2;
                }
                zy2Var = (zy2) objK4;
            }
            z92Var.p(z);
            boolean z3 = z;
            boolean z4 = b2;
            y75.a((z72) zy2Var, null, false, null, null, null, null, null, ds3.e0(-2094268571, new da(uy5Var, b2), z92Var), z92Var, 805306368, 510);
            z92 z92Var2 = z92Var;
            String str3 = ((vg6) uy5Var.getValue()).e;
            if (str3 == null) {
                z92Var2.W(-1474970157);
            } else {
                z92Var2.W(-1474970156);
                mb6.b(str3, null, ((us0) z92Var2.j(ws0.a)).w, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262138);
                z92Var2 = z92Var2;
            }
            z92Var2.p(z3);
            if (j06.o0(((vg6) uy5Var.getValue()).c)) {
                z92Var2.W(-1474674323);
                z92Var2.p(z3);
            } else {
                z92Var2.W(-1474857874);
                z92 z92Var3 = z92Var2;
                mb6.b(ao2.B(R.string.translate_result, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(ox4Var3)).h, z92Var3, 0, 0, 131070);
                z92Var2 = z92Var3;
                qt7.a(null, ds3.e0(930054963, new ea(uy5Var, z4 ? (byte) 1 : (byte) 0), z92Var2), z92Var2, 48, z4 ? 1 : 0);
                z92Var2.p(z3);
            }
            z92 z92Var4 = z92Var2;
            mb6.b(ao2.B(R.string.translate_configure, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(ox4Var3)).o, z92Var4, 0, 0, 131070);
            z92Var4.p(z4);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        int i;
        Object objK;
        n8 n8Var;
        di4 di4Var;
        int i2;
        byte b = this.k;
        iq3 iq3Var = iq3.k;
        wz7 wz7Var = dx0.a;
        xx0 xx0Var = i63.c0;
        nm6 nm6Var = nm6.a;
        Object obj4 = this.n;
        Object obj5 = this.m;
        Object obj6 = this.l;
        switch (b) {
            case 0:
                v7 v7Var = (v7) obj6;
                y8 y8Var = (y8) obj5;
                String str = (String) obj4;
                se4 se4Var = (se4) obj;
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                se4Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= z92Var.f(se4Var) ? 4 : 2;
                }
                if (z92Var.N(iIntValue & 1, (iIntValue & 19) != 18)) {
                    lq3 lq3VarX = ds3.X(su7.b(ds3.V(qt5.c, se4Var)), 12.0f, 4.0f);
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var, 0);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarX);
                    xw0.c.getClass();
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(wz7.p, z92Var, gt0VarA);
                    qu2.M(wz7.o, z92Var, zl4VarL);
                    qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
                    qu2.F(z92Var);
                    qu2.M(wz7.n, z92Var, lq3VarD0);
                    z72 z72Var = v7Var.a;
                    z72 z72Var2 = v7Var.e;
                    z72 z72Var3 = v7Var.f;
                    List list = y8Var.a;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                x7 x7Var = (x7) it.next();
                                if (x7Var.a == t9.m && !j06.o0(x7Var.b)) {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                    } else {
                        z = false;
                    }
                    x8.c(z72Var, z72Var2, z72Var3, z, z92Var, 0);
                    x8.e(y8Var, z92Var, 8);
                    x8.f(y8Var, z92Var, 8);
                    x8.i(y8Var.d, v7Var.h, z92Var, 0);
                    String str2 = y8Var.h;
                    if (str2 == null) {
                        z92Var.W(1408284303);
                        z92Var.p(false);
                        z2 = false;
                    } else {
                        z92Var.W(1408284304);
                        mb6.b(str2, null, ((us0) z92Var.j(ws0.a)).w, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262138);
                        z2 = false;
                        z92Var.p(false);
                    }
                    if (str == null) {
                        z92Var.W(1408366639);
                    } else {
                        z92Var.W(1408366640);
                        mb6.b(str, null, ((us0) z92Var.j(ws0.a)).w, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262138);
                        z2 = false;
                    }
                    z92Var.p(z2);
                    if (y8Var.a.isEmpty()) {
                        z92Var.W(183981699);
                        i = 8;
                        x8.h(y8Var, v7Var.i, z92Var, 8);
                    } else {
                        i = 8;
                        z92Var.W(1408505737);
                    }
                    z92Var.p(z2);
                    x8.d(y8Var, new y63(1.0f, true), z92Var, i);
                    x8.g(y8Var, v7Var.b, v7Var.c, v7Var.d, v7Var.g, z92Var, 8);
                    z92Var.p(true);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 1:
                ha haVar = (ha) obj6;
                z72 z72Var4 = (z72) obj5;
                uy5 uy5Var = (uy5) obj4;
                se4 se4Var2 = (se4) obj;
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                se4Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= z92Var2.f(se4Var2) ? 4 : 2;
                }
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    lq3 lq3VarB = ys7.b(ds3.W(ds3.V(qt5.c, se4Var2), 16.0f), ys7.a(z92Var2), true);
                    gt0 gt0VarA2 = et0.a(new pw(12.0f, new lw((byte) 0)), lr0.x, z92Var2, 6);
                    int iHashCode2 = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL2 = z92Var2.l();
                    lq3 lq3VarD1 = he.d0(z92Var2, lq3VarB);
                    xw0.c.getClass();
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(xx0Var);
                    } else {
                        z92Var2.j0();
                    }
                    tv0 tv0Var = wz7.p;
                    qu2.M(tv0Var, z92Var2, gt0VarA2);
                    tv0 tv0Var2 = wz7.o;
                    qu2.M(tv0Var2, z92Var2, zl4VarL2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    tv0 tv0Var3 = wz7.q;
                    qu2.M(tv0Var3, z92Var2, numValueOf);
                    qu2.F(z92Var2);
                    tv0 tv0Var4 = wz7.n;
                    qu2.M(tv0Var4, z92Var2, lq3VarD1);
                    zy1 zy1Var = qt5.a;
                    la5 la5VarA = ka5.a(ds3.f, lr0.u, z92Var2, 6);
                    int iHashCode3 = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL3 = z92Var2.l();
                    lq3 lq3VarD2 = he.d0(z92Var2, zy1Var);
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(xx0Var);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(tv0Var, z92Var2, la5VarA);
                    qu2.M(tv0Var2, z92Var2, zl4VarL3);
                    ps4.t(iHashCode3, z92Var2, tv0Var3, z92Var2);
                    qu2.M(tv0Var4, z92Var2, lq3VarD2);
                    y75.l(z72Var4, null, false, null, null, null, yk7.a, z92Var2, 805306368, 510);
                    String strB = ao2.B(R.string.ai_summary_title, z92Var2);
                    zn1 zn1Var = bl6.a;
                    mb6.b(strB, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var)).g, z92Var2, 0, 0, 131070);
                    z92Var2.p(true);
                    o9 o9Var = ((fa) uy5Var.getValue()).a;
                    if (o9Var == null) {
                        z92Var2.W(84679690);
                        mb6.b(ao2.B(R.string.ai_summary_missing, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                        z92Var2.p(false);
                    } else {
                        z92Var2.W(84795165);
                        mb6.b(o9Var.a, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var)).h, z92Var2, 0, 0, 131070);
                        String str3 = o9Var.b;
                        if (str3 == null) {
                            z92Var2.W(84883421);
                        } else {
                            z92Var2.W(84883422);
                            mb6.b(str3, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var)).o, z92Var2, 0, 0, 131070);
                        }
                        z92Var2.p(false);
                        if (((fa) uy5Var.getValue()).c) {
                            z92Var2.W(84999052);
                            boolean zH = z92Var2.h(haVar);
                            objK = z92Var2.K();
                            if (zH || objK == wz7Var) {
                                n8Var = new n8(0, haVar, ha.class, "stop", "stop()V", 0, (byte) 3);
                                z92Var2.g0(n8Var);
                                objK = n8Var;
                            }
                        } else {
                            z92Var2.W(85020008);
                            boolean zH2 = z92Var2.h(haVar);
                            objK = z92Var2.K();
                            if (zH2 || objK == wz7Var) {
                                n8Var = new n8(0, haVar, ha.class, "generate", "generate()V", 0, (byte) 4);
                                z92Var2.g0(n8Var);
                                objK = n8Var;
                            }
                        }
                        zy2 zy2Var = (zy2) objK;
                        byte b2 = 0;
                        z92Var2.p(false);
                        y75.a((z72) zy2Var, null, false, null, null, null, null, null, ds3.e0(1338981267, new da(uy5Var, b2), z92Var2), z92Var2, 805306368, 510);
                        String str4 = ((fa) uy5Var.getValue()).d;
                        if (str4 == null) {
                            z92Var2.W(85506273);
                        } else {
                            z92Var2.W(85506274);
                            mb6.b(str4, null, ((us0) z92Var2.j(ws0.a)).w, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262138);
                        }
                        z92Var2.p(false);
                        if (j06.o0(((fa) uy5Var.getValue()).b)) {
                            z92Var2.W(85651323);
                        } else {
                            z92Var2.W(1249687633);
                            qt7.a(null, ds3.e0(-555212923, new ea(uy5Var, (byte) 0), z92Var2), z92Var2, 48, 1);
                        }
                        z92Var2.p(false);
                        mb6.b(ao2.B(R.string.ai_summary_configure, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var)).o, z92Var2, 0, 0, 131070);
                        z92Var2.p(false);
                    }
                    z92Var2.p(true);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            case 2:
                l24 l24Var = (l24) obj6;
                k82 k82Var = (k82) obj5;
                k82 k82Var2 = (k82) obj4;
                z92 z92Var3 = (z92) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var3.N(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    zy1 zy1Var2 = qt5.a;
                    lq3 lq3VarW = ds3.W(zy1Var2, 16.0f);
                    gt0 gt0VarA3 = et0.a(ds3.c, lr0.x, z92Var3, 0);
                    int iHashCode4 = Long.hashCode(z92Var3.T);
                    zl4 zl4VarL4 = z92Var3.l();
                    lq3 lq3VarD3 = he.d0(z92Var3, lq3VarW);
                    xw0.c.getClass();
                    z92Var3.Z();
                    if (z92Var3.S) {
                        z92Var3.k(xx0Var);
                    } else {
                        z92Var3.j0();
                    }
                    tv0 tv0Var5 = wz7.p;
                    qu2.M(tv0Var5, z92Var3, gt0VarA3);
                    tv0 tv0Var6 = wz7.o;
                    qu2.M(tv0Var6, z92Var3, zl4VarL4);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    tv0 tv0Var7 = wz7.q;
                    qu2.M(tv0Var7, z92Var3, numValueOf2);
                    qu2.F(z92Var3);
                    tv0 tv0Var8 = wz7.n;
                    qu2.M(tv0Var8, z92Var3, lq3VarD3);
                    String str5 = l24Var.c;
                    zn1 zn1Var2 = bl6.a;
                    mb6.b(str5, null, 0L, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((zk6) z92Var3.j(zn1Var2)).h, z92Var3, 0, 24960, 110590);
                    mb6.b(l24Var.b, he.n0(iq3Var, "offline_page_url"), 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((zk6) z92Var3.j(zn1Var2)).o, z92Var3, 48, 24960, 110588);
                    String str6 = y24.a.format(Instant.ofEpochMilli(l24Var.f));
                    str6.getClass();
                    mb6.b(str6, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var3.j(zn1Var2)).l, z92Var3, 0, 0, 131070);
                    la5 la5VarA2 = ka5.a(ds3.b, lr0.u, z92Var3, 6);
                    int iHashCode5 = Long.hashCode(z92Var3.T);
                    zl4 zl4VarL5 = z92Var3.l();
                    lq3 lq3VarD4 = he.d0(z92Var3, zy1Var2);
                    z92Var3.Z();
                    if (z92Var3.S) {
                        z92Var3.k(xx0Var);
                    } else {
                        z92Var3.j0();
                    }
                    qu2.M(tv0Var5, z92Var3, la5VarA2);
                    qu2.M(tv0Var6, z92Var3, zl4VarL5);
                    ps4.t(iHashCode5, z92Var3, tv0Var7, z92Var3);
                    qu2.M(tv0Var8, z92Var3, lq3VarD4);
                    boolean zF = z92Var3.f(k82Var) | z92Var3.h(l24Var);
                    Object objK2 = z92Var3.K();
                    if (zF || objK2 == wz7Var) {
                        objK2 = new w24(k82Var, l24Var, (byte) 2);
                        z92Var3.g0(objK2);
                    }
                    y75.l((z72) objK2, null, false, null, null, null, ql7.c, z92Var3, 805306368, 510);
                    boolean zF2 = z92Var3.f(k82Var2) | z92Var3.h(l24Var);
                    Object objK3 = z92Var3.K();
                    if (zF2 || objK3 == wz7Var) {
                        objK3 = new w24(k82Var2, l24Var, (byte) 0);
                        z92Var3.g0(objK3);
                    }
                    y75.l((z72) objK3, null, false, null, null, null, ql7.d, z92Var3, 805306368, 510);
                    z92Var3.p(true);
                    z92Var3.p(true);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
            case 3:
                gz4 gz4Var = (gz4) obj6;
                z72 z72Var5 = (z72) obj5;
                di4 di4Var2 = (di4) obj4;
                z92 z92Var4 = (z92) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var4.N(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    lq3 lq3VarY = ds3.Y(qt5.c, 24.0f, 0.0f, 2);
                    gt0 gt0VarA4 = et0.a(ds3.c, lr0.x, z92Var4, 0);
                    int iHashCode6 = Long.hashCode(z92Var4.T);
                    zl4 zl4VarL6 = z92Var4.l();
                    lq3 lq3VarD5 = he.d0(z92Var4, lq3VarY);
                    xw0.c.getClass();
                    z92Var4.Z();
                    if (z92Var4.S) {
                        z92Var4.k(xx0Var);
                    } else {
                        z92Var4.j0();
                    }
                    tv0 tv0Var9 = wz7.p;
                    qu2.M(tv0Var9, z92Var4, gt0VarA4);
                    tv0 tv0Var10 = wz7.o;
                    qu2.M(tv0Var10, z92Var4, zl4VarL6);
                    Integer numValueOf3 = Integer.valueOf(iHashCode6);
                    tv0 tv0Var11 = wz7.q;
                    qu2.M(tv0Var11, z92Var4, numValueOf3);
                    qu2.F(z92Var4);
                    tv0 tv0Var12 = wz7.n;
                    qu2.M(tv0Var12, z92Var4, lq3VarD5);
                    zy1 zy1Var3 = qt5.a;
                    la5 la5VarA3 = ka5.a(ds3.f, lr0.u, z92Var4, 6);
                    int iHashCode7 = Long.hashCode(z92Var4.T);
                    zl4 zl4VarL7 = z92Var4.l();
                    lq3 lq3VarD6 = he.d0(z92Var4, zy1Var3);
                    z92Var4.Z();
                    if (z92Var4.S) {
                        z92Var4.k(xx0Var);
                    } else {
                        z92Var4.j0();
                    }
                    qu2.M(tv0Var9, z92Var4, la5VarA3);
                    qu2.M(tv0Var10, z92Var4, zl4VarL7);
                    ps4.t(iHashCode7, z92Var4, tv0Var11, z92Var4);
                    qu2.M(tv0Var12, z92Var4, lq3VarD6);
                    Object objK4 = z92Var4.K();
                    if (objK4 == wz7Var) {
                        di4Var = di4Var2;
                        objK4 = new bl4(di4Var, (byte) 2);
                        z92Var4.g0(objK4);
                    } else {
                        di4Var = di4Var2;
                    }
                    y75.l((z72) objK4, null, false, null, null, null, zl7.a, z92Var4, 805306374, 510);
                    Object objK5 = z92Var4.K();
                    if (objK5 == wz7Var) {
                        objK5 = new bl4(di4Var, (byte) 3);
                        z92Var4.g0(objK5);
                    }
                    y75.l((z72) objK5, null, false, null, null, null, zl7.b, z92Var4, 805306374, 510);
                    y75.l(z72Var5, null, false, null, null, null, zl7.c, z92Var4, 805306368, 510);
                    z92Var4.p(true);
                    z92Var4.W(-59103921);
                    String strB2 = gz4Var.b;
                    if (j06.o0(strB2)) {
                        strB2 = ao2.B(R.string.reader_title, z92Var4);
                    }
                    z92Var4.p(false);
                    mb6.b(strB2, ds3.Y(iq3Var, 0.0f, 16.0f, 1), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var4.j(bl6.a)).e, z92Var4, 48, 0, 131068);
                    qt7.a(new y63(1.0f, true), ds3.e0(1418241121, new wa0(gz4Var, di4Var, (byte) 1), z92Var4), z92Var4, 48, 0);
                    z92Var4.p(true);
                } else {
                    z92Var4.Q();
                }
                return nm6Var;
            case 4:
                hh5 hh5Var = (hh5) obj6;
                ku3 ku3Var = (ku3) obj5;
                k82 k82Var3 = (k82) obj4;
                z92 z92Var5 = (z92) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var5.N(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    lq3 lq3VarW2 = ds3.W(qt5.a, 14.0f);
                    gt0 gt0VarA5 = et0.a(ds3.c, lr0.x, z92Var5, 0);
                    int iHashCode8 = Long.hashCode(z92Var5.T);
                    zl4 zl4VarL8 = z92Var5.l();
                    lq3 lq3VarD7 = he.d0(z92Var5, lq3VarW2);
                    xw0.c.getClass();
                    z92Var5.Z();
                    if (z92Var5.S) {
                        z92Var5.k(xx0Var);
                    } else {
                        z92Var5.j0();
                    }
                    qu2.M(wz7.p, z92Var5, gt0VarA5);
                    qu2.M(wz7.o, z92Var5, zl4VarL8);
                    qu2.M(wz7.q, z92Var5, Integer.valueOf(iHashCode8));
                    qu2.F(z92Var5);
                    qu2.M(wz7.n, z92Var5, lq3VarD7);
                    String strB3 = ao2.B(R.string.search_grounded_answer, z92Var5);
                    zn1 zn1Var3 = bl6.a;
                    mb6.b(strB3, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var5.j(zn1Var3)).h, z92Var5, 0, 0, 131070);
                    mb6.b(hh5Var.a, ds3.Z(iq3.k, 0.0f, 8.0f, 0.0f, 0.0f, 13), 0L, 0L, null, 0L, null, 0L, 2, false, ((Boolean) ku3Var.getValue()).booleanValue() ? Integer.MAX_VALUE : 5, 0, null, z92Var5, 48, 384, 241660);
                    boolean zF3 = z92Var5.f(ku3Var);
                    Object objK6 = z92Var5.K();
                    if (zF3 || objK6 == wz7Var) {
                        objK6 = new b8(ku3Var, (byte) 22);
                        z92Var5.g0(objK6);
                    }
                    y75.l((z72) objK6, null, false, null, null, null, ds3.e0(987208310, new c8(ku3Var, (byte) 1), z92Var5), z92Var5, 805306368, 510);
                    if (((Boolean) ku3Var.getValue()).booleanValue()) {
                        z92Var5.W(-776705998);
                        mb6.b(ao2.B(R.string.search_citations, z92Var5), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var5.j(zn1Var3)).i, z92Var5, 0, 0, 131070);
                        for (nf5 nf5Var : hh5Var.b) {
                            boolean zF4 = z92Var5.f(k82Var3) | z92Var5.h(nf5Var);
                            Object objK7 = z92Var5.K();
                            if (zF4 || objK7 == wz7Var) {
                                objK7 = new m73(k82Var3, nf5Var, (byte) 14);
                                z92Var5.g0(objK7);
                            }
                            y75.l((z72) objK7, qt5.a, false, null, null, null, ds3.e0(-46911001, new z50(nf5Var, (byte) 4), z92Var5), z92Var5, 805306416, 508);
                        }
                        z92Var5.p(false);
                    } else {
                        z92Var5.W(-776278353);
                        z92Var5.p(false);
                    }
                    z92Var5.p(true);
                } else {
                    z92Var5.Q();
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ki5 ki5Var = (ki5) obj6;
                z72 z72Var6 = (z72) obj5;
                z72 z72Var7 = (z72) obj4;
                z92 z92Var6 = (z92) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var6.N(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    zy1 zy1Var4 = qt5.a;
                    lq3 lq3VarW3 = ds3.W(zy1Var4, 14.0f);
                    mw mwVar = ds3.c;
                    v30 v30Var = lr0.x;
                    gt0 gt0VarA6 = et0.a(mwVar, v30Var, z92Var6, 0);
                    int iHashCode9 = Long.hashCode(z92Var6.T);
                    zl4 zl4VarL9 = z92Var6.l();
                    lq3 lq3VarD8 = he.d0(z92Var6, lq3VarW3);
                    xw0.c.getClass();
                    z92Var6.Z();
                    if (z92Var6.S) {
                        z92Var6.k(xx0Var);
                    } else {
                        z92Var6.j0();
                    }
                    tv0 tv0Var13 = wz7.p;
                    qu2.M(tv0Var13, z92Var6, gt0VarA6);
                    tv0 tv0Var14 = wz7.o;
                    qu2.M(tv0Var14, z92Var6, zl4VarL9);
                    Integer numValueOf4 = Integer.valueOf(iHashCode9);
                    tv0 tv0Var15 = wz7.q;
                    qu2.M(tv0Var15, z92Var6, numValueOf4);
                    qu2.F(z92Var6);
                    tv0 tv0Var16 = wz7.n;
                    qu2.M(tv0Var16, z92Var6, lq3VarD8);
                    la5 la5VarA4 = ka5.a(ds3.a, lr0.v, z92Var6, 48);
                    int iHashCode10 = Long.hashCode(z92Var6.T);
                    zl4 zl4VarL10 = z92Var6.l();
                    lq3 lq3VarD9 = he.d0(z92Var6, zy1Var4);
                    z92Var6.Z();
                    if (z92Var6.S) {
                        z92Var6.k(xx0Var);
                    } else {
                        z92Var6.j0();
                    }
                    qu2.M(tv0Var13, z92Var6, la5VarA4);
                    qu2.M(tv0Var14, z92Var6, zl4VarL10);
                    ps4.t(iHashCode10, z92Var6, tv0Var15, z92Var6);
                    qu2.M(tv0Var16, z92Var6, lq3VarD9);
                    y63 y63Var = new y63(1.0f, true);
                    gt0 gt0VarA7 = et0.a(mwVar, v30Var, z92Var6, 0);
                    int iHashCode11 = Long.hashCode(z92Var6.T);
                    zl4 zl4VarL11 = z92Var6.l();
                    lq3 lq3VarD10 = he.d0(z92Var6, y63Var);
                    z92Var6.Z();
                    if (z92Var6.S) {
                        z92Var6.k(xx0Var);
                    } else {
                        z92Var6.j0();
                    }
                    qu2.M(tv0Var13, z92Var6, gt0VarA7);
                    qu2.M(tv0Var14, z92Var6, zl4VarL11);
                    ps4.t(iHashCode11, z92Var6, tv0Var15, z92Var6);
                    qu2.M(tv0Var16, z92Var6, lq3VarD10);
                    gi5 gi5Var = ki5Var.v;
                    hi5 hi5Var = ki5Var.h;
                    String strH = gi5Var != null ? gi5Var.a : null;
                    if (strH == null) {
                        strH = l8.h(z92Var6, 1503355759, R.string.search_service_diagnostics, z92Var6, false);
                    } else {
                        z92Var6.W(1503354426);
                        z92Var6.p(false);
                    }
                    String str7 = strH;
                    zn1 zn1Var4 = bl6.a;
                    mb6.b(str7, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var6.j(zn1Var4)).i, z92Var6, 0, 0, 131070);
                    int iOrdinal = hi5Var.ordinal();
                    if (iOrdinal == 0) {
                        i2 = R.string.search_ai_browser_saved;
                    } else if (iOrdinal == 1) {
                        i2 = R.string.search_ai_browser_checking;
                    } else if (iOrdinal == 2) {
                        i2 = R.string.search_ai_browser_ready;
                    } else {
                        if (iOrdinal != 3) {
                            bv1.p();
                            return null;
                        }
                        i2 = R.string.search_ai_browser_unreachable;
                    }
                    mb6.b(ao2.B(i2, z92Var6), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var6.j(zn1Var4)).n, z92Var6, 0, 0, 131070);
                    z92Var6.p(true);
                    y75.l(z72Var7, null, hi5Var != hi5.l, null, null, null, am7.y, z92Var6, 805306368, 506);
                    z92Var6.p(true);
                    gi5 gi5Var2 = ki5Var.v;
                    if (gi5Var2 == null) {
                        z92Var6.W(2060459847);
                        z92Var6.p(false);
                    } else {
                        LinkedHashSet linkedHashSet = gi5Var2.c;
                        z92Var6.W(2060459848);
                        int i3 = gi5Var2.b;
                        String strV = ao2.v(R.plurals.search_service_engines, i3, new Object[]{Integer.valueOf(i3)}, z92Var6);
                        iq3 iq3Var2 = iq3.k;
                        mb6.b(strV, ds3.Z(iq3Var2, 0.0f, 6.0f, 0.0f, 0.0f, 13), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var6, 48, 0, 262140);
                        int i4 = gi5Var2.d;
                        mb6.b(ao2.v(R.plurals.search_service_locales, i4, new Object[]{Integer.valueOf(i4)}, z92Var6), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var6.j(zn1Var4)).n, z92Var6, 0, 0, 131070);
                        mf5 mf5Var = mf5.WEB;
                        String strL = bt7.L(mf5Var, z92Var6);
                        if (!linkedHashSet.contains(mf5Var)) {
                            strL = null;
                        }
                        mf5 mf5Var2 = mf5.IMAGES;
                        String strL2 = bt7.L(mf5Var2, z92Var6);
                        if (!linkedHashSet.contains(mf5Var2)) {
                            strL2 = null;
                        }
                        mf5 mf5Var3 = mf5.NEWS;
                        String strL3 = bt7.L(mf5Var3, z92Var6);
                        if (!linkedHashSet.contains(mf5Var3)) {
                            strL3 = null;
                        }
                        mf5 mf5Var4 = mf5.VIDEOS;
                        mb6.b(ao2.C(R.string.search_service_categories, new Object[]{is0.L0(ix.I0(new String[]{strL, strL2, strL3, linkedHashSet.contains(mf5Var4) ? bt7.L(mf5Var4, z92Var6) : null}), null, null, null, null, 63)}, z92Var6), ds3.Z(iq3Var2, 0.0f, 4.0f, 0.0f, 0.0f, 13), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var6.j(zn1Var4)).n, z92Var6, 48, 0, 131068);
                        z92Var6.p(false);
                    }
                    bt7.x(ki5Var.y, z72Var6, z92Var6, 8);
                    z92Var6.p(true);
                } else {
                    z92Var6.Q();
                }
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return g(obj, obj2, obj3);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return h(obj, obj2, obj3);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return k(obj, obj2, obj3);
            case lo8.a /* 9 */:
                return d(obj, obj2, obj3);
            case lo8.b /* 10 */:
                return e(obj, obj2, obj3);
            default:
                nj5 nj5Var = (nj5) obj6;
                k82 k82Var4 = (k82) obj5;
                mv0 mv0Var = (mv0) obj4;
                z92 z92Var7 = (z92) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var7.N(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    String strB4 = ao2.B(R.string.settings_block_suspicious, z92Var7);
                    boolean z3 = nj5Var.o;
                    boolean zF5 = z92Var7.f(k82Var4) | z92Var7.h(nj5Var);
                    Object objK8 = z92Var7.K();
                    if (zF5 || objK8 == wz7Var) {
                        objK8 = new hp5(k82Var4, nj5Var, (byte) 10);
                        z92Var7.g0(objK8);
                    }
                    ds3.y(0, (k82) objK8, z92Var7, strB4, z3, false);
                    String strB5 = ao2.B(R.string.settings_block_risky_downloads, z92Var7);
                    boolean z4 = nj5Var.p;
                    boolean zF6 = z92Var7.f(k82Var4) | z92Var7.h(nj5Var);
                    Object objK9 = z92Var7.K();
                    if (zF6 || objK9 == wz7Var) {
                        objK9 = new hp5(k82Var4, nj5Var, (byte) 11);
                        z92Var7.g0(objK9);
                    }
                    ds3.y(0, (k82) objK9, z92Var7, strB5, z4, false);
                    mv0Var.invoke(z92Var7, 0);
                } else {
                    z92Var7.Q();
                }
                return nm6Var;
        }
    }

    public /* synthetic */ d8(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }
}
