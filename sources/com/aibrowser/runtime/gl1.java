package com.aibrowser.runtime;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gl1 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ gl1(zb zbVar, tm1 tm1Var, c74 c74Var) {
        this.k = (byte) 1;
        this.l = zbVar;
        this.m = c74Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws UnsupportedEncodingException {
        rd3 rd3VarM;
        lv3 lv3Var;
        String strA = null;
        switch (this.k) {
            case 0:
                cl5 cl5Var = (cl5) this.l;
                h86 h86Var = (h86) this.m;
                if (((Boolean) cl5Var.A((al1) obj)).booleanValue()) {
                    return h86Var;
                }
                return null;
            case 1:
                zb zbVar = (zb) this.l;
                c74 c74Var = (c74) this.m;
                long jG = c34.g(1.0f, ((ol1) obj).a);
                oj0 oj0Var = sm1.a;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (c74Var == c74.k ? jG & 4294967295L : jG >> 32));
                ac acVar = zbVar.a;
                xb.a(acVar.m, acVar.e(fIntBitsToFloat));
                return nm6.a;
            case 2:
                ((gt3) this.l).b((mo2) this.m);
                return nm6.a;
            case 3:
                xe2 xe2Var = (xe2) this.l;
                ArrayList arrayList = (ArrayList) this.m;
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                xe2Var.b.I(va5Var, arrayList);
                return nm6.a;
            case 4:
                zf2 zf2Var = (zf2) this.l;
                hf2 hf2Var = (hf2) this.m;
                ya3 ya3Var = (ya3) obj;
                ya3Var.getClass();
                ya3.M(ya3Var, new mv0(-1859224841, true, new kf2(zf2Var, hf2Var, (byte) 0)));
                return nm6.a;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                z73 z73Var = (z73) this.l;
                s73 s73Var = (s73) this.m;
                oa oaVarB = z73Var.b(((Integer) obj).intValue());
                int i = oaVarB.l;
                List list = (List) oaVarB.m;
                ArrayList arrayList2 = new ArrayList(list.size());
                int size = list.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    int i4 = (int) ((bd2) list.get(i3)).a;
                    arrayList2.add(new gh4(Integer.valueOf(i), new tz0(s73Var.b(i2, i4))));
                    i++;
                    i2 += i4;
                }
                return arrayList2;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                s73 s73Var2 = (s73) this.l;
                r73 r73Var = (r73) this.m;
                int iIntValue = ((Integer) obj).intValue();
                z73 z73Var2 = (z73) s73Var2.f;
                int i5 = z73Var2.i;
                int iE = z73Var2.e(iIntValue);
                return r73Var.w(iIntValue, 0, iE, r73Var.d, s73Var2.b(0, iE));
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                zz2 zz2Var = (zz2) this.l;
                zz2 zz2Var2 = (zz2) this.m;
                hq0 hq0Var = (hq0) obj;
                hq0Var.getClass();
                hq0Var.a("key", zz2Var.d());
                hq0Var.a("value", zz2Var2.d());
                return nm6.a;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                xq5 xq5Var = (xq5) this.l;
                al alVar = (al) this.m;
                p65 p65Var = (p65) obj;
                float fG = xq5Var.c.i.g();
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & p65Var.B));
                if (!Float.isNaN(fG) && !Float.isNaN(fIntBitsToFloat2) && fIntBitsToFloat2 != 0.0f) {
                    float fFloatValue = ((Number) alVar.d()).floatValue();
                    p65Var.f(aq3.d(p65Var, fFloatValue));
                    p65Var.g(aq3.e(p65Var, fFloatValue));
                    p65Var.p(qu2.f(0.5f, (fG + fIntBitsToFloat2) / fIntBitsToFloat2));
                }
                return nm6.a;
            case lo8.a /* 9 */:
                String str = (String) this.l;
                z72 z72Var = (z72) this.m;
                um5 um5Var = (um5) obj;
                yz2[] yz2VarArr = sm5.a;
                tm5 tm5Var = rm5.u;
                yz2 yz2Var = sm5.a[11];
                Float fValueOf = Float.valueOf(1.0f);
                tm5Var.getClass();
                um5Var.a(tm5Var, fValueOf);
                sm5.g(um5Var, str);
                um5Var.a(gm5.b, new q2(null, new qd2(z72Var, (byte) 1)));
                return nm6.a;
            case lo8.b /* 10 */:
                ((os3) this.l).w((dn5) this.m, obj);
                return nm6.a;
            case 11:
                bw3 bw3Var = (bw3) this.l;
                wv3 wv3Var = ((lw3) this.m).b;
                zw3 zw3Var = (zw3) obj;
                zw3Var.getClass();
                nm6 nm6Var = nm6.a;
                xw3 xw3Var = zw3Var.a;
                xw3Var.f = 0;
                xw3Var.g = 0;
                if (bw3Var instanceof fw3) {
                    int i6 = bw3.o;
                    for (bw3 bw3Var2 : hw2.l(bw3Var)) {
                        bw3 bw3VarF = wv3Var.f();
                        if (qp2.o(bw3Var2, bw3VarF != null ? bw3VarF.m : null)) {
                        }
                    }
                    int i7 = fw3.q;
                    fw3 fw3Var = wv3Var.c;
                    if (fw3Var == null) {
                        lw.r("You must call setGraph() before calling getGraph()");
                        return null;
                    }
                    zw3Var.d = ((bw3) hn5.N(hn5.L(fw3Var, new ov3((byte) 5)))).l.a;
                    zw3Var.e = true;
                }
                return nm6Var;
            case lo8.c /* 12 */:
                u51 u51Var = (u51) this.l;
                mw3 mw3Var = (mw3) this.m;
                u51.i(u51Var, mw3Var);
                return new ze(mw3Var, (byte) 9);
            case 13:
                return new b10((uy5) this.l, (kw0) this.m, (byte) 2);
            case 14:
                lw3 lw3Var = (lw3) this.l;
                od3 od3Var = (od3) this.m;
                lw3Var.getClass();
                od3Var.getClass();
                wv3 wv3Var2 = lw3Var.b;
                uv3 uv3Var = wv3Var2.r;
                if (!od3Var.equals(wv3Var2.n)) {
                    od3 od3Var2 = wv3Var2.n;
                    if (od3Var2 != null && (rd3VarM = od3Var2.m()) != null) {
                        rd3VarM.f(uv3Var);
                    }
                    wv3Var2.n = od3Var;
                    od3Var.m().a(uv3Var);
                }
                return new sh((byte) 2);
            case xb8.e /* 15 */:
                m24 m24Var = (m24) this.l;
                q24 q24Var = (q24) this.m;
                va5 va5Var2 = (va5) obj;
                va5Var2.getClass();
                m24Var.b.P(va5Var2, q24Var);
                return nm6.a;
            case 16:
                m15 m15Var = (m15) this.l;
                String str2 = (String) this.m;
                Context context = (Context) obj;
                context.getClass();
                WebView webView = new WebView(context);
                m15Var.k = webView;
                webView.setBackgroundColor(0);
                WebSettings settings = webView.getSettings();
                settings.setJavaScriptEnabled(false);
                settings.setBlockNetworkLoads(true);
                settings.setAllowContentAccess(false);
                settings.setAllowFileAccess(true);
                settings.setMixedContentMode(1);
                webView.setWebViewClient(new b34());
                webView.loadUrl(new File(str2).toURI().toString());
                return webView;
            case 17:
                j84 j84Var = (j84) this.l;
                i84 i84Var = (i84) this.m;
                z72 z72Var2 = (z72) obj;
                z72Var2.getClass();
                j84Var.a(i84Var, z72Var2);
                return nm6.a;
            case 18:
                cj4 cj4Var = (cj4) this.l;
                dj4 dj4Var = (dj4) this.m;
                va5 va5Var3 = (va5) obj;
                va5Var3.getClass();
                cj4Var.b.P(va5Var3, dj4Var);
                return nm6.a;
            case 19:
                List list2 = (List) this.l;
                k82 k82Var = (k82) this.m;
                ya3 ya3Var2 = (ya3) obj;
                ya3Var2.getClass();
                hj4 hj4Var = hj4.r;
                ya3Var2.N(list2.size(), new p8(list2, (byte) 12), new p8(list2, (byte) 13, false), new mv0(802480018, true, new ij4(list2, k82Var, (byte) 0)));
                return nm6.a;
            case 20:
                rd3 rd3Var = (rd3) this.l;
                mj4 mj4Var = (mj4) this.m;
                ((ej1) obj).getClass();
                kc kcVar = new kc(mj4Var, (byte) 3);
                rd3Var.a(kcVar);
                return new b10(rd3Var, kcVar, (byte) 3);
            case 21:
                o oVar = (o) this.l;
                hp4 hp4Var = (hp4) this.m;
                MotionEvent motionEvent = (MotionEvent) obj;
                if (motionEvent.getActionMasked() == 0) {
                    oVar.m = ((Boolean) ((yj) hp4Var.a()).A(motionEvent)).booleanValue() ? gp4.l : gp4.m;
                } else {
                    ((yj) hp4Var.a()).A(motionEvent);
                }
                return nm6.a;
            case 22:
                p05 p05Var = (p05) this.l;
                q05 q05Var = (q05) this.m;
                va5 va5Var4 = (va5) obj;
                va5Var4.getClass();
                p05Var.b.H(va5Var4, q05Var);
                return nm6.a;
            case 23:
                y05 y05Var = (y05) this.l;
                Throwable th = (Throwable) this.m;
                Throwable th2 = (Throwable) obj;
                synchronized (y05Var.c) {
                    if (th == null) {
                        th = null;
                    } else if (th2 != null) {
                        try {
                            if (th2 instanceof CancellationException) {
                                th2 = null;
                            }
                            if (th2 != null) {
                                oh8.a(th, th2);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    y05Var.e = th;
                    xy5 xy5Var = y05Var.u;
                    v05 v05Var = v05.k;
                    xy5Var.getClass();
                    xy5Var.j(null, v05Var);
                }
                return nm6.a;
            case 24:
                ff5 ff5Var = (ff5) this.l;
                hf5 hf5Var = (hf5) this.m;
                ol1 ol1Var = (ol1) obj;
                float f = ol1Var.b ? -1.0f : 1.0f;
                long j = ol1Var.a;
                ff5Var.a(c34.g(f, hf5Var.d == c74.l ? c34.a(j, 0.0f, 1) : c34.a(j, 0.0f, 2)), 1);
                return nm6.a;
            case 25:
                ag5 ag5Var = (ag5) this.l;
                cg5 cg5Var = (cg5) this.m;
                va5 va5Var5 = (va5) obj;
                va5Var5.getClass();
                ag5Var.b.P(va5Var5, cg5Var);
                return nm6.a;
            case 26:
                og5 og5Var = (og5) this.l;
                sg5 sg5Var = (sg5) this.m;
                va5 va5Var6 = (va5) obj;
                va5Var6.getClass();
                og5Var.b.H(va5Var6, sg5Var);
                return nm6.a;
            case 27:
                wg5 wg5Var = (wg5) this.l;
                ArrayList arrayList3 = (ArrayList) this.m;
                va5 va5Var7 = (va5) obj;
                va5Var7.getClass();
                wg5Var.b.Q(va5Var7, arrayList3);
                return nm6.a;
            case 28:
                wg5 wg5Var2 = (wg5) this.l;
                xg5 xg5Var = (xg5) this.m;
                va5 va5Var8 = (va5) obj;
                va5Var8.getClass();
                wg5Var2.b.P(va5Var8, xg5Var);
                return nm6.a;
            default:
                bj5 bj5Var = (bj5) this.l;
                k82 k82Var2 = (k82) this.m;
                String str3 = (String) obj;
                str3.getClass();
                String string = j06.K0(str3).toString();
                if (!j06.o0(string)) {
                    qp2.U(b91.D(bj5Var), null, null, new ti5(bj5Var, string, null, (byte) 3), 3);
                    ki5 ki5Var = (ki5) bj5Var.z.k.getValue();
                    kg5 kg5Var = ki5Var.b;
                    String str4 = ki5Var.d;
                    if (kg5Var == kg5.o) {
                        bj5Var.k.i(null);
                        if (str4 != null) {
                            lv3 lv3Var2 = (lv3) bj5Var.l.getValue();
                            if (lv3Var2 != null) {
                                lv3Var = lv3.a(lv3Var2, str4, string, null, null, null, null, null, bj5Var.g(), 124);
                            } else {
                                ob5 ob5Var = (ob5) bj5Var.s.k.getValue();
                                if (ob5Var == null) {
                                    ob5Var = ob5.STRICT;
                                }
                                lv3Var = new lv3(str4, string, ob5Var, bj5Var.g());
                            }
                            bj5Var.e(lv3Var);
                        }
                    } else {
                        bj5Var.f();
                        strA = ki5Var.b.a(string, str4);
                    }
                }
                if (strA != null) {
                    k82Var2.A(strA);
                }
                return nm6.a;
        }
    }

    public /* synthetic */ gl1(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }
}
