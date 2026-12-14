package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uk {
    public static final m35 C = new m35(0, "\\([^)]*Android[^)]*\\)");
    public static final m35 D = new m35(0, ";?\\s*wv(?=[;\\s)])");
    public static final m35 E = new m35(0, "\\s+Mobile(?=[/\\s])");
    public static final m35 F = new m35("\\s{2,}");
    public static final Set G = ix.f1(new String[]{"android.webkit.resource.AUDIO_CAPTURE", "android.webkit.resource.VIDEO_CAPTURE"});
    public static final List H = qp2.W("unusual traffic from your computer network", "our systems have detected unusual traffic", "confirm you're not a robot", "confirm you are not a robot", "i'm not a robot");
    public final kz4 A;
    public final WebView B;
    public final dd0 a;
    public final oz5 b;
    public final n8 c;
    public final mz4 d;
    public final xy5 e;
    public final lq5 f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final String j;
    public String k;
    public final e11 l;
    public final eh0 m;
    public final oz5 n;
    public final Handler o;
    public volatile String p;
    public String q;
    public final LinkedHashMap r;
    public final LinkedHashMap s;
    public final LinkedHashMap t;
    public final LinkedHashSet u;
    public WebChromeClient.CustomViewCallback v;
    public String w;
    public final WeakHashMap x;
    public final WeakHashMap y;
    public final mz4 z;

    public uk(Context context, dd0 dd0Var, String str, oz5 oz5Var, n8 n8Var) {
        context.getClass();
        this.a = dd0Var;
        this.b = oz5Var;
        this.c = n8Var;
        mz4 mz4Var = ((hs1) oz5Var.l).e;
        this.d = mz4Var;
        xy5 xy5VarM = rl3.m(new q90());
        this.e = xy5VarM;
        lq5 lq5VarH = y75.h(5, null);
        this.f = lq5VarH;
        this.i = true;
        this.j = "";
        this.k = "";
        y16 y16VarB = vp2.b();
        za1 za1Var = ui1.a;
        e11 e11VarJ = qp2.j(t60.L(y16VarB, mk3.a.p));
        this.l = e11VarJ;
        this.m = new eh0((byte) 5);
        oz5 oz5Var2 = new oz5((byte) 6, false);
        oz5Var2.l = null;
        this.n = oz5Var2;
        this.o = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.aibrowser.runtime.kk
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                message.getClass();
                this.a.f(message.getData().getString("url"), message.getData().getString("src"), message.getData().getString("title"));
                return true;
            }
        });
        this.r = new LinkedHashMap();
        this.s = new LinkedHashMap();
        this.t = new LinkedHashMap();
        this.u = new LinkedHashSet();
        this.x = new WeakHashMap();
        this.y = new WeakHashMap();
        this.z = qp2.q(xy5VarM);
        this.A = new kz4(lq5VarH, null);
        final WebView webView = new WebView(context);
        if (str != null) {
            if (!ru6.b("MULTI_PROFILE")) {
                lw.r("The installed WebView does not support isolated profiles.");
                throw null;
            }
            WeakHashMap weakHashMap = pu6.a;
            if (!ru6.e.a()) {
                throw ru6.a();
            }
            pu6.b(webView).a.setProfile(str);
        }
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSupportMultipleWindows(true);
        settings.setMixedContentMode(1);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setGeolocationEnabled(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        dd0 dd0Var2 = dd0.l;
        if (dd0Var == dd0Var2) {
            settings.setCacheMode(2);
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        String str2 = userAgentString != null ? userAgentString : "";
        this.j = str2;
        this.k = str2;
        webView.setWebViewClient(new qk(this));
        webView.setWebChromeClient(new pk(this));
        webView.setDownloadListener(new DownloadListener() { // from class: com.aibrowser.runtime.lk
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str3, String str4, String str5, String str6, long j) {
                String string;
                str3.getClass();
                String str7 = str4 == null ? "" : str4;
                WebView webView2 = webView;
                y80 y80Var = new y80(str3, str7, str5, str6, j, webView2.getUrl());
                uk ukVar = this;
                if (str6 == null || (string = j06.K0(j06.G0(str6, ';')).toString()) == null || !string.equalsIgnoreCase("application/pdf")) {
                    ukVar.f.B(new a90(y80Var));
                    return;
                }
                if (str4 == null) {
                    str4 = "";
                }
                ukVar.h(str3, str4, webView2.getUrl());
            }
        });
        webView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.aibrowser.runtime.mk
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                WebView webView2 = webView;
                int type = webView2.getHitTestResult().getType();
                uk ukVar = this;
                if (type == 2) {
                    String extra = webView2.getHitTestResult().getExtra();
                    return uk.g(ukVar, extra != null ? uk.q(extra, "tel") : null, null, 6);
                }
                if (type == 3) {
                    String extra2 = webView2.getHitTestResult().getExtra();
                    return uk.g(ukVar, extra2 != null ? uk.q(extra2, "geo") : null, null, 6);
                }
                if (type == 4) {
                    String extra3 = webView2.getHitTestResult().getExtra();
                    return uk.g(ukVar, extra3 != null ? uk.q(extra3, "mailto") : null, null, 6);
                }
                if (type == 5) {
                    return uk.g(ukVar, null, webView2.getHitTestResult().getExtra(), 5);
                }
                if (type != 7 && type != 8) {
                    return false;
                }
                webView2.requestFocusNodeHref(ukVar.o.obtainMessage());
                return true;
            }
        });
        webView.setBackgroundColor(0);
        if (dd0Var == dd0Var2) {
            webView.setImportantForAutofill(8);
        }
        a(webView, (kj5) mz4Var.k.getValue());
        this.B = webView;
        qp2.U(e11VarJ, null, null, new sc((byte) 1, null, this), 3);
    }

    public static /* synthetic */ boolean g(uk ukVar, String str, String str2, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return ukVar.f(str, str2, null);
    }

    public static void p(uk ukVar, String str, String str2, int i) {
        WebView webView = ukVar.B;
        String url = (i & 1) != 0 ? webView.getUrl() : str;
        String title = (i & 2) != 0 ? webView.getTitle() : str2;
        if (url == null) {
            url = "";
        }
        if (j06.o0(url)) {
            url = "about:blank";
        }
        String str3 = url;
        xy5 xy5Var = ukVar.e;
        xy5Var.j(null, q90.a((q90) xy5Var.getValue(), str3, title == null ? "" : title, 0, false, webView.canGoBack(), webView.canGoForward(), false, 0, m78.e(str3), null, 716));
    }

    public static String q(String str, String str2) {
        return q06.c0(str, str2.concat(":"), true) ? str : ps4.l(str2, ":", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    public final void a(WebView webView, kj5 kj5Var) {
        ?? a65Var;
        Collection collectionValues;
        Collection collectionValues2;
        String str = "";
        if (this.g) {
            return;
        }
        nj5 nj5Var = kj5Var.a;
        boolean z = false;
        try {
            String str2 = nj5Var.s;
            str2.getClass();
            a65Var = j06.K0(str2).toString();
            if (a65Var.length() == 0) {
                a65Var = "";
            } else {
                int length = a65Var.length();
                if (8 > length || length >= 513) {
                    throw new IllegalArgumentException("A custom user agent must contain between 8 and 512 characters.");
                }
                for (int i = 0; i < a65Var.length(); i++) {
                    if (Character.isISOControl(a65Var.charAt(i))) {
                        throw new IllegalArgumentException("A custom user agent must not contain control characters.");
                    }
                }
            }
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        ?? r3 = str;
        if (!(a65Var instanceof a65)) {
            r3 = a65Var;
        }
        CharSequence charSequence = (CharSequence) r3;
        if (j06.o0(charSequence)) {
            charSequence = this.j;
        }
        this.k = (String) charSequence;
        WebSettings settings = webView.getSettings();
        boolean z2 = ((q90) this.e.getValue()).g;
        String strB = this.k;
        if (z2) {
            strB = m78.b(strB);
        }
        settings.setUserAgentString(strB);
        boolean z3 = ((q90) this.e.getValue()).g;
        webView.getSettings().setUseWideViewPort(z3);
        webView.getSettings().setLoadWithOverviewMode(z3);
        webView.setInitialScale(0);
        webView.getSettings().setSafeBrowsingEnabled(nj5Var.k);
        boolean z4 = nj5Var.n;
        WeakHashMap weakHashMap = this.x;
        if (ru6.b("DOCUMENT_START_SCRIPT")) {
            if (!z4) {
                ud5 ud5Var = (ud5) weakHashMap.remove(webView);
                if (ud5Var != null) {
                    ud5Var.a();
                }
            } else if (weakHashMap.get(webView) == null) {
                weakHashMap.put(webView, pu6.a(webView, "\n            (() => {\n              if (globalThis.__aiBrowserPrivacyInstalled) return;\n              Object.defineProperty(globalThis, '__aiBrowserPrivacyInstalled', { value: true });\n              const safeDefine = (target, name, getter) => {\n                try { Object.defineProperty(target, name, { get: getter, configurable: true }); } catch (_) {}\n              };\n              safeDefine(Navigator.prototype, 'hardwareConcurrency', () => 4);\n              if ('deviceMemory' in Navigator.prototype) safeDefine(Navigator.prototype, 'deviceMemory', () => 4);\n              safeDefine(Navigator.prototype, 'webdriver', () => undefined);\n              const protectWebGl = prototype => {\n                if (!prototype || !prototype.getParameter) return;\n                const original = prototype.getParameter;\n                prototype.getParameter = function(parameter) {\n                  if (parameter === 37445) return 'WebKit';\n                  if (parameter === 37446) return 'WebKit WebGL';\n                  return original.call(this, parameter);\n                };\n              };\n              protectWebGl(globalThis.WebGLRenderingContext?.prototype);\n              protectWebGl(globalThis.WebGL2RenderingContext?.prototype);\n            })()\n        ", hw2.w("*")));
            }
        }
        Set set = nj5Var.i;
        WeakHashMap weakHashMap2 = this.y;
        if (this.a == dd0.l) {
            Map map = (Map) weakHashMap2.remove(webView);
            if (map != null && (collectionValues2 = map.values()) != null) {
                Iterator it = collectionValues2.iterator();
                while (it.hasNext()) {
                    ((ud5) it.next()).a();
                }
            }
        } else if (ru6.b("DOCUMENT_START_SCRIPT")) {
            we0 we0Var = (we0) this.b.n;
            we0Var.getClass();
            set.getClass();
            List listQ = hn5.Q(new nj1(new eg6(hn5.O(new os0(set, (byte) 0), new m8(1, we0Var.b, Map.class, "get", "get(Ljava/lang/Object;)Ljava/lang/Object;", 0, (byte) 13)), ve0.r), new j31((byte) 9), (byte) 1));
            int iT = il3.T(js0.p0(listQ, 10));
            if (iT < 16) {
                iT = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iT);
            for (Object obj : listQ) {
                linkedHashMap.put(((s90) obj).a, obj);
            }
            Object linkedHashMap2 = weakHashMap2.get(webView);
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                weakHashMap2.put(webView, linkedHashMap2);
            }
            Map map2 = (Map) linkedHashMap2;
            Set setKeySet = map2.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : setKeySet) {
                if (!linkedHashMap.containsKey((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ud5 ud5Var2 = (ud5) map2.remove((String) it2.next());
                if (ud5Var2 != null) {
                    ud5Var2.a();
                }
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str3 = (String) entry.getKey();
                s90 s90Var = (s90) entry.getValue();
                if (map2.get(str3) == null) {
                    map2.put(str3, pu6.a(webView, s90Var.b, s90Var.c));
                }
            }
            if (map2.isEmpty()) {
                weakHashMap2.remove(webView);
            }
        } else {
            Map map3 = (Map) weakHashMap2.remove(webView);
            if (map3 != null && (collectionValues = map3.values()) != null) {
                Iterator it3 = collectionValues.iterator();
                while (it3.hasNext()) {
                    ((ud5) it3.next()).a();
                }
            }
        }
        String str4 = this.p;
        h55 h55VarB = str4 != null ? nj5Var.b(str4) : null;
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(nj5Var.l != p11.n);
        if (h55VarB == null ? nj5Var.l == p11.l : !(!h55VarB.d || h55VarB.c)) {
            z = true;
        }
        cookieManager.setAcceptThirdPartyCookies(webView, z);
    }

    public final void b() {
        if (this.g || this.h) {
            lw.r("Browser engine is no longer available.");
        }
    }

    public final void c(boolean z) {
        String str = this.w;
        if (str == null) {
            return;
        }
        this.w = null;
        WebChromeClient.CustomViewCallback customViewCallback = this.v;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
        this.v = null;
        if (z) {
            this.f.B(new d90(str));
        }
    }

    public final void d() {
        if (this.g) {
            return;
        }
        this.g = true;
        o(null);
        oz5 oz5Var = this.n;
        if (((u95) oz5Var.m) != null) {
            ti tiVar = (ti) oz5Var.n;
            if (tiVar != null) {
                tiVar.d(null, false);
            }
            oz5Var.m = null;
        }
        qp2.u(this.l, null);
        LinkedHashMap linkedHashMap = this.r;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((PermissionRequest) ((gh4) it.next()).k).deny();
        }
        linkedHashMap.clear();
        LinkedHashMap linkedHashMap2 = this.s;
        for (gh4 gh4Var : linkedHashMap2.values()) {
            ((GeolocationPermissions.Callback) gh4Var.l).invoke((String) gh4Var.k, false, false);
        }
        linkedHashMap2.clear();
        LinkedHashMap linkedHashMap3 = this.t;
        Iterator it2 = linkedHashMap3.values().iterator();
        while (it2.hasNext()) {
            ((ValueCallback) it2.next()).onReceiveValue(null);
        }
        WeakHashMap weakHashMap = this.x;
        Collection collectionValues = weakHashMap.values();
        collectionValues.getClass();
        Iterator it3 = collectionValues.iterator();
        while (it3.hasNext()) {
            ((ud5) it3.next()).a();
        }
        weakHashMap.clear();
        WeakHashMap weakHashMap2 = this.y;
        Collection collectionValues2 = weakHashMap2.values();
        collectionValues2.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it4 = collectionValues2.iterator();
        while (it4.hasNext()) {
            ns0.s0(arrayList, ((Map) it4.next()).values());
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            ((ud5) it5.next()).a();
        }
        weakHashMap2.clear();
        linkedHashMap3.clear();
        c(true);
        LinkedHashSet linkedHashSet = this.u;
        Iterator it6 = is0.j1(linkedHashSet).iterator();
        while (it6.hasNext()) {
            ((WebView) it6.next()).destroy();
        }
        linkedHashSet.clear();
        boolean z = this.h;
        WebView webView = this.B;
        if (!z) {
            webView.stopLoading();
            webView.loadUrl("about:blank");
            webView.clearHistory();
        }
        webView.removeAllViews();
        webView.destroy();
        if (this.a == dd0.l) {
            this.c.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(h11 h11Var) throws Throwable {
        rk rkVar;
        if (h11Var instanceof rk) {
            rkVar = (rk) h11Var;
            int i = rkVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                rkVar.m = i - Integer.MIN_VALUE;
            } else {
                rkVar = new rk(this, h11Var);
            }
        } else {
            rkVar = new rk(this, h11Var);
        }
        Object objP = rkVar.k;
        int i2 = rkVar.m;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(objP);
            b();
            rkVar.m = 1;
            jl0 jl0Var = new jl0(1, vp2.n(rkVar));
            jl0Var.t();
            this.B.evaluateJavascript("\n            (() => document.querySelector('link[rel~=\"manifest\"]')?.href || '')()\n        ", new tk(jl0Var, this, (byte) 0));
            objP = jl0Var.p();
            if (objP != e31Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                et2.M(objP);
                return objP;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(objP);
        gu6 gu6Var = (gu6) objP;
        if (gu6Var == null) {
            return null;
        }
        za1 za1Var = ui1.a;
        qa1 qa1Var = qa1.m;
        sk skVar = new sk((byte) 0, null, gu6Var);
        rkVar.m = 2;
        Object objO0 = qp2.o0(qa1Var, skVar, rkVar);
        return objO0 == e31Var ? e31Var : objO0;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a7  */
    public final boolean f(String str, String str2, String str3) {
        String str4;
        Object a65Var;
        y80 y80Var;
        String lowerCase;
        String str5;
        y80 y80Var2;
        String string;
        Set set = r80.a;
        WebView webView = this.B;
        String url = webView.getUrl();
        if (url == null) {
            url = "";
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        String str6 = userAgentString == null ? "" : userAgentString;
        String strA = r80.a(str, r80.b);
        Set set2 = r80.a;
        String strA2 = r80.a(str2, set2);
        s80 s80Var = null;
        if (strA != null || strA2 != null) {
            String strA3 = r80.a(url, set2);
            String str7 = strA3 != null ? strA3 : "";
            if (str3 == null || (string = j06.K0(str3).toString()) == null) {
                str4 = null;
            } else {
                String strJ0 = j06.J0(256, string);
                if (j06.o0(strJ0)) {
                    strJ0 = null;
                }
                str4 = strJ0;
            }
            if (strA != null) {
                try {
                    Set set3 = set2;
                    String scheme = new URI(strA).getScheme();
                    if (scheme != null) {
                        lowerCase = scheme.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    } else {
                        lowerCase = null;
                    }
                    a65Var = Boolean.valueOf(is0.y0(set3, lowerCase));
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
                Object obj = Boolean.FALSE;
                if (a65Var instanceof a65) {
                    a65Var = obj;
                }
                String str8 = ((Boolean) a65Var).booleanValue() ? strA : null;
                if (str8 != null) {
                    y80Var = new y80(str8, str6, null, null, 0L, r80.a(url, r80.a));
                } else {
                    y80Var = null;
                }
            } else {
                y80Var = null;
            }
            if (strA2 != null) {
                String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(strA2);
                if (strGuessContentTypeFromName == null) {
                    strGuessContentTypeFromName = "image/*";
                }
                str5 = strA2;
                y80Var2 = new y80(str5, str6, null, strGuessContentTypeFromName, 0L, r80.a(url, r80.a));
            } else {
                str5 = strA2;
                y80Var2 = null;
            }
            s80Var = new s80(str7, strA, str5, str4, y80Var, y80Var2);
        }
        if (s80Var == null) {
            return false;
        }
        return this.f.B(new z80(s80Var));
    }

    public final void h(String str, String str2, String str3) {
        String strK = k(str);
        if (strK == null) {
            return;
        }
        this.f.B(new h90(new x80(strK, str2, str3, CookieManager.getInstance().getCookie(strK), this.a == dd0.l)));
    }

    public final Object i(h11 h11Var) {
        b();
        jl0 jl0Var = new jl0(1, vp2.n(h11Var));
        jl0Var.t();
        this.B.evaluateJavascript("\n            (() => {\n              const transcript = Array.from(document.querySelectorAll(\n                'ytd-transcript-segment-renderer .segment-text, ytd-transcript-segment-renderer yt-formatted-string'\n              )).map(node => (node.innerText || '').trim()).filter(Boolean);\n              if (transcript.length) {\n                return ('Video transcript:\\n' + transcript.join('\\n')).slice(0, 500000);\n              }\n              const source = document.querySelector('article, main') || document.body;\n              if (!source) return '';\n              const root = source.cloneNode(true);\n              root.querySelectorAll('script, style, nav, aside, form, button, iframe, noscript')\n                .forEach(node => node.remove());\n              return (root.innerText || '').replace(/\\n{3,}/g, '\\n\\n').trim().slice(0, 500000);\n            })()\n        ", new tk(jl0Var, this, (byte) 1));
        return jl0Var.p();
    }

    public final void j(String str) {
        Object a65Var;
        str.getClass();
        b();
        if (!str.equals("about:blank")) {
            try {
                a65Var = new URI(str).getScheme();
            } catch (Throwable th) {
                a65Var = new a65(th);
            }
            if (a65Var instanceof a65) {
                a65Var = null;
            }
            String str2 = (String) a65Var;
            if (!q06.V(str2, "http", true) && !q06.V(str2, "https", true)) {
                lw.n("Unsupported top-level URL.");
                return;
            }
        }
        boolean zA = aa8.a(str);
        WebView webView = this.B;
        if (!zA) {
            String strK = k(str);
            if (strK != null) {
                webView.loadUrl(strK);
                return;
            }
            return;
        }
        xy5 xy5Var = this.e;
        q90 q90Var = (q90) xy5Var.getValue();
        Uri uri = Uri.parse(str);
        uri.getClass();
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        if (j06.o0(lastPathSegment)) {
            lastPathSegment = "PDF document";
        }
        q90 q90VarA = q90.a(q90Var, str, lastPathSegment, 0, false, false, false, false, 0, m78.e(str), null, 244);
        xy5Var.getClass();
        xy5Var.j(null, q90VarA);
        webView.post(new ke(this, str, (byte) 1));
    }

    public final String k(String str) {
        if (qp2.o(str, "about:blank")) {
            return str;
        }
        nj5 nj5Var = ((kj5) this.d.k.getValue()).a;
        if (nj5Var.j && q06.c0(str, "http://", true)) {
            str = "https://".concat(str.substring(7));
        }
        bo6 bo6VarA = ao6.a(str);
        if (!nj5Var.o || bo6VarA.a != co6.m) {
            return str;
        }
        this.f.B(new e90(str, bo6VarA.b));
        return null;
    }

    public final void l(String str, List list) {
        Object a65Var;
        b();
        ValueCallback valueCallback = (ValueCallback) this.t.remove(str);
        if (valueCallback == null) {
            return;
        }
        if (list == null) {
            list = lq1.k;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            try {
                a65Var = Uri.parse((String) it.next());
                a65Var.getClass();
            } catch (Throwable th) {
                a65Var = new a65(th);
            }
            if (a65Var instanceof a65) {
                a65Var = null;
            }
            Uri uri = (Uri) a65Var;
            if (uri != null && qp2.o(uri.getScheme(), "content")) {
                obj = uri;
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        valueCallback.onReceiveValue(arrayList != null ? (Uri[]) arrayList.toArray(new Uri[0]) : null);
    }

    public final void m(String str, boolean z) {
        b();
        gh4 gh4Var = (gh4) this.r.remove(str);
        if (gh4Var == null) {
            gh4 gh4Var2 = (gh4) this.s.remove(str);
            if (gh4Var2 != null) {
                ((GeolocationPermissions.Callback) gh4Var2.l).invoke((String) gh4Var2.k, z, false);
                return;
            }
            return;
        }
        PermissionRequest permissionRequest = (PermissionRequest) gh4Var.k;
        String[] strArr = (String[]) gh4Var.l;
        if (z) {
            permissionRequest.grant(strArr);
        } else {
            permissionRequest.deny();
        }
    }

    public final void n(boolean z) {
        if (this.g || this.h || this.i == z) {
            return;
        }
        this.i = z;
        WebView webView = this.B;
        if (z) {
            webView.onResume();
        } else {
            webView.onPause();
        }
    }

    public final void o(Activity activity) {
        oz5 oz5Var = this.n;
        if (((eh0) oz5Var.l) != null) {
            ti tiVar = (ti) oz5Var.n;
            if (tiVar != null) {
                tiVar.d(null, false);
            }
            oz5Var.l = null;
        }
        Activity activity2 = this.g ? null : activity;
        eh0 eh0Var = this.m;
        eh0Var.getClass();
        eh0Var.m = new WeakReference(activity2);
        if (this.g || activity == null || ((eh0) oz5Var.l) == eh0Var) {
            return;
        }
        ti tiVar2 = (ti) oz5Var.n;
        if (tiVar2 != null) {
            tiVar2.d(null, false);
        }
        oz5Var.l = eh0Var;
    }
}
