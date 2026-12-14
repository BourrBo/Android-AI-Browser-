package com.aibrowser.runtime;

import android.app.RemoteAction;
import android.view.inputmethod.BaseInputConnection;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p73 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ p73(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() throws IOException {
        int iR0;
        gh4 gh4Var;
        gh4 gh4Var2;
        byte b = this.k;
        Object obj = null;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return Integer.valueOf(((u73) ((d83) obj2).e.getValue()).m);
            case 1:
                return new BaseInputConnection(((vc3) obj2).a, false);
            case 2:
                ((qp3) obj2).o.a();
                return nm6Var;
            case 3:
                nq3 nq3Var = (nq3) obj2;
                nq3Var.f = false;
                HashSet hashSet = new HashSet();
                tt3 tt3Var = nq3Var.d;
                if (tt3Var != null) {
                    Object[] objArr = tt3Var.a;
                    int i = tt3Var.b;
                    for (int i2 = 0; i2 < i; i2++) {
                        i63 i63Var = (i63) objArr[i2];
                        tt3 tt3Var2 = nq3Var.e;
                        if (tt3Var2 == null) {
                            tt3Var2 = new tt3();
                            nq3Var.e = tt3Var2;
                        }
                        mq3 mq3Var = (mq3) tt3Var2.g(i2);
                        kq3 kq3Var = i63Var.P.f;
                        if (kq3Var.x) {
                            nq3.b(kq3Var, mq3Var);
                        }
                    }
                    tt3Var.d();
                    tt3 tt3Var3 = nq3Var.e;
                    if (tt3Var3 != null) {
                        tt3Var3.d();
                    }
                }
                tt3 tt3Var4 = nq3Var.b;
                if (tt3Var4 != null) {
                    Object[] objArr2 = tt3Var4.a;
                    int i3 = tt3Var4.b;
                    for (int i4 = 0; i4 < i3; i4++) {
                        m10 m10Var = (m10) objArr2[i4];
                        tt3 tt3Var5 = nq3Var.c;
                        if (tt3Var5 == null) {
                            tt3Var5 = new tt3();
                            nq3Var.c = tt3Var5;
                        }
                        mq3 mq3Var2 = (mq3) tt3Var5.g(i4);
                        if (m10Var.x) {
                            nq3.b(m10Var, mq3Var2);
                        }
                    }
                    tt3Var4.d();
                    tt3 tt3Var6 = nq3Var.c;
                    if (tt3Var6 != null) {
                        tt3Var6.d();
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((m10) it.next()).g1();
                }
                return nm6Var;
            case 4:
                ArrayList arrayList = (ArrayList) ((s00) obj2).e;
                if (!arrayList.isEmpty()) {
                    Object obj3 = arrayList.get(0);
                    float fB = ((jh4) obj3).a.b();
                    int i5 = 1;
                    int size = arrayList.size() - 1;
                    if (1 <= size) {
                        while (true) {
                            Object obj4 = arrayList.get(i5);
                            float fB2 = ((jh4) obj4).a.b();
                            if (Float.compare(fB, fB2) < 0) {
                                obj3 = obj4;
                                fB = fB2;
                            }
                            if (i5 != size) {
                                i5++;
                            }
                        }
                    }
                    obj = obj3;
                }
                jh4 jh4Var = (jh4) obj;
                return Float.valueOf(jh4Var != null ? jh4Var.a.b() : 0.0f);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ef4 ef4Var = (ef4) is0.F0(((g02) ((yf) ((ss3) obj2).b.l).m).b());
                if (ef4Var == null || !(ef4Var instanceof af4)) {
                    return null;
                }
                af4 af4Var = (af4) ef4Var;
                if (af4Var.a == ng3.k) {
                    return af4Var;
                }
                return null;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((bl) obj2).a();
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return (vz4) ((zz4) obj2).a.e.getValue();
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return "Unexpected end of input: yet to parse ".concat(((n14) obj2).b());
            case lo8.a /* 9 */:
                try {
                    ((g84) obj2).a(il7.a());
                    break;
                } catch (Throwable unused) {
                }
                return nm6Var;
            case lo8.b /* 10 */:
                return new xj0((sj0) ((s6) obj2).a());
            case 11:
                InputStream inputStreamOpen = ((m44) obj2).a.getAssets().open("models/qwen3_0.6b_nothink_q4_block32_ekv1280.litertlm");
                inputStreamOpen.getClass();
                return inputStreamOpen;
            case lo8.c /* 12 */:
                ((sb3) obj2).l.B(nm6Var);
                return nm6Var;
            case 13:
                return l8.j(new StringBuilder("Unexpected end of input: yet to parse '"), ((ym4) obj2).a, '\'');
            case 14:
                np4 np4Var = (np4) obj2;
                pn5 pn5VarK = hq2.k("kotlinx.serialization.Polymorphic", lp4.b, new nn5[0], new rm1(np4Var, (byte) 24));
                gy2 gy2Var = np4Var.a;
                gy2Var.getClass();
                return new y01(pn5VarK, gy2Var);
            case xb8.e /* 15 */:
                return Boolean.valueOf(cq4.m((cq4) obj2));
            case 16:
                j55 j55Var = (j55) obj2;
                ClassLoader classLoader = j55Var.m;
                ty1 ty1Var = j55Var.n;
                Enumeration<URL> resources = classLoader.getResources("");
                resources.getClass();
                ArrayList<URL> list = Collections.list(resources);
                list.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (URL url : list) {
                    url.getClass();
                    if (qp2.o(url.getProtocol(), "file")) {
                        String str = pj4.l;
                        gh4Var2 = new gh4(ty1Var, zs8.G0(new File(url.toURI())));
                    } else {
                        gh4Var2 = null;
                    }
                    if (gh4Var2 != null) {
                        arrayList2.add(gh4Var2);
                    }
                }
                Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                resources2.getClass();
                ArrayList<URL> list2 = Collections.list(resources2);
                list2.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (URL url2 : list2) {
                    url2.getClass();
                    String string = url2.toString();
                    string.getClass();
                    if (q06.c0(string, "jar:file:", false) && (iR0 = j06.r0(string, "!", 0, 6)) != -1) {
                        String str2 = pj4.l;
                        gh4Var = new gh4(gc8.d(zs8.G0(new File(URI.create(string.substring(4, iR0)))), ty1Var, new ov3((byte) 26)), j55.p);
                    } else {
                        gh4Var = null;
                    }
                    if (gh4Var != null) {
                        arrayList3.add(gh4Var);
                    }
                }
                return is0.T0(arrayList2, arrayList3);
            case 17:
                return ((a03) ((ArrayList) obj2).get(0)).J();
            case 18:
                xp5 xp5Var = (xp5) obj2;
                hi4 hi4Var = xp5Var.m;
                if (((kt5) hi4Var.getValue()).a == 9205357640488583168L || kt5.e(((kt5) hi4Var.getValue()).a)) {
                    return null;
                }
                return xp5Var.k.b(((kt5) hi4Var.getValue()).a);
            case 19:
                return ((xq5) obj2).b;
            case 20:
                ((xu5) obj2).a();
                return Boolean.TRUE;
            case 21:
                h66 h66Var = (h66) obj2;
                h66Var.K = null;
                hw2.q(h66Var);
                ip2.y(h66Var);
                t60.D(h66Var);
                return Boolean.TRUE;
            case 22:
                s58.b(((RemoteAction) obj2).getActionIntent());
                return nm6Var;
            case 23:
                return ((m76) obj2).k;
            case 24:
                f76 f76Var = (f76) obj2;
                return new eo2(g86.a(f76Var.b, f76Var.d, f76Var.e));
            case 25:
                g96 g96Var = (g96) obj2;
                return new c34(r68.a(g96Var.A, g96Var.B, g96Var.C, ((eo2) g96Var.E.getValue()).a));
            case 26:
                ((fq6) obj2).s.setValue(nm6Var);
                return nm6Var;
            case 27:
                ((z72) ((m15) obj2).k).a();
                return nm6Var;
            default:
                os5 os5Var = (os5) obj2;
                ms6 ms6Var = (ms6) os5Var.a;
                if (ms6Var == null) {
                    return new ps6();
                }
                String str3 = (String) os5Var.b;
                LinkedHashMap linkedHashMap = ms6Var.a;
                Object ps6Var = linkedHashMap.get(str3);
                if (ps6Var == null) {
                    ps6Var = new ps6();
                    linkedHashMap.put(str3, ps6Var);
                }
                return (ps6) ((gs6) ps6Var);
        }
    }
}
