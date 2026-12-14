package com.aibrowser.runtime;

import android.net.Uri;
import com.google.ai.edge.litertlm.R;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wa0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ wa0(byte b, int i, Object obj, Object obj2) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        String strV;
        int i;
        int i2;
        byte b = this.k;
        iq3 iq3Var = iq3.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.m;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                ca0 ca0Var = (ca0) obj4;
                fx3 fx3Var = (fx3) obj3;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    lq3 lq3VarW = ds3.W(iq3Var, 24.0f);
                    gt0 gt0VarA = et0.a(new pw(12.0f, new lw((byte) 0)), lr0.y, z92Var, 54);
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
                    hj2 hj2VarB = gh8.a;
                    if (hj2VarB == null) {
                        gj2 gj2Var = new gj2("Outlined.ErrorOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i3 = dq6.a;
                        lw5 lw5Var = new lw5(ps0.b);
                        zv zvVar = new zv((byte) 2);
                        zvVar.i(11.0f, 15.0f);
                        zvVar.f(2.0f);
                        zvVar.m(2.0f);
                        zvVar.f(-2.0f);
                        zvVar.m(-2.0f);
                        zvVar.b();
                        zvVar.i(11.0f, 7.0f);
                        zvVar.f(2.0f);
                        zvVar.m(6.0f);
                        zvVar.f(-2.0f);
                        zvVar.g(11.0f, 7.0f);
                        zvVar.b();
                        zvVar.i(11.99f, 2.0f);
                        zvVar.c(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                        zvVar.k(4.47f, 10.0f, 9.99f, 10.0f);
                        zvVar.c(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
                        zvVar.j(17.52f, 2.0f, 11.99f, 2.0f);
                        zvVar.b();
                        zvVar.i(12.0f, 20.0f);
                        zvVar.d(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
                        zvVar.k(3.58f, -8.0f, 8.0f, -8.0f);
                        zvVar.k(8.0f, 3.58f, 8.0f, 8.0f);
                        zvVar.k(-3.58f, 8.0f, -8.0f, 8.0f);
                        zvVar.b();
                        gj2.a(gj2Var, zvVar.a, lw5Var);
                        hj2VarB = gj2Var.b();
                        gh8.a = hj2VarB;
                    }
                    hj2 hj2Var = hj2VarB;
                    zn1 zn1Var = ws0.a;
                    li2.a(hj2Var, null, null, ((us0) z92Var.j(zn1Var)).a, z92Var, 48, 4);
                    mb6.b(ao2.B(R.string.browser_load_failed_title, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).g, z92Var, 0, 0, 131070);
                    mb6.b(ca0Var.a, null, ((us0) z92Var.j(zn1Var)).s, 0L, null, 0L, new b66(3), 0L, 0, false, 0, 0, null, z92Var, 0, 0, 261114);
                    y75.a(fx3Var.w, qt5.a, false, null, null, null, null, null, fl7.k, z92Var, 805306416, 508);
                    z92Var.p(true);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 1:
                gz4 gz4Var = (gz4) obj4;
                di4 di4Var = (di4) obj3;
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.W(1425086450);
                    String strB = gz4Var.c;
                    if (j06.o0(strB)) {
                        strB = ao2.B(R.string.reader_empty, z92Var2);
                    }
                    z92Var2.p(false);
                    mb6.b(strB, ds3.Z(ys7.b(qt5.a, ys7.a(z92Var2), true), 0.0f, 0.0f, 0.0f, 48.0f, 7), 0L, vp2.t(di4Var.g(), 4294967296L), null, 0L, null, vp2.t(di4Var.g() * 1.55f, 4294967296L), 0, false, 0, 0, null, z92Var2, 0, 0, 260076);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            case 2:
                lw3 lw3Var = (lw3) obj4;
                xk4 xk4Var = (xk4) obj3;
                ik1 ik1Var = (ik1) obj;
                String str = (String) obj2;
                ik1Var.getClass();
                str.getClass();
                Uri uri = ik1Var.a;
                String str2 = ik1Var.b;
                xk4Var.getClass();
                yk4 yk4Var = xk4Var.b;
                String string = uri.toString();
                string.getClass();
                yk4Var.getClass();
                if (!q06.c0(string, "content://", false)) {
                    lw.n("Only content-provider PDF URIs are supported.");
                    return null;
                }
                jl4 jl4Var = new jl4(string, str2, j06.J0(500, str));
                ConcurrentHashMap concurrentHashMap = yk4Var.a;
                if (concurrentHashMap.size() >= 8) {
                    concurrentHashMap.clear();
                }
                String string2 = UUID.randomUUID().toString();
                concurrentHashMap.put(string2, jl4Var);
                string2.getClass();
                lw3.a(lw3Var, new sk4(string2));
                return nm6Var;
            case 3:
                ((Integer) obj2).getClass();
                x8.i((m9) obj4, (k82) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case 4:
                ((Integer) obj2).getClass();
                x8.h((y8) obj4, (o82) obj3, (z92) obj, hw2.z(9));
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                x8.a((z72) obj4, (e9) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                s58.a((z72) obj4, (ha) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ne neVar = (ne) obj3;
                int iIntValue3 = ((Integer) obj).intValue();
                nm5 nm5Var = (nm5) obj2;
                if (!((om5) obj4).b.b(nm5Var.f)) {
                    neVar.h(iIntValue3, nm5Var);
                    neVar.q.l(nm6Var);
                }
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                t68.b((lq3) obj4, (o82) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case lo8.a /* 9 */:
                ((Integer) obj2).getClass();
                ((hq3) obj4).l((mv0) obj3, (z92) obj, hw2.z(7));
                return nm6Var;
            case lo8.b /* 10 */:
                ((Integer) obj2).getClass();
                y98.a((h80) obj4, (mv0) obj3, (z92) obj, hw2.z(49));
                return nm6Var;
            case 11:
                ((Integer) obj2).getClass();
                rk7.d((s80) obj4, (z01) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case lo8.c /* 12 */:
                q90 q90Var = (q90) obj4;
                fx3 fx3Var2 = (fx3) obj3;
                z92 z92Var3 = (z92) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (z92Var3.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uc0.s(q90Var.d, fx3Var2, z92Var3, 0);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
            case 13:
                z72 z72Var = (z72) obj4;
                q90 q90Var2 = (q90) obj3;
                z92 z92Var4 = (z92) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (z92Var4.N(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ym7.a(z72Var, he.n0(iq3Var, "site_protection"), false, null, null, ds3.e0(-1140688497, new lb0(q90Var2, (byte) 1), z92Var4), z92Var4, 1572912, 60);
                } else {
                    z92Var4.Q();
                }
                return nm6Var;
            case 14:
                m46 m46Var = (m46) obj4;
                q90 q90Var3 = (q90) obj3;
                z92 z92Var5 = (z92) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (z92Var5.N(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    h55 h55Var = m46Var.l;
                    hj2 hj2VarA = (h55Var == null || h55Var.b) ? kt7.a() : lb8.j();
                    h55 h55Var2 = m46Var.l;
                    if (h55Var2 == null || h55Var2.b) {
                        if (q90Var3.h == 0) {
                            i = 1286871113;
                            i2 = R.string.browser_protection_on;
                        } else {
                            z92Var5.W(1286873139);
                            int i4 = q90Var3.h;
                            strV = ao2.v(R.plurals.browser_trackers_blocked, i4, new Object[]{Integer.valueOf(i4)}, z92Var5);
                            z92Var5.p(false);
                        }
                        li2.a(hj2VarA, strV, null, 0L, z92Var5, 0, 12);
                    } else {
                        i = 1286868138;
                        i2 = R.string.browser_protection_off;
                    }
                    strV = l8.h(z92Var5, i, i2, z92Var5, false);
                    li2.a(hj2VarA, strV, null, 0L, z92Var5, 0, 12);
                } else {
                    z92Var5.Q();
                }
                return nm6Var;
            case xb8.e /* 15 */:
                zs5 zs5Var = (zs5) obj4;
                String str3 = (String) obj3;
                z92 z92Var6 = (z92) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (z92Var6.N(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    mb6.b(ao2.C(R.string.browser_site_permission_body, new Object[]{zs5Var.b, str3}, z92Var6), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var6, 0, 0, 262142);
                } else {
                    z92Var6.Q();
                }
                return nm6Var;
            case 16:
                ((Integer) obj2).getClass();
                uc0.B((x90) obj4, (z72) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case 17:
                ((Integer) obj2).getClass();
                ((b11) obj4).a((a11) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case 18:
                ((Integer) obj2).getClass();
                ((y91) obj4).a((oz5) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case 19:
                ((Integer) obj2).getClass();
                ((ib1) obj4).a((ks5) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case 20:
                n66 n66Var = (n66) obj4;
                z66 z66Var = (z66) obj3;
                z92 z92Var7 = (z92) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (z92Var7.N(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    boolean zF = z92Var7.f(n66Var);
                    Object objK = z92Var7.K();
                    if (zF || objK == dx0.a) {
                        objK = zv5.b(new n8(0, n66Var, n66.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0, (byte) 19));
                        z92Var7.g0(objK);
                    }
                    qb1.a(z66Var, (m66) ((uy5) objK).getValue(), z92Var7, 0);
                } else {
                    z92Var7.Q();
                }
                return nm6Var;
            case 21:
                ((Integer) obj2).getClass();
                qb1.a((z66) obj4, (m66) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case 22:
                lh1 lh1Var = (lh1) obj4;
                pv3 pv3Var = (pv3) obj3;
                z92 z92Var8 = (z92) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (z92Var8.N(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    lh1Var.q.f(pv3Var, z92Var8, 0);
                } else {
                    z92Var8.Q();
                }
                return nm6Var;
            case 23:
                ((Integer) obj2).getClass();
                om7.b((z72) obj4, (zw1) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case 24:
                v35 v35Var = (v35) obj4;
                eu5 eu5Var = (eu5) obj3;
                int iIntValue10 = ((Integer) obj).intValue();
                if (obj2 instanceof mw0) {
                    v35Var.f.b((mw0) obj2);
                } else if (!(obj2 instanceof o65)) {
                    if (obj2 instanceof ea2) {
                        ds3.g0(eu5Var, iIntValue10, obj2);
                        v35Var.e((ea2) obj2);
                    } else if (obj2 instanceof s05) {
                        ds3.g0(eu5Var, iIntValue10, obj2);
                        ((s05) obj2).c();
                    }
                }
                return nm6Var;
            case 25:
                ((Integer) obj2).getClass();
                xf2.l(hw2.z(49), (k82) obj4, (z92) obj, (lq3) obj3);
                return nm6Var;
            case 26:
                ((Integer) obj2).getClass();
                xf2.k((hj2) obj4, (String) obj3, (z92) obj, hw2.z(1));
                return nm6Var;
            case 27:
                ad2 ad2Var = (ad2) obj4;
                ow owVar = (ow) obj3;
                wc1 wc1Var = (wc1) obj;
                tz0 tz0Var = (tz0) obj2;
                if (tz0.h(tz0Var.a) == Integer.MAX_VALUE) {
                    ul2.a("LazyVerticalGrid's width should be bound by parent.");
                }
                int iH = tz0.h(tz0Var.a);
                int[] iArrI1 = is0.i1(ad2Var.a(wc1Var, iH, wc1Var.B0(owVar.b())));
                int[] iArr = new int[iArrI1.length];
                owVar.c0(wc1Var, iH, iArrI1, p53.k, iArr);
                return new ba1(iArrI1, iArr, (byte) 26);
            case 28:
                ((Integer) obj2).getClass();
                pj6.M((lv) obj4, (mv0) obj3, (z92) obj, hw2.z(57));
                return nm6Var;
            default:
                pv3 pv3Var2 = (pv3) obj4;
                mv0 mv0Var = (mv0) obj3;
                z92 z92Var9 = (z92) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (z92Var9.N(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    b91.g(new rx4[]{oh3.a.a(pv3Var2), ch3.a.a(pv3Var2), gh3.a.a(pv3Var2)}, mv0Var, z92Var9, 8);
                } else {
                    z92Var9.Q();
                }
                return nm6Var;
        }
    }

    public /* synthetic */ wa0(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }
}
