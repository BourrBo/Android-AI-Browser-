package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cc0 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ cc0(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        iq3 iq3Var;
        z92 z92Var;
        int i;
        int i2;
        ku3 ku3Var;
        int i3;
        int i4;
        byte b = this.k;
        xx0 xx0Var = i63.c0;
        iq3 iq3Var2 = iq3.k;
        wz7 wz7Var = dx0.a;
        nm6 nm6Var = nm6.a;
        byte b2 = 1;
        Object obj4 = this.m;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                m46 m46Var = (m46) obj5;
                k36 k36Var = (k36) obj4;
                z92 z92Var2 = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (!z92Var2.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    z92Var2.Q();
                    return nm6Var;
                }
                zy1 zy1Var = qt5.a;
                lq3 lq3VarY = ds3.Y(zy1Var, 16.0f, 0.0f, 2);
                mw mwVar = ds3.c;
                v30 v30Var = lr0.x;
                gt0 gt0VarA = et0.a(mwVar, v30Var, z92Var2, 0);
                int iHashCode = Long.hashCode(z92Var2.T);
                zl4 zl4VarL = z92Var2.l();
                lq3 lq3VarD0 = he.d0(z92Var2, lq3VarY);
                xw0.c.getClass();
                z92Var2.Z();
                if (z92Var2.S) {
                    z92Var2.k(xx0Var);
                } else {
                    z92Var2.j0();
                }
                tv0 tv0Var = wz7.p;
                qu2.M(tv0Var, z92Var2, gt0VarA);
                tv0 tv0Var2 = wz7.o;
                qu2.M(tv0Var2, z92Var2, zl4VarL);
                Integer numValueOf = Integer.valueOf(iHashCode);
                tv0 tv0Var3 = wz7.q;
                qu2.M(tv0Var3, z92Var2, numValueOf);
                qu2.F(z92Var2);
                tv0 tv0Var4 = wz7.n;
                qu2.M(tv0Var4, z92Var2, lq3VarD0);
                la5 la5VarA = ka5.a(ds3.a, lr0.v, z92Var2, 48);
                int iHashCode2 = Long.hashCode(z92Var2.T);
                zl4 zl4VarL2 = z92Var2.l();
                lq3 lq3VarD1 = he.d0(z92Var2, iq3Var2);
                z92Var2.Z();
                if (z92Var2.S) {
                    z92Var2.k(xx0Var);
                } else {
                    z92Var2.j0();
                }
                qu2.M(tv0Var, z92Var2, la5VarA);
                qu2.M(tv0Var2, z92Var2, zl4VarL2);
                ps4.t(iHashCode2, z92Var2, tv0Var3, z92Var2);
                qu2.M(tv0Var4, z92Var2, lq3VarD1);
                y63 y63Var = new y63(1.0f, true);
                gt0 gt0VarA2 = et0.a(mwVar, v30Var, z92Var2, 0);
                int iHashCode3 = Long.hashCode(z92Var2.T);
                zl4 zl4VarL3 = z92Var2.l();
                lq3 lq3VarD2 = he.d0(z92Var2, y63Var);
                z92Var2.Z();
                if (z92Var2.S) {
                    z92Var2.k(xx0Var);
                } else {
                    z92Var2.j0();
                }
                qu2.M(tv0Var, z92Var2, gt0VarA2);
                qu2.M(tv0Var2, z92Var2, zl4VarL3);
                ps4.t(iHashCode3, z92Var2, tv0Var3, z92Var2);
                qu2.M(tv0Var4, z92Var2, lq3VarD2);
                String strB = ao2.B(R.string.browser_tab_switcher, z92Var2);
                Object objK = z92Var2.K();
                if (objK == wz7Var) {
                    objK = new o20((byte) 11);
                    z92Var2.g0(objK);
                }
                lq3 lq3VarA = jm5.a(iq3Var2, false, (k82) objK);
                zn1 zn1Var = bl6.a;
                mb6.b(strB, lq3VarA, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var)).f, z92Var2, 0, 0, 131068);
                vc0 vc0Var = m46Var.a;
                mb6.b(ao2.v(R.plurals.browser_tab_count, vc0Var.a.size(), new Object[]{Integer.valueOf(vc0Var.a.size())}, z92Var2), null, ((us0) z92Var2.j(ws0.a)).s, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var)).k, z92Var2, 0, 0, 131066);
                z92Var2.p(true);
                z92Var2.p(true);
                lq3 lq3VarY2 = ds3.Y(zy1Var, 0.0f, 8.0f, 1);
                la5 la5VarA2 = ka5.a(new pw(8.0f, new lw((byte) 0)), lr0.u, z92Var2, 6);
                int iHashCode4 = Long.hashCode(z92Var2.T);
                zl4 zl4VarL4 = z92Var2.l();
                lq3 lq3VarD3 = he.d0(z92Var2, lq3VarY2);
                z92Var2.Z();
                if (z92Var2.S) {
                    z92Var2.k(xx0Var);
                } else {
                    z92Var2.j0();
                }
                qu2.M(tv0Var, z92Var2, la5VarA2);
                qu2.M(tv0Var2, z92Var2, zl4VarL4);
                ps4.t(iHashCode4, z92Var2, tv0Var3, z92Var2);
                qu2.M(tv0Var4, z92Var2, lq3VarD3);
                y75.a(k36Var.f, null, false, null, null, null, null, null, fl7.u, z92Var2, 805306368, 510);
                y75.i(k36Var.g, null, m46Var.f, null, null, null, null, fl7.v, z92Var2, 805306368, 506);
                y75.l(k36Var.h, null, !vc0Var.d.isEmpty(), null, null, null, fl7.w, z92Var2, 805306368, 506);
                z92Var2.p(true);
                yc2 yc2Var = new yc2();
                if (vk1.a(240.0f, 0.0f) <= 0) {
                    ul2.a("Provided min size should be larger than zero.");
                }
                lq3 lq3VarC = qt5.c(zy1Var, 0.72f);
                pw pwVar = new pw(10.0f, new lw((byte) 0));
                pw pwVar2 = new pw(10.0f, new lw((byte) 0));
                boolean zH = z92Var2.h(m46Var) | z92Var2.f(k36Var);
                Object objK2 = z92Var2.K();
                if (zH || objK2 == wz7Var) {
                    objK2 = new v(m46Var, k36Var, (byte) 26);
                    z92Var2.g0(objK2);
                }
                gp8.a(yc2Var, lq3VarC, null, null, pwVar2, pwVar, null, false, null, (k82) objK2, z92Var2, 1769520, 924);
                vp2.a(z92Var2, qt5.d(iq3Var2, 24.0f));
                z92Var2.p(true);
                return nm6Var;
            case 1:
                g53 g53Var = (g53) obj5;
                z72 z72Var = (z72) obj4;
                z92 z92Var3 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var3.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    lq3 lq3VarW = ds3.W(qt5.a, 14.0f);
                    gt0 gt0VarA3 = et0.a(ds3.c, lr0.x, z92Var3, 0);
                    int iHashCode5 = Long.hashCode(z92Var3.T);
                    zl4 zl4VarL5 = z92Var3.l();
                    lq3 lq3VarD4 = he.d0(z92Var3, lq3VarW);
                    xw0.c.getClass();
                    z92Var3.Z();
                    if (z92Var3.S) {
                        z92Var3.k(xx0Var);
                    } else {
                        z92Var3.j0();
                    }
                    qu2.M(wz7.p, z92Var3, gt0VarA3);
                    qu2.M(wz7.o, z92Var3, zl4VarL5);
                    qu2.M(wz7.q, z92Var3, Integer.valueOf(iHashCode5));
                    qu2.F(z92Var3);
                    qu2.M(wz7.n, z92Var3, lq3VarD4);
                    String strB2 = ao2.B(R.string.search_pair_server_title, z92Var3);
                    zn1 zn1Var2 = bl6.a;
                    mb6.b(strB2, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var3.j(zn1Var2)).h, z92Var3, 0, 0, 131070);
                    String strB3 = ao2.B(R.string.search_pair_server_description, z92Var3);
                    jc6 jc6Var = ((zk6) z92Var3.j(zn1Var2)).k;
                    zn1 zn1Var3 = ws0.a;
                    long j = ((us0) z92Var3.j(zn1Var3)).s;
                    iq3 iq3Var3 = iq3.k;
                    mb6.b(strB3, ds3.Z(iq3Var3, 0.0f, 4.0f, 0.0f, 0.0f, 13), j, 0L, null, 0L, null, 0L, 0, false, 0, 0, jc6Var, z92Var3, 48, 0, 131064);
                    y75.i(z72Var, ds3.Z(iq3Var3, 0.0f, 10.0f, 0.0f, 0.0f, 13), !g53Var.a, null, null, null, null, ds3.e0(1358261996, new z50(g53Var, (byte) 16), z92Var3), z92Var3, 805306416, 504);
                    String str = g53Var.b;
                    if (str == null) {
                        z92Var3.W(215246473);
                        z92Var3.p(false);
                        iq3Var = iq3Var3;
                    } else {
                        z92Var3.W(215246474);
                        iq3Var = iq3Var3;
                        mb6.b(str, ds3.Z(iq3Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), ((us0) z92Var3.j(zn1Var3)).a, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var3.j(zn1Var2)).l, z92Var3, 48, 0, 131064);
                        z92Var3.p(false);
                    }
                    String str2 = g53Var.c;
                    if (str2 == null) {
                        z92Var3.W(215569803);
                        z92Var3.p(false);
                    } else {
                        z92Var3.W(215569804);
                        mb6.b(str2, ds3.Z(iq3Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), ((us0) z92Var3.j(zn1Var3)).w, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var3.j(zn1Var2)).l, z92Var3, 48, 0, 131064);
                        z92Var3.p(false);
                    }
                    z92Var3.p(true);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
            case 2:
                y8 y8Var = (y8) obj5;
                ku3 ku3Var2 = (ku3) obj4;
                z92 z92Var4 = (z92) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var4.N(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    lq3 lq3VarX = ds3.X(iq3Var2, 12.0f, 6.0f);
                    gt0 gt0VarA4 = et0.a(ds3.c, lr0.x, z92Var4, 0);
                    int iHashCode6 = Long.hashCode(z92Var4.T);
                    zl4 zl4VarL6 = z92Var4.l();
                    lq3 lq3VarD5 = he.d0(z92Var4, lq3VarX);
                    xw0.c.getClass();
                    z92Var4.Z();
                    if (z92Var4.S) {
                        z92Var4.k(xx0Var);
                    } else {
                        z92Var4.j0();
                    }
                    tv0 tv0Var5 = wz7.p;
                    qu2.M(tv0Var5, z92Var4, gt0VarA4);
                    tv0 tv0Var6 = wz7.o;
                    qu2.M(tv0Var6, z92Var4, zl4VarL6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode6);
                    tv0 tv0Var7 = wz7.q;
                    qu2.M(tv0Var7, z92Var4, numValueOf2);
                    qu2.F(z92Var4);
                    tv0 tv0Var8 = wz7.n;
                    qu2.M(tv0Var8, z92Var4, lq3VarD5);
                    la5 la5VarA3 = ka5.a(ds3.a, lr0.v, z92Var4, 48);
                    int iHashCode7 = Long.hashCode(z92Var4.T);
                    zl4 zl4VarL7 = z92Var4.l();
                    lq3 lq3VarD6 = he.d0(z92Var4, iq3Var2);
                    z92Var4.Z();
                    if (z92Var4.S) {
                        z92Var4.k(xx0Var);
                    } else {
                        z92Var4.j0();
                    }
                    qu2.M(tv0Var5, z92Var4, la5VarA3);
                    qu2.M(tv0Var6, z92Var4, zl4VarL7);
                    ps4.t(iHashCode7, z92Var4, tv0Var7, z92Var4);
                    qu2.M(tv0Var8, z92Var4, lq3VarD6);
                    y9 y9Var = y8Var.f;
                    l9 l9Var = y8Var.e;
                    v9 v9Var = v9.a;
                    if (qp2.o(y9Var, v9Var)) {
                        z92Var4.W(1227645569);
                        ou4.a(qt5.h(iq3Var2, 16.0f), 0L, 2.0f, 0L, 0, 0.0f, z92Var4, 390, 58);
                        z92Var = z92Var4;
                        vp2.a(z92Var, qt5.h(iq3Var2, 8.0f));
                        z92Var.p(false);
                    } else {
                        z92Var = z92Var4;
                        z92Var.W(1227815666);
                        z92Var.p(false);
                    }
                    l9Var.getClass();
                    if (qp2.o(y9Var, w9.a)) {
                        i = 1697171300;
                        i2 = R.string.ai_chat_model_not_loaded;
                    } else if (qp2.o(y9Var, v9Var)) {
                        i = 1697173857;
                        i2 = R.string.ai_chat_model_loading;
                    } else if (qp2.o(y9Var, x9.a)) {
                        i = 1697176255;
                        i2 = R.string.ai_chat_model_ready;
                    } else {
                        if (!(y9Var instanceof u9)) {
                            z92Var.W(1697169856);
                            z92Var.p(false);
                            bv1.p();
                            return null;
                        }
                        i = 1697178720;
                        i2 = R.string.ai_chat_model_failed;
                    }
                    String strC = ao2.C(R.string.ai_chat_compact_status, new Object[]{"Qwen3 Instruct", l8.h(z92Var, i, i2, z92Var, false)}, z92Var);
                    y63 y63Var2 = new y63(1.0f, true);
                    zn1 zn1Var4 = ws0.a;
                    long j2 = ((us0) z92Var.j(zn1Var4)).a;
                    zn1 zn1Var5 = bl6.a;
                    mb6.b(strC, y63Var2, j2, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((zk6) z92Var.j(zn1Var5)).m, z92Var, 0, 24960, 110584);
                    Object objK3 = z92Var.K();
                    if (objK3 == wz7Var) {
                        ku3Var = ku3Var2;
                        objK3 = new b8(ku3Var, (byte) 0);
                        z92Var.g0(objK3);
                    } else {
                        ku3Var = ku3Var2;
                    }
                    y75.l((z72) objK3, null, false, null, null, null, ds3.e0(-1720336493, new c8(ku3Var, false ? (byte) 1 : (byte) 0), z92Var), z92Var, 805306374, 510);
                    z92Var.p(true);
                    if (((Boolean) ku3Var.getValue()).booleanValue() || (y9Var instanceof u9)) {
                        z92Var.W(-1844965380);
                        z92 z92Var5 = z92Var;
                        mb6.b(ao2.B(R.string.ai_chat_local_model, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var5)).i, z92Var5, 0, 0, 131070);
                        mb6.b(ao2.C(R.string.ai_chat_model_details, new Object[]{"Qwen3 Instruct", "0.6B", 331L}, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var5)).l, z92Var5, 0, 0, 131070);
                        mb6.b(ao2.B(R.string.ai_chat_local_privacy, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var5)).l, z92Var5, 0, 0, 131070);
                        mb6.b(ao2.B(R.string.ai_chat_quality_notice, z92Var), null, ((us0) z92Var.j(zn1Var4)).s, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var5)).l, z92Var5, 0, 0, 131066);
                        z92Var.p(false);
                    } else {
                        z92Var.W(-1844117778);
                        z92Var.p(false);
                    }
                    z92Var.p(true);
                } else {
                    z92Var4.Q();
                }
                return nm6Var;
            case 3:
                k82 k82Var = (k82) obj5;
                a11 a11Var = (a11) obj4;
                z92 z92Var6 = (z92) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if (z92Var6.N(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    Object objK4 = z92Var6.K();
                    if (objK4 == wz7Var) {
                        objK4 = new b11();
                        z92Var6.g0(objK4);
                    }
                    b11 b11Var = (b11) objK4;
                    b11Var.a.clear();
                    k82Var.A(b11Var);
                    b11Var.a(a11Var, z92Var6, 0);
                } else {
                    z92Var6.Q();
                }
                return nm6Var;
            case 4:
                hh5 hh5Var = (hh5) obj5;
                lf5 lf5Var = (lf5) obj4;
                z92 z92Var7 = (z92) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (z92Var7.N(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    bt7.n(hh5Var, lf5Var.i, z92Var7, 8);
                } else {
                    z92Var7.Q();
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                mo0 mo0Var = (mo0) obj5;
                tb3 tb3Var = (tb3) obj4;
                z92 z92Var8 = (z92) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (z92Var8.N(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    String message = ((jg3) mo0Var).b.getMessage();
                    boolean zH2 = z92Var8.h(tb3Var);
                    Object objK5 = z92Var8.K();
                    if (zH2 || objK5 == wz7Var) {
                        objK5 = new lf4(0, tb3Var, tb3.class, "retry", "retry()V", 0, (byte) 15);
                        z92Var8.g0(objK5);
                    }
                    bt7.A(message, (z72) ((zy2) objK5), null, null, z92Var8, 0, 12);
                } else {
                    z92Var8.Q();
                }
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                z72 z72Var2 = (z72) obj5;
                k82 k82Var2 = (k82) obj4;
                z92 z92Var9 = (z92) obj2;
                ((Integer) obj3).getClass();
                z92Var9.W(759876635);
                Object objK6 = z92Var9.K();
                Object obj6 = objK6;
                if (objK6 == wz7Var) {
                    pd1 pd1VarB = zv5.b(z72Var2);
                    z92Var9.g0(pd1VarB);
                    obj6 = pd1VarB;
                }
                uy5 uy5Var = (uy5) obj6;
                Object objK7 = z92Var9.K();
                Object obj7 = objK7;
                if (objK7 == wz7Var) {
                    c34 c34Var = (c34) uy5Var.getValue();
                    long j3 = c34Var.a;
                    al alVar = new al(c34Var, ol5.b, new c34(ol5.c), 8);
                    z92Var9.g0(alVar);
                    obj7 = alVar;
                }
                al alVar2 = (al) obj7;
                boolean zH3 = z92Var9.h(alVar2);
                Object objK8 = z92Var9.K();
                Object obj8 = objK8;
                if (zH3 || objK8 == wz7Var) {
                    oa5 oa5Var = new oa5(uy5Var, alVar2, (g11) null, (byte) 3);
                    z92Var9.g0(oa5Var);
                    obj8 = oa5Var;
                }
                rl3.i((o82) obj8, z92Var9, nm6Var);
                om omVar = alVar2.c;
                boolean zF = z92Var9.f(omVar);
                Object objK9 = z92Var9.K();
                if (zF || objK9 == wz7Var) {
                    objK9 = new sw3(omVar, b2);
                    z92Var9.g0(objK9);
                }
                lq3 lq3Var = (lq3) k82Var2.A((z72) objK9);
                z92Var9.p(false);
                return lq3Var;
            default:
                mp5 mp5Var = (mp5) obj5;
                z72 z72Var3 = (z72) obj4;
                z92 z92Var10 = (z92) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var10.N(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    Object objK10 = z92Var10.K();
                    if (objK10 == wz7Var) {
                        objK10 = new xn5((byte) 4);
                        z92Var10.g0(objK10);
                    }
                    lq3 lq3VarA2 = jm5.a(iq3Var2, false, (k82) objK10);
                    if (mp5Var.a.b == fs4.k) {
                        i3 = -1732863156;
                        i4 = R.string.settings_storage_verified;
                    } else {
                        i3 = -1732775922;
                        i4 = R.string.settings_storage_failed;
                    }
                    mb6.b(l8.h(z92Var10, i3, i4, z92Var10, false), lq3VarA2, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var10, 0, 0, 262140);
                    sa5 sa5Var = mp5Var.b;
                    if (sa5Var == null) {
                        z92Var10.W(-1732597331);
                        mb6.b(ao2.B(R.string.settings_security_scanning, z92Var10), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var10, 0, 0, 262142);
                        z92Var10.p(false);
                    } else {
                        z92Var10.W(-1732511585);
                        ds3.o(sa5Var, z92Var10, 0);
                        z92Var10.p(false);
                    }
                    y75.l(z72Var3, null, false, null, null, null, pj6.l, z92Var10, 805306368, 510);
                } else {
                    z92Var10.Q();
                }
                return nm6Var;
        }
    }
}
