package com.aibrowser.runtime;

import android.net.Uri;
import com.google.ai.edge.litertlm.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h24 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ h24(z72 z72Var, i24 i24Var, z72 z72Var2, z72 z72Var3) {
        this.k = (byte) 0;
        this.l = z72Var;
        this.o = i24Var;
        this.m = z72Var2;
        this.n = z72Var3;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        boolean z;
        byte b = this.k;
        iq3 iq3Var = iq3.k;
        xx0 xx0Var = i63.c0;
        wz7 wz7Var = dx0.a;
        nm6 nm6Var = nm6.a;
        Object obj4 = this.l;
        Object obj5 = this.o;
        Object obj6 = this.n;
        Object obj7 = this.m;
        switch (b) {
            case 0:
                z72 z72Var = (z72) obj4;
                i24 i24Var = (i24) obj5;
                z72 z72Var2 = (z72) obj7;
                z72 z72Var3 = (z72) obj6;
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
                    if (z92Var.S) {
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
                    zy1 zy1Var = qt5.a;
                    la5 la5VarA = ka5.a(ds3.f, lr0.u, z92Var, 6);
                    int iHashCode2 = Long.hashCode(z92Var.T);
                    zl4 zl4VarL2 = z92Var.l();
                    lq3 lq3VarD1 = he.d0(z92Var, zy1Var);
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
                    y75.l(z72Var3, null, false, null, null, null, ol7.a, z92Var, 805306368, 510);
                    String strB = ao2.B(R.string.ocr_title, z92Var);
                    zn1 zn1Var = bl6.a;
                    mb6.b(strB, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).g, z92Var, 0, 0, 131070);
                    z92Var.p(true);
                    boolean z2 = i24Var.c;
                    Uri uri = i24Var.a;
                    y75.a(z72Var, null, !z2, null, null, null, null, null, ds3.e0(1783894001, new z50(i24Var, (byte) 14), z92Var), z92Var, 805306368, 506);
                    if (uri == null) {
                        z92Var.W(127261031);
                        z92Var.p(false);
                    } else {
                        z92Var.W(127261032);
                        bv7.a(uri, ao2.B(R.string.ocr_title, z92Var), qt5.f(zy1Var, 0.0f, 1), r01.b, z92Var);
                        z92Var.p(false);
                    }
                    if (i24Var.c) {
                        z92Var.W(-550072530);
                        mb6.b(ao2.B(R.string.ocr_processing, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                        z = false;
                        z92Var.p(false);
                    } else if (i24Var.d) {
                        z92Var.W(-550069845);
                        mb6.b(ao2.B(R.string.ocr_no_text, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                        z = false;
                        z92Var.p(false);
                    } else if (!j06.o0(i24Var.b)) {
                        z92Var.W(127807872);
                        mb6.b(ao2.B(R.string.ocr_result, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(zn1Var)).h, z92Var, 0, 0, 131070);
                        qt7.a(null, ds3.e0(-1753139321, new ik3(i24Var, (byte) 28), z92Var), z92Var, 48, 1);
                        y75.a(z72Var2, null, false, null, null, null, null, null, ol7.b, z92Var, 805306368, 510);
                        z = false;
                        z92Var.p(false);
                    } else if (uri == null) {
                        z92Var.W(-550056087);
                        mb6.b(ao2.B(R.string.ocr_empty, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                        z = false;
                        z92Var.p(false);
                    } else {
                        z = false;
                        z92Var.W(128182817);
                        z92Var.p(false);
                    }
                    String str = i24Var.e;
                    if (str == null) {
                        z92Var.W(128210375);
                    } else {
                        z92Var.W(128210376);
                        mb6.b(str, null, ((us0) z92Var.j(ws0.a)).w, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262138);
                        z = false;
                    }
                    z92Var.p(z);
                    z92Var.p(true);
                } else {
                    z92Var.Q();
                }
                break;
            case 1:
                z72 z72Var4 = (z72) obj4;
                z24 z24Var = (z24) obj7;
                uy5 uy5Var = (uy5) obj6;
                k82 k82Var = (k82) obj5;
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((y5) obj).getClass();
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    lq3 lq3VarY = ds3.Y(qt5.m(qt5.c, 900.0f, 1), 16.0f, 0.0f, 2);
                    gt0 gt0VarA2 = et0.a(ds3.c, lr0.y, z92Var2, 48);
                    int iHashCode3 = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL3 = z92Var2.l();
                    lq3 lq3VarD2 = he.d0(z92Var2, lq3VarY);
                    xw0.c.getClass();
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(xx0Var);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(wz7.p, z92Var2, gt0VarA2);
                    qu2.M(wz7.o, z92Var2, zl4VarL3);
                    qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode3));
                    qu2.F(z92Var2);
                    qu2.M(wz7.n, z92Var2, lq3VarD2);
                    y24.a(0, z72Var4, z92Var2, ao2.B(R.string.offline_title, z92Var2));
                    mb6.b(ao2.B(R.string.offline_private_notice, z92Var2), ds3.Z(qt5.a, 0.0f, 0.0f, 0.0f, 12.0f, 7), ((us0) z92Var2.j(ws0.a)).s, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 48, 0, 262136);
                    if (((List) uy5Var.getValue()).isEmpty()) {
                        z92Var2.W(707546393);
                        mb6.b(ao2.B(R.string.offline_empty, z92Var2), ds3.W(iq3Var, 32.0f), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 48, 0, 262140);
                        z92Var2.p(false);
                    } else {
                        z92Var2.W(707668595);
                        pw pwVar = new pw(10.0f, new lw((byte) 0));
                        boolean zF = z92Var2.f(uy5Var) | z92Var2.f(k82Var) | z92Var2.h(z24Var);
                        Object objK = z92Var2.K();
                        if (zF || objK == wz7Var) {
                            objK = new p6(uy5Var, k82Var, z24Var);
                            z92Var2.g0(objK);
                        }
                        qu2.b(null, null, null, pwVar, null, null, false, null, (k82) objK, z92Var2, 24576, 495);
                        z92Var2.p(false);
                    }
                    z92Var2.p(true);
                } else {
                    z92Var2.Q();
                }
                break;
            case 2:
                ki5 ki5Var = (ki5) obj4;
                lf5 lf5Var = (lf5) obj7;
                tb3 tb3Var = (tb3) obj6;
                g53 g53Var = (g53) obj5;
                y5 y5Var = (y5) obj;
                z92 z92Var3 = (z92) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                y5Var.getClass();
                x5 x5Var = y5Var.a;
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? z92Var3.f(y5Var) : z92Var3.h(y5Var) ? 4 : 2;
                }
                if (z92Var3.N(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    zy1 zy1Var2 = qt5.c;
                    la5 la5VarA2 = ka5.a(ds3.d, lr0.u, z92Var3, 6);
                    int iHashCode4 = Long.hashCode(z92Var3.T);
                    zl4 zl4VarL4 = z92Var3.l();
                    lq3 lq3VarD3 = he.d0(z92Var3, zy1Var2);
                    xw0.c.getClass();
                    z92Var3.Z();
                    if (z92Var3.S) {
                        z92Var3.k(xx0Var);
                    } else {
                        z92Var3.j0();
                    }
                    qu2.M(wz7.p, z92Var3, la5VarA2);
                    qu2.M(wz7.o, z92Var3, zl4VarL4);
                    qu2.M(wz7.q, z92Var3, Integer.valueOf(iHashCode4));
                    qu2.F(z92Var3);
                    qu2.M(wz7.n, z92Var3, lq3VarD3);
                    x5 x5Var2 = x5.k;
                    bt7.v(ki5Var, lf5Var, tb3Var, g53Var, x5Var == x5Var2 ? 2 : 3, ds3.X(qt5.m(iq3Var, 760.0f, 1).y0(qt5.a), x5Var == x5Var2 ? 12.0f : 24.0f, y5Var.b ? 4.0f : 8.0f), z92Var3, 520);
                    z92Var3.p(true);
                } else {
                    z92Var3.Q();
                }
                break;
            case 3:
                String str2 = (String) obj4;
                ku3 ku3Var = (ku3) obj7;
                k82 k82Var2 = (k82) obj6;
                nj5 nj5Var = (nj5) obj5;
                z92 z92Var4 = (z92) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var4.N(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    mb6.b(ao2.B(R.string.settings_user_agent_explanation, z92Var4), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var4, 0, 0, 262142);
                    String str3 = (String) ku3Var.getValue();
                    lq3 lq3VarN0 = he.n0(qt5.a, "custom_user_agent");
                    boolean z3 = str2 == null;
                    boolean zF2 = z92Var4.f(ku3Var);
                    Object objK2 = z92Var4.K();
                    if (zF2 || objK2 == wz7Var) {
                        objK2 = new e8(ku3Var, (byte) 23);
                        z92Var4.g0(objK2);
                    }
                    ao2.d(str3, (k82) objK2, lq3VarN0, false, null, pj6.h, null, null, null, ds3.e0(-113786006, new o80(str2, (byte) 8), z92Var4), z3, null, null, null, false, 4, 2, null, null, z92Var4, 1573248, 905970048, 7589816);
                    la5 la5VarA3 = ka5.a(new pw(8.0f, new lw((byte) 0)), lr0.u, z92Var4, 6);
                    int iHashCode5 = Long.hashCode(z92Var4.T);
                    zl4 zl4VarL5 = z92Var4.l();
                    lq3 lq3VarD4 = he.d0(z92Var4, iq3Var);
                    xw0.c.getClass();
                    z92Var4.Z();
                    if (z92Var4.S) {
                        z92Var4.k(xx0Var);
                    } else {
                        z92Var4.j0();
                    }
                    qu2.M(wz7.p, z92Var4, la5VarA3);
                    qu2.M(wz7.o, z92Var4, zl4VarL5);
                    qu2.M(wz7.q, z92Var4, Integer.valueOf(iHashCode5));
                    qu2.F(z92Var4);
                    qu2.M(wz7.n, z92Var4, lq3VarD4);
                    boolean zF3 = z92Var4.f(str2) | z92Var4.f(k82Var2) | z92Var4.h(nj5Var);
                    Object objK3 = z92Var4.K();
                    if (zF3 || objK3 == wz7Var) {
                        objK3 = new f30(str2, k82Var2, nj5Var, (byte) 17);
                        z92Var4.g0(objK3);
                    }
                    y75.a((z72) objK3, null, (str2 == null || str2.equals(nj5Var.s)) ? false : true, null, null, null, null, null, pj6.i, z92Var4, 805306368, 506);
                    boolean zF4 = z92Var4.f(ku3Var) | z92Var4.f(k82Var2) | z92Var4.h(nj5Var);
                    Object objK4 = z92Var4.K();
                    if (zF4 || objK4 == wz7Var) {
                        objK4 = new f30(k82Var2, nj5Var, ku3Var, (byte) 18);
                        z92Var4.g0(objK4);
                    }
                    y75.l((z72) objK4, null, ((String) ku3Var.getValue()).length() > 0 || nj5Var.s.length() > 0, null, null, null, pj6.j, z92Var4, 805306368, 506);
                    z92Var4.p(true);
                } else {
                    z92Var4.Q();
                }
                break;
            case 4:
                o82 o82Var = (o82) obj7;
                b11 b11Var = (b11) obj6;
                p82 p82Var = (p82) obj5;
                z72 z72Var5 = (z72) obj4;
                a11 a11Var = (a11) obj;
                z92 z92Var5 = (z92) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= z92Var5.f(a11Var) ? 4 : 2;
                }
                if (z92Var5.N(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    String str4 = (String) o82Var.invoke(z92Var5, 0);
                    if (j06.o0(str4)) {
                        ul2.c("Label must not be blank");
                    }
                    b11Var.getClass();
                    hl7.a.P(str4, Boolean.TRUE, a11Var, p82Var, z72Var5, z92Var5, Integer.valueOf((iIntValue5 << 9) & 7168));
                } else {
                    z92Var5.Q();
                }
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                mo0 mo0Var = (mo0) obj4;
                tb3 tb3Var2 = (tb3) obj7;
                lf5 lf5Var2 = (lf5) obj6;
                ki5 ki5Var2 = (ki5) obj5;
                z92 z92Var6 = (z92) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (z92Var6.N(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    String message = ((jg3) mo0Var).b.getMessage();
                    boolean zH = z92Var6.h(tb3Var2);
                    Object objK5 = z92Var6.K();
                    if (zH || objK5 == wz7Var) {
                        objK5 = new lf4(0, tb3Var2, tb3.class, "retry", "retry()V", 0, (byte) 14);
                        z92Var6.g0(objK5);
                    }
                    z72 z72Var6 = (z72) ((zy2) objK5);
                    boolean zF5 = z92Var6.f(lf5Var2) | z92Var6.h(ki5Var2);
                    Object objK6 = z92Var6.K();
                    if (zF5 || objK6 == wz7Var) {
                        objK6 = new m73(lf5Var2, ki5Var2, (byte) 13);
                        z92Var6.g0(objK6);
                    }
                    bt7.A(message, z72Var6, (z72) objK6, lf5Var2.f, z92Var6, 0, 0);
                } else {
                    z92Var6.Q();
                }
                break;
            default:
                nj5 nj5Var2 = (nj5) obj7;
                k82 k82Var3 = (k82) obj6;
                rt4 rt4Var = (rt4) obj5;
                z72 z72Var7 = (z72) obj4;
                z92 z92Var7 = (z92) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var7.N(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    String strB2 = ao2.B(R.string.settings_https_only, z92Var7);
                    boolean z4 = nj5Var2.j;
                    boolean zF6 = z92Var7.f(k82Var3) | z92Var7.h(nj5Var2);
                    Object objK7 = z92Var7.K();
                    if (zF6 || objK7 == wz7Var) {
                        objK7 = new hp5(k82Var3, nj5Var2, (byte) 5);
                        z92Var7.g0(objK7);
                    }
                    ds3.y(0, (k82) objK7, z92Var7, strB2, z4, false);
                    String strB3 = ao2.B(R.string.settings_safe_browsing, z92Var7);
                    boolean z5 = nj5Var2.k;
                    boolean zF7 = z92Var7.f(k82Var3) | z92Var7.h(nj5Var2);
                    Object objK8 = z92Var7.K();
                    if (zF7 || objK8 == wz7Var) {
                        objK8 = new hp5(k82Var3, nj5Var2, (byte) 6);
                        z92Var7.g0(objK8);
                    }
                    ds3.y(0, (k82) objK8, z92Var7, strB3, z5, false);
                    String strB4 = ao2.B(R.string.settings_block_trackers, z92Var7);
                    boolean z6 = nj5Var2.m;
                    boolean zF8 = z92Var7.f(k82Var3) | z92Var7.h(nj5Var2);
                    Object objK9 = z92Var7.K();
                    if (zF8 || objK9 == wz7Var) {
                        objK9 = new hp5(k82Var3, nj5Var2, (byte) 7);
                        z92Var7.g0(objK9);
                    }
                    ds3.y(0, (k82) objK9, z92Var7, strB4, z6, false);
                    String strB5 = ao2.B(R.string.settings_fingerprinting_protection, z92Var7);
                    boolean z7 = nj5Var2.n;
                    boolean zF9 = z92Var7.f(k82Var3) | z92Var7.h(nj5Var2);
                    Object objK10 = z92Var7.K();
                    if (zF9 || objK10 == wz7Var) {
                        objK10 = new hp5(k82Var3, nj5Var2, (byte) 8);
                        z92Var7.g0(objK10);
                    }
                    ds3.y(0, (k82) objK10, z92Var7, strB5, z7, false);
                    int i = rt4Var.c;
                    boolean z8 = rt4Var.a;
                    String strC = ao2.C(R.string.settings_filter_rule_count, new Object[]{Integer.valueOf(i)}, z92Var7);
                    zn1 zn1Var2 = bl6.a;
                    mb6.b(strC, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var7.j(zn1Var2)).l, z92Var7, 0, 0, 131070);
                    y75.a(z72Var7, null, z8 && !rt4Var.b, null, null, null, null, null, ds3.e0(-1588549759, new z50(rt4Var, (byte) 18), z92Var7), z92Var7, 805306368, 506);
                    if (z8) {
                        z92Var7.W(-2066354159);
                    } else {
                        z92Var7.W(-1313584683);
                        mb6.b(ao2.B(R.string.settings_filters_distribution_managed, z92Var7), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var7, 0, 0, 262142);
                    }
                    z92Var7.p(false);
                    String str5 = rt4Var.e;
                    if (str5 == null) {
                        z92Var7.W(-2066324617);
                    } else {
                        z92Var7.W(-2066324616);
                        mb6.b(str5, null, ((us0) z92Var7.j(ws0.a)).w, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var7, 0, 0, 262138);
                    }
                    z92Var7.p(false);
                    String strB6 = ao2.B(R.string.settings_clear_on_background, z92Var7);
                    boolean z9 = nj5Var2.r;
                    boolean zF10 = z92Var7.f(k82Var3) | z92Var7.h(nj5Var2);
                    Object objK11 = z92Var7.K();
                    if (zF10 || objK11 == wz7Var) {
                        objK11 = new hp5(k82Var3, nj5Var2, (byte) 9);
                        z92Var7.g0(objK11);
                    }
                    ds3.y(0, (k82) objK11, z92Var7, strB6, z9, false);
                    mb6.b(ao2.B(R.string.settings_cookies, z92Var7), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var7.j(zn1Var2)).i, z92Var7, 0, 0, 131070);
                    for (p11 p11Var : p11.p) {
                        boolean z10 = nj5Var2.l == p11Var;
                        boolean zF11 = z92Var7.f(k82Var3) | z92Var7.h(nj5Var2) | z92Var7.d(p11Var.ordinal());
                        Object objK12 = z92Var7.K();
                        if (zF11 || objK12 == wz7Var) {
                            objK12 = new f30(k82Var3, nj5Var2, p11Var, (byte) 19);
                            z92Var7.g0(objK12);
                        }
                        lp0.d(z10, (z72) objK12, ds3.e0(-1251355597, new aq4(p11Var, (byte) 15), z92Var7), null, false, null, null, null, null, z92Var7, 384, 4088);
                    }
                } else {
                    z92Var7.Q();
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ h24(o82 o82Var, b11 b11Var, p82 p82Var, z72 z72Var) {
        this.k = (byte) 4;
        this.m = o82Var;
        this.n = b11Var;
        this.o = p82Var;
        this.l = z72Var;
    }

    public /* synthetic */ h24(nj5 nj5Var, k82 k82Var, rt4 rt4Var, z72 z72Var) {
        this.k = (byte) 6;
        this.m = nj5Var;
        this.n = k82Var;
        this.o = rt4Var;
        this.l = z72Var;
    }

    public /* synthetic */ h24(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.o = obj4;
    }
}
