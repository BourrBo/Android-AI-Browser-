package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;
import java.text.DateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z50 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ z50(bv3 bv3Var, av3 av3Var) {
        this.k = (byte) 13;
        this.l = bv3Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        z92 z92Var;
        int i;
        int i2;
        byte b = this.k;
        wz7 wz7Var = dx0.a;
        xx0 xx0Var = i63.c0;
        boolean z = true;
        nm6 nm6Var = nm6.a;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                o50 o50Var = (o50) obj4;
                z92 z92Var2 = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var2.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    zy1 zy1Var = qt5.a;
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 48);
                    int iHashCode = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL = z92Var2.l();
                    lq3 lq3VarD0 = he.d0(z92Var2, zy1Var);
                    xw0.c.getClass();
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(xx0Var);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(wz7.p, z92Var2, gt0VarA);
                    qu2.M(wz7.o, z92Var2, zl4VarL);
                    qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
                    qu2.F(z92Var2);
                    qu2.M(wz7.n, z92Var2, lq3VarD0);
                    mb6.b(o50Var.c, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, z92Var2, 0, 24960, 241662);
                    mb6.b(o50Var.b, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((zk6) z92Var2.j(bl6.a)).l, z92Var2, 0, 24960, 110590);
                    z92Var2.p(true);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            case 1:
                w80 w80Var = (w80) obj4;
                z92 z92Var3 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (z92Var3.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uc0.y(w80Var, qt5.a, null, z92Var3, 48, 4);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
            case 2:
                af2 af2Var = (af2) obj4;
                z92 z92Var4 = (z92) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var4.N(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    zy1 zy1Var2 = qt5.a;
                    gt0 gt0VarA2 = et0.a(ds3.c, lr0.x, z92Var4, 48);
                    int iHashCode2 = Long.hashCode(z92Var4.T);
                    zl4 zl4VarL2 = z92Var4.l();
                    lq3 lq3VarD1 = he.d0(z92Var4, zy1Var2);
                    xw0.c.getClass();
                    z92Var4.Z();
                    if (z92Var4.S) {
                        z92Var4.k(xx0Var);
                    } else {
                        z92Var4.j0();
                    }
                    qu2.M(wz7.p, z92Var4, gt0VarA2);
                    qu2.M(wz7.o, z92Var4, zl4VarL2);
                    qu2.M(wz7.q, z92Var4, Integer.valueOf(iHashCode2));
                    qu2.F(z92Var4);
                    qu2.M(wz7.n, z92Var4, lq3VarD1);
                    String str = af2Var.c;
                    int i3 = af2Var.e;
                    mb6.b(str, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, z92Var4, 0, 24960, 241662);
                    String str2 = af2Var.b;
                    zn1 zn1Var = bl6.a;
                    mb6.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, ((zk6) z92Var4.j(zn1Var)).l, z92Var4, 0, 24960, 110590);
                    String str3 = DateFormat.getDateTimeInstance().format(new Date(af2Var.d));
                    str3.getClass();
                    mb6.b(ao2.v(R.plurals.history_metadata, i3, new Object[]{str3, Integer.valueOf(i3)}, z92Var4), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var4.j(zn1Var)).o, z92Var4, 0, 0, 131070);
                    z92Var4.p(true);
                } else {
                    z92Var4.Q();
                }
                return nm6Var;
            case 3:
                c54 c54Var = (c54) obj4;
                z92 z92Var5 = (z92) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var5.N(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    lq3 lq3VarW = ds3.W(qt5.a, 14.0f);
                    gt0 gt0VarA3 = et0.a(ds3.c, lr0.x, z92Var5, 0);
                    int iHashCode3 = Long.hashCode(z92Var5.T);
                    zl4 zl4VarL3 = z92Var5.l();
                    lq3 lq3VarD2 = he.d0(z92Var5, lq3VarW);
                    xw0.c.getClass();
                    z92Var5.Z();
                    if (z92Var5.S) {
                        z92Var5.k(xx0Var);
                    } else {
                        z92Var5.j0();
                    }
                    qu2.M(wz7.p, z92Var5, gt0VarA3);
                    qu2.M(wz7.o, z92Var5, zl4VarL3);
                    qu2.M(wz7.q, z92Var5, Integer.valueOf(iHashCode3));
                    qu2.F(z92Var5);
                    qu2.M(wz7.n, z92Var5, lq3VarD2);
                    String str4 = c54Var.b;
                    zn1 zn1Var2 = bl6.a;
                    mb6.b(str4, null, 0L, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((zk6) z92Var5.j(zn1Var2)).i, z92Var5, 0, 24576, 114686);
                    mb6.b(c54Var.c, null, 0L, 0L, null, 0L, null, 0L, 0, false, 1, 0, ((zk6) z92Var5.j(zn1Var2)).o, z92Var5, 0, 24576, 114686);
                    z92Var5.p(true);
                } else {
                    z92Var5.Q();
                }
                return nm6Var;
            case 4:
                nf5 nf5Var = (nf5) obj4;
                z92 z92Var6 = (z92) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var6.N(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    mb6.b("[" + nf5Var.a + "] " + nf5Var.b, qt5.a, 0L, 0L, null, 0L, null, 0L, 0, false, 2, 0, null, z92Var6, 48, 24576, 245756);
                } else {
                    z92Var6.Q();
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                y8 y8Var = (y8) obj4;
                z92 z92Var7 = (z92) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var7.N(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    mb6.b(ao2.B(y8Var.g ? R.string.ai_chat_stop : R.string.ai_chat_send, z92Var7), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var7, 0, 0, 262142);
                } else {
                    z92Var7.Q();
                }
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ct ctVar = (ct) obj4;
                z92 z92Var8 = (z92) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var8.N(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    mb6.b(ao2.B(((Boolean) ctVar.b.getValue()).booleanValue() ? R.string.lock_hide : R.string.lock_show, z92Var8), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var8, 0, 0, 262142);
                } else {
                    z92Var8.Q();
                }
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                no5 no5Var = (no5) obj4;
                z92 z92Var9 = (z92) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var9.N(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    mb6.b(ao2.B(no5Var.a ? R.string.lock_busy : R.string.lock_save, z92Var9), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var9, 0, 0, 262142);
                } else {
                    z92Var9.Q();
                }
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                cm3 cm3Var = (cm3) obj;
                vl3 vl3Var = (vl3) obj2;
                float f = ((vk1) ((rb6) obj4).f.getValue()).k;
                int iB0 = cm3Var.B0(f);
                um4 um4VarF = vl3Var.F(uz0.e(((tz0) obj3).a, uz0.a(0, Integer.MAX_VALUE, iB0, vk1.b(f, 0.0f) ? Integer.MAX_VALUE : iB0)));
                return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new l0(um4VarF, (byte) 2));
            case lo8.a /* 9 */:
                List list = (List) obj4;
                z92 z92Var10 = (z92) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var10.N(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        uc0.D((fg4) it.next(), z92Var10, 0);
                    }
                } else {
                    z92Var10.Q();
                }
                return nm6Var;
            case lo8.b /* 10 */:
                ((rm1) obj4).A((Throwable) obj);
                return nm6Var;
            case 11:
                ((k82) obj4).A(new c34(((ap4) obj2).c));
                return nm6Var;
            case lo8.c /* 12 */:
                hf2 hf2Var = (hf2) obj4;
                z92 z92Var11 = (z92) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((hm) obj).getClass();
                if (z92Var11.N(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    xf2.j(hf2Var.g, z92Var11, 0);
                } else {
                    z92Var11.Q();
                }
                return nm6Var;
            case 13:
                bv3 bv3Var = (bv3) obj4;
                bv3.u.set(bv3Var, null);
                bv3Var.b(null);
                return nm6Var;
            case 14:
                i24 i24Var = (i24) obj4;
                z92 z92Var12 = (z92) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var12.N(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    mb6.b(ao2.B(i24Var.a == null ? R.string.ocr_choose : R.string.ocr_change, z92Var12), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var12, 0, 0, 262142);
                } else {
                    z92Var12.Q();
                }
                return nm6Var;
            case xb8.e /* 15 */:
                lf5 lf5Var = (lf5) obj4;
                z92 z92Var13 = (z92) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (z92Var13.N(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    y75.l(lf5Var.g, null, false, null, null, null, am7.c, z92Var13, 805306368, 510);
                } else {
                    z92Var13.Q();
                }
                return nm6Var;
            case 16:
                g53 g53Var = (g53) obj4;
                z92 z92Var14 = (z92) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var14.N(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    if (g53Var.a) {
                        z92Var14.W(1096279023);
                        ou4.a(qt5.h(iq3.k, 18.0f), 0L, 2.0f, 0L, 0, 0.0f, z92Var14, 390, 58);
                        z92Var = z92Var14;
                        vp2.a(z92Var, qt5.l(8.0f));
                        z92Var.p(false);
                    } else {
                        z92Var = z92Var14;
                        z92Var.W(1096439510);
                        z92Var.p(false);
                    }
                    mb6.b(ao2.B(g53Var.a ? R.string.search_pair_server_connecting : R.string.search_pair_server_scan, z92Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                } else {
                    z92Var14.Q();
                }
                return nm6Var;
            case 17:
                rl5 rl5Var = (rl5) obj4;
                lq3 lq3Var = (lq3) obj;
                z92 z92Var15 = (z92) obj2;
                ((Integer) obj3).getClass();
                z92Var15.W(-1914520728);
                wc1 wc1Var = (wc1) z92Var15.j(ay0.h);
                Object objK = z92Var15.K();
                if (objK == wz7Var) {
                    objK = ip2.A(new eo2(0L));
                    z92Var15.g0(objK);
                }
                ku3 ku3Var = (ku3) objK;
                boolean zH = z92Var15.h(rl5Var);
                Object objK2 = z92Var15.K();
                if (zH || objK2 == wz7Var) {
                    objK2 = new m73(rl5Var, ku3Var, (byte) 19);
                    z92Var15.g0(objK2);
                }
                z72 z72Var = (z72) objK2;
                boolean zF = z92Var15.f(wc1Var);
                Object objK3 = z92Var15.K();
                if (zF || objK3 == wz7Var) {
                    objK3 = new ul5(wc1Var, ku3Var, (byte) 0);
                    z92Var15.g0(objK3);
                }
                lq3 lq3VarA = ol5.a(lq3Var, z72Var, (k82) objK3);
                z92Var15.p(false);
                return lq3VarA;
            case 18:
                rt4 rt4Var = (rt4) obj4;
                z92 z92Var16 = (z92) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var16.N(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    if (rt4Var.b) {
                        i = 1758826567;
                        i2 = R.string.settings_filters_updating;
                    } else {
                        i = 1758921737;
                        i2 = R.string.settings_update_filters;
                    }
                    mb6.b(l8.h(z92Var16, i, i2, z92Var16, false), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var16, 0, 0, 262142);
                } else {
                    z92Var16.Q();
                }
                return nm6Var;
            case 19:
                d86 d86Var = (d86) obj4;
                int iIntValue15 = ((Integer) obj).intValue();
                int iIntValue16 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                bg6 bg6Var = d86Var.A;
                l76 l76VarD = zBooleanValue ? bg6Var.a.d() : bg6Var.d();
                long j = l76VarD.n;
                if (!d86Var.E || Math.min(iIntValue15, iIntValue16) < 0 || Math.max(iIntValue15, iIntValue16) > l76VarD.m.length()) {
                    z = false;
                } else {
                    int i4 = zb6.c;
                    if (iIntValue15 != ((int) (j >> 32)) || iIntValue16 != ((int) (j & 4294967295L))) {
                        long jD = fo2.d(iIntValue15, iIntValue16);
                        if (zBooleanValue || iIntValue15 == iIntValue16) {
                            d86Var.C.z(nc6.k);
                        } else {
                            d86Var.C.z(nc6.m);
                        }
                        bg6 bg6Var2 = d86Var.A;
                        if (zBooleanValue) {
                            bg6Var2.k(jD);
                        } else {
                            bg6Var2.j(jD);
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                y96 y96Var = (y96) obj4;
                lq3 lq3Var2 = (lq3) obj;
                z92 z92Var17 = (z92) obj2;
                ((Integer) obj3).getClass();
                z92Var17.W(1980580247);
                wc1 wc1Var2 = (wc1) z92Var17.j(ay0.h);
                Object objK4 = z92Var17.K();
                if (objK4 == wz7Var) {
                    objK4 = ip2.A(new eo2(0L));
                    z92Var17.g0(objK4);
                }
                ku3 ku3Var2 = (ku3) objK4;
                boolean zH2 = z92Var17.h(y96Var);
                Object objK5 = z92Var17.K();
                if (zH2 || objK5 == wz7Var) {
                    objK5 = new m73(y96Var, ku3Var2, (byte) 24);
                    z92Var17.g0(objK5);
                }
                z72 z72Var2 = (z72) objK5;
                boolean zF2 = z92Var17.f(wc1Var2);
                Object objK6 = z92Var17.K();
                if (zF2 || objK6 == wz7Var) {
                    objK6 = new ul5(wc1Var2, ku3Var2, (byte) 2);
                    z92Var17.g0(objK6);
                }
                lq3 lq3VarA2 = ol5.a(lq3Var2, z72Var2, (k82) objK6);
                z92Var17.p(false);
                return lq3VarA2;
        }
    }

    public /* synthetic */ z50(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }
}
