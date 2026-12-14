package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import com.google.ai.edge.litertlm.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ik3 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ ik3(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    /* JADX WARN: Code duplicated, block: B:285:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e2 A[Catch: all -> 0x00ff, LOOP:0: B:23:0x00ad->B:33:0x00e2, LOOP_END, TryCatch #0 {, blocks: (B:20:0x0098, B:23:0x00ad, B:25:0x00bd, B:27:0x00c9, B:29:0x00d2, B:30:0x00da, B:33:0x00e2, B:34:0x00e5, B:36:0x00eb, B:38:0x00f1), top: B:283:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01c1  */
    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        boolean zI;
        int i;
        int i2;
        switch (this.k) {
            case 0:
                lv lvVar = (lv) this.l;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zy1 zy1Var = qt5.c;
                    am3 am3VarC = g70.c(lr0.p, false);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, zy1Var);
                    xw0.c.getClass();
                    xx0 xx0Var = i63.c0;
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(wz7.p, z92Var, am3VarC);
                    qu2.M(wz7.o, z92Var, zl4VarL);
                    qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
                    qu2.F(z92Var);
                    qu2.M(wz7.n, z92Var, lq3VarD0);
                    boolean z = lvVar.b;
                    hv hvVar = lvVar.c;
                    if (z && !qp2.o(hvVar, cv.a)) {
                        jr jrVar = lvVar.h;
                        if (jrVar == jr.n) {
                            z92Var.W(-637441584);
                            mb6.b("Browser reset could not be completed.", null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 6, 0, 262142);
                            z92Var.p(false);
                        } else if (jrVar == jr.l || jrVar == jr.m) {
                            z92Var.W(-637435652);
                            mb6.b("Resetting AI Browser. Android will close the app.", null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 6, 0, 262142);
                            z92Var.p(false);
                        } else if (qp2.o(hvVar, zu.a)) {
                            z92Var.W(-637431814);
                            mb6.b("Browser lock is unavailable. Reset is required.", null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 6, 0, 262142);
                            z92Var.p(false);
                        } else if (qp2.o(hvVar, ev.a)) {
                            z92Var.W(-637427729);
                            mb6.b("Browser reset confirmation required.", null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 6, 0, 262142);
                            z92Var.p(false);
                        } else if (lvVar.b()) {
                            z92Var.W(-637424907);
                            mb6.b("AI Browser", null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 6, 0, 262142);
                            z92Var.p(false);
                        } else {
                            z92Var.W(-637423488);
                            mb6.b("AI Browser is locked.", null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 6, 0, 262142);
                            z92Var.p(false);
                        }
                    } else {
                        z92Var.W(-637444578);
                        ou4.a(null, 0L, 0.0f, 0L, 0, 0.0f, z92Var, 0, 63);
                        z92Var.p(false);
                    }
                    z92Var.p(true);
                } else {
                    z92Var.Q();
                }
                return nm6.a;
            case 1:
                Bitmap bitmap = (Bitmap) this.l;
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    iq3 iq3Var = iq3.k;
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
                    int iHashCode2 = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL2 = z92Var2.l();
                    lq3 lq3VarD1 = he.d0(z92Var2, iq3Var);
                    xw0.c.getClass();
                    xx0 xx0Var2 = i63.c0;
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(xx0Var2);
                    } else {
                        z92Var2.j0();
                    }
                    tv0 tv0Var = wz7.p;
                    qu2.M(tv0Var, z92Var2, gt0VarA);
                    tv0 tv0Var2 = wz7.o;
                    qu2.M(tv0Var2, z92Var2, zl4VarL2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    tv0 tv0Var3 = wz7.q;
                    qu2.M(tv0Var3, z92Var2, numValueOf);
                    qu2.F(z92Var2);
                    tv0 tv0Var4 = wz7.n;
                    qu2.M(tv0Var4, z92Var2, lq3VarD1);
                    mb6.b(ao2.B(R.string.browser_tools_qr_description, z92Var2), ds3.Z(iq3Var, 0.0f, 0.0f, 0.0f, 16.0f, 7), ((us0) z92Var2.j(ws0.a)).s, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 48, 0, 262136);
                    lq3 lq3VarW = ds3.W(y75.n(qt5.a, ps0.c, rl3.L), 16.0f);
                    am3 am3VarC2 = g70.c(lr0.p, false);
                    int iHashCode3 = Long.hashCode(z92Var2.T);
                    zl4 zl4VarL3 = z92Var2.l();
                    lq3 lq3VarD2 = he.d0(z92Var2, lq3VarW);
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(xx0Var2);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(tv0Var, z92Var2, am3VarC2);
                    qu2.M(tv0Var2, z92Var2, zl4VarL3);
                    ps4.t(iHashCode3, z92Var2, tv0Var3, z92Var2);
                    qu2.M(tv0Var4, z92Var2, lq3VarD2);
                    bl8.b(new xf(bitmap), ao2.B(R.string.browser_tools_qr_image, z92Var2), qt5.h(iq3Var, 256.0f), z92Var2, 384, 248);
                    z92Var2.p(true);
                    z92Var2.p(true);
                } else {
                    z92Var2.Q();
                }
                return nm6.a;
            case 2:
                af5 af5Var = (af5) this.l;
                qp2.U(af5Var.S0(), null, null, new u1(af5Var, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), null), 3);
                return Boolean.TRUE;
            case 3:
                e9 e9Var = (e9) this.l;
                m9 m9Var = (m9) obj;
                String str = (String) obj2;
                m9Var.getClass();
                str.getClass();
                e9Var.f(m9Var);
                e9Var.h(str);
                e9Var.g();
                return nm6.a;
            case 4:
                b35 b35Var = (b35) this.l;
                c15 c15VarD = wm7.d((RectF) obj);
                c15 c15VarD2 = wm7.d((RectF) obj2);
                switch (b35Var.a) {
                    case 4:
                        zI = c15VarD.i(c15VarD2);
                        break;
                    default:
                        zI = c15VarD2.a(c15VarD.d());
                        break;
                }
                return Boolean.valueOf(zI);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                JsPromptResult jsPromptResult = (JsPromptResult) this.l;
                String str2 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    jsPromptResult.confirm(str2);
                } else {
                    jsPromptResult.cancel();
                }
                return nm6.a;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                JsResult jsResult = (JsResult) this.l;
                if (((Boolean) obj).booleanValue()) {
                    jsResult.confirm();
                } else {
                    jsResult.cancel();
                }
                return nm6.a;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                c88.a((ct[]) this.l, (z92) obj, hw2.z(1));
                return nm6.a;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                t75.e((rr) this.l, (z92) obj, hw2.z(1));
                return nm6.a;
            case lo8.a /* 9 */:
                ((Integer) obj2).getClass();
                t75.j((wt) this.l, (z92) obj, hw2.z(49));
                return nm6.a;
            case lo8.b /* 10 */:
                hi3 hi3Var = (hi3) this.l;
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    int iOrdinal = hi3Var.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.lock_setup;
                    } else if (iOrdinal == 1) {
                        i = R.string.lock_change;
                    } else {
                        if (iOrdinal != 2) {
                            bv1.p();
                            return null;
                        }
                        i = R.string.lock_disable;
                    }
                    String strB = ao2.B(i, z92Var3);
                    iq3 iq3Var2 = iq3.k;
                    Object objK = z92Var3.K();
                    if (objK == dx0.a) {
                        objK = new w1((byte) 26);
                        z92Var3.g0(objK);
                    }
                    mb6.b(strB, jm5.a(iq3Var2, false, (k82) objK), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var3, 0, 0, 262140);
                } else {
                    z92Var3.Q();
                }
                return nm6.a;
            case 11:
                xu xuVar = (xu) this.l;
                z92 z92Var4 = (z92) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (z92Var4.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    int iOrdinal2 = xuVar.ordinal();
                    if (iOrdinal2 == 0) {
                        i2 = R.string.lock_immediate;
                    } else if (iOrdinal2 == 1) {
                        i2 = R.string.lock_one_minute;
                    } else if (iOrdinal2 == 2) {
                        i2 = R.string.lock_five_minutes;
                    } else {
                        if (iOrdinal2 != 3) {
                            bv1.p();
                            return null;
                        }
                        i2 = R.string.lock_fifteen_minutes;
                    }
                    mb6.b(ao2.B(i2, z92Var4), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var4, 0, 0, 262142);
                } else {
                    z92Var4.Q();
                }
                return nm6.a;
            case lo8.c /* 12 */:
                Long l = (Long) obj2;
                if (dm5.a((bm5) this.l, l.longValue())) {
                    return l;
                }
                return null;
            case 13:
                ((Integer) obj2).getClass();
                rk7.c((s80) this.l, (z92) obj, hw2.z(1));
                return nm6.a;
            case 14:
                wc0 wc0Var = (wc0) this.l;
                z92 z92Var5 = (z92) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (z92Var5.N(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    hj2 hj2VarB = jm7.a;
                    if (hj2VarB == null) {
                        gj2 gj2Var = new gj2("Outlined.PushPin", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i3 = dq6.a;
                        lw5 lw5Var = new lw5(ps0.b);
                        zv zvVar = new zv((byte) 2);
                        zvVar.i(14.0f, 4.0f);
                        zvVar.m(5.0f);
                        zvVar.d(0.0f, 1.12f, 0.37f, 2.16f, 1.0f, 3.0f);
                        zvVar.e(9.0f);
                        zvVar.d(0.65f, -0.86f, 1.0f, -1.9f, 1.0f, -3.0f);
                        zvVar.l(4.0f);
                        zvVar.e(14.0f);
                        zvVar.i(17.0f, 2.0f);
                        zvVar.e(7.0f);
                        zvVar.c(6.45f, 2.0f, 6.0f, 2.45f, 6.0f, 3.0f);
                        zvVar.d(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        zvVar.d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
                        zvVar.h(1.0f, 0.0f);
                        zvVar.m(5.0f);
                        zvVar.d(0.0f, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
                        zvVar.m(2.0f);
                        zvVar.f(5.97f);
                        zvVar.m(7.0f);
                        zvVar.h(1.0f, 1.0f);
                        zvVar.h(1.0f, -1.0f);
                        zvVar.m(-7.0f);
                        zvVar.e(19.0f);
                        zvVar.m(-2.0f);
                        zvVar.d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
                        zvVar.d(-1.66f, 0.0f, -3.0f, -1.34f, -3.0f, -3.0f);
                        zvVar.l(4.0f);
                        zvVar.h(1.0f, 0.0f);
                        zvVar.d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
                        zvVar.d(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                        zvVar.c(18.0f, 2.45f, 17.55f, 2.0f, 17.0f, 2.0f);
                        zvVar.g(17.0f, 2.0f);
                        zvVar.b();
                        gj2.a(gj2Var, zvVar.a, lw5Var);
                        hj2VarB = gj2Var.b();
                        jm7.a = hj2VarB;
                    }
                    li2.a(hj2VarB, ao2.B(wc0Var.f ? R.string.browser_unpin : R.string.browser_pin, z92Var5), null, 0L, z92Var5, 0, 12);
                } else {
                    z92Var5.Q();
                }
                return nm6.a;
            case xb8.e /* 15 */:
                ((Integer) obj2).getClass();
                uc0.d((uk) this.l, (z92) obj, hw2.z(1));
                return nm6.a;
            case 16:
                av5 av5Var = (av5) this.l;
                z92 z92Var6 = (z92) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (z92Var6.N(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    et2.g(av5Var, null, null, z92Var6, 0);
                } else {
                    z92Var6.Q();
                }
                return nm6.a;
            case 17:
                ((Integer) obj2).getClass();
                pj6.N((y96) this.l, (z92) obj, hw2.z(1));
                return nm6.a;
            case 18:
                u66 u66Var = (u66) this.l;
                z92 z92Var7 = (z92) obj;
                ((Integer) obj2).getClass();
                z92Var7.W(666084174);
                String str3 = u66Var.b;
                z92Var7.p(false);
                return str3;
            case 19:
                ((Integer) obj2).getClass();
                ((kh1) this.l).a(hw2.z(1), (z92) obj);
                return nm6.a;
            case 20:
                z92 z92Var8 = (z92) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (z92Var8.N(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    throw null;
                }
                z92Var8.Q();
                return nm6.a;
            case 21:
                ft6 ft6Var = (ft6) this.l;
                te2 te2Var = (te2) obj;
                te2 te2Var2 = (te2) obj2;
                te2Var.getClass();
                te2Var2.getClass();
                if (qk8.a(ft6Var, te2Var.a, ng3.l)) {
                    te2Var.a = ft6Var;
                    te2Var.b.B(ft6Var);
                }
                if (qk8.a(ft6Var, te2Var2.a, ng3.m)) {
                    te2Var2.a = ft6Var;
                    te2Var2.b.B(ft6Var);
                }
                return nm6.a;
            case 22:
                hf2 hf2Var = (hf2) this.l;
                z92 z92Var9 = (z92) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (z92Var9.N(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    iq3 iq3Var3 = iq3.k;
                    la5 la5VarA = ka5.a(ds3.a, lr0.u, z92Var9, 0);
                    int iHashCode4 = Long.hashCode(z92Var9.T);
                    zl4 zl4VarL4 = z92Var9.l();
                    lq3 lq3VarD3 = he.d0(z92Var9, iq3Var3);
                    xw0.c.getClass();
                    xx0 xx0Var3 = i63.c0;
                    z92Var9.Z();
                    if (z92Var9.S) {
                        z92Var9.k(xx0Var3);
                    } else {
                        z92Var9.j0();
                    }
                    qu2.M(wz7.p, z92Var9, la5VarA);
                    qu2.M(wz7.o, z92Var9, zl4VarL4);
                    qu2.M(wz7.q, z92Var9, Integer.valueOf(iHashCode4));
                    qu2.F(z92Var9);
                    qu2.M(wz7.n, z92Var9, lq3VarD3);
                    ym7.a(hf2Var.c, null, false, null, null, y75.m, z92Var9, 1572864, 62);
                    ym7.a(hf2Var.d, null, false, null, null, y75.n, z92Var9, 1572864, 62);
                    z92Var9.p(true);
                } else {
                    z92Var9.Q();
                }
                return nm6.a;
            case 23:
                ((i76) this.l).e(((c34) obj2).a);
                return nm6.a;
            case 24:
                ((Integer) obj2).getClass();
                ((np3) this.l).a(hw2.z(1), (z92) obj);
                return nm6.a;
            case 25:
                yq5 yq5Var = yq5.m;
                yq5 yq5Var2 = yq5.l;
                xq5 xq5Var = (xq5) this.l;
                eo2 eo2Var = (eo2) obj;
                float fG = tz0.g(((tz0) obj2).a);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                yq5 yq5Var3 = yq5.k;
                linkedHashMap.put(yq5Var3, Float.valueOf(fG));
                float f = fG / 2.0f;
                if (((int) (eo2Var.a & 4294967295L)) > f) {
                    linkedHashMap.put(yq5Var, Float.valueOf(f));
                }
                int i4 = (int) (eo2Var.a & 4294967295L);
                if (i4 != 0) {
                    linkedHashMap.put(yq5Var2, Float.valueOf(Math.max(0.0f, fG - i4)));
                }
                yk3 yk3Var = new yk3(linkedHashMap);
                int iOrdinal3 = ((yq5) xq5Var.c.h.getValue()).ordinal();
                if (iOrdinal3 == 0) {
                    yq5Var2 = yq5Var3;
                } else if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        bv1.p();
                        return null;
                    }
                    if (!linkedHashMap.containsKey(yq5Var)) {
                        yq5Var = linkedHashMap.containsKey(yq5Var2) ? yq5Var2 : yq5Var3;
                    }
                    yq5Var2 = yq5Var;
                } else if (!linkedHashMap.containsKey(yq5Var2)) {
                    yq5Var2 = yq5Var3;
                }
                return new gh4(yk3Var, yq5Var2);
            case 26:
                qk5 qk5Var = (qk5) this.l;
                jk5 jk5Var = (jk5) obj;
                ((Boolean) obj2).getClass();
                return qk5Var.c ? jk5Var.e(jk5Var.f.a.a.l.length(), 0) : jk5Var.e(0, jk5Var.f.a.a.l.length());
            case 27:
                os3 os3Var = (os3) this.l;
                Set set = (Set) obj;
                m15 m15Var = new m15();
                synchronized (os3Var.a) {
                    du3 du3Var = os3Var.b;
                    p6 p6Var = new p6(set, os3Var, m15Var, (byte) 21);
                    pj6.S(1, p6Var);
                    Object[] objArr = du3Var.b;
                    long[] jArr = du3Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8 - ((~(i5 - length)) >>> 31);
                                for (int i7 = 0; i7 < i6; i7++) {
                                    if ((255 & j) < 128) {
                                        p6Var.A(objArr[(i5 << 3) + i7]);
                                    }
                                    j >>= 8;
                                }
                                if (i6 == 8) {
                                    if (i5 != length) {
                                        i5++;
                                    }
                                }
                            } else if (i5 != length) {
                                i5++;
                            }
                        }
                    }
                    List list = (List) m15Var.k;
                    if (list != null) {
                        int size = list.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            ((dn5) list.get(i8)).l(nm6.a);
                        }
                    }
                }
                return nm6.a;
            case 28:
                i24 i24Var = (i24) this.l;
                z92 z92Var10 = (z92) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (z92Var10.N(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    mb6.b(i24Var.b, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var10, 0, 0, 262142);
                } else {
                    z92Var10.Q();
                }
                return nm6.a;
            default:
                i8 i8Var = (i8) this.l;
                z72 z72Var = (z72) obj2;
                ((k82) obj).getClass();
                z72Var.getClass();
                Boolean bool = (Boolean) i8Var.l.a();
                bool.getClass();
                if (!bool.booleanValue()) {
                    z72Var.a();
                }
                return new zf();
        }
    }

    public /* synthetic */ ik3(Object obj, int i, byte b) {
        this.k = b;
        this.l = obj;
    }
}
