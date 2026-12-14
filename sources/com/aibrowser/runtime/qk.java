package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.ByteArrayInputStream;
import java.lang.reflect.Proxy;
import java.net.URI;
import java.util.Collections;
import java.util.Map;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qk extends g45 {
    public final /* synthetic */ uk b;

    public qk(uk ukVar) {
        this.b = ukVar;
    }

    @Override // androidx.webkit.WebViewClientCompat
    public final void a(WebView webView, WebResourceRequest webResourceRequest, d14 d14Var) {
        String string;
        webView.getClass();
        webResourceRequest.getClass();
        if (webResourceRequest.isForMainFrame()) {
            if (ru6.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION")) {
                WebResourceError webResourceError = (WebResourceError) d14Var.l;
                if (webResourceError == null) {
                    webResourceError = (WebResourceError) ((WebkitToCompatConverterBoundaryInterface) su6.a.l).convertWebResourceError(Proxy.getInvocationHandler((WebResourceErrorBoundaryInterface) d14Var.m));
                    d14Var.l = webResourceError;
                }
                string = webResourceError.getDescription().toString();
            } else {
                string = "Page load failed.";
            }
            uk ukVar = this.b;
            xy5 xy5Var = ukVar.e;
            q90 q90VarA = q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, false, 0, null, new ca0(string), 503);
            xy5Var.getClass();
            xy5Var.j(null, q90VarA);
            lq5 lq5Var = ukVar.f;
            Uri url = webResourceRequest.getUrl();
            lq5Var.B(new f90(url != null ? url.toString() : null, string));
        }
    }

    @Override // androidx.webkit.WebViewClientCompat
    public final void b(WebView webView, WebResourceRequest webResourceRequest, d14 d14Var) {
        webView.getClass();
        webResourceRequest.getClass();
        if (ru6.b("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY")) {
            ru6.a.getClass();
            SafeBrowsingResponse safeBrowsingResponse = (SafeBrowsingResponse) d14Var.l;
            if (safeBrowsingResponse == null) {
                ln3 ln3Var = su6.a;
                safeBrowsingResponse = (SafeBrowsingResponse) ((WebkitToCompatConverterBoundaryInterface) ln3Var.l).convertSafeBrowsingResponse(Proxy.getInvocationHandler((SafeBrowsingResponseBoundaryInterface) d14Var.m));
                d14Var.l = safeBrowsingResponse;
            }
            safeBrowsingResponse.backToSafety(true);
        } else {
            webView.stopLoading();
            webView.loadUrl("about:blank");
        }
        lq5 lq5Var = this.b.f;
        String string = webResourceRequest.getUrl().toString();
        string.getClass();
        lq5Var.B(new k90(string));
    }

    @Override // com.aibrowser.runtime.g45
    public final void c(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        uk ukVar = this.b;
        ukVar.h = true;
        xy5 xy5Var = ukVar.e;
        q90 q90VarA = q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, false, 0, null, null, 1015);
        xy5Var.getClass();
        xy5Var.j(null, q90VarA);
        ukVar.f.B(j90.a);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(final WebView webView, final String str) {
        webView.getClass();
        str.getClass();
        this.b.p = str;
        uk.p(this.b, str, null, 2);
        xy5 xy5Var = this.b.e;
        q90 q90VarA = q90.a((q90) xy5Var.getValue(), null, null, 100, false, false, false, false, 0, null, null, 1011);
        xy5Var.getClass();
        xy5Var.j(null, q90VarA);
        lq5 lq5Var = this.b.f;
        String title = webView.getTitle();
        if (title == null) {
            title = "";
        }
        lq5Var.B(new i90(str, title));
        final uk ukVar = this.b;
        kg5.n.getClass();
        final String strJ = wz7.j(str, null);
        if (strJ == null && (strJ = ukVar.q) == null) {
            return;
        }
        webView.evaluateJavascript("\n            (() => ((document.title || '') + '\\n' + (document.body?.innerText || '').slice(0, 6000)).toLowerCase())()\n        ", new ValueCallback() { // from class: com.aibrowser.runtime.nk
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                Object value;
                String str2 = (String) obj;
                uk ukVar2 = ukVar;
                if (ukVar2.g) {
                    return;
                }
                String url = webView.getUrl();
                String str3 = str;
                if (qp2.o(url, str3)) {
                    m35 m35Var = uk.C;
                    str2.getClass();
                    if (m78.d(str3, m78.a(str2))) {
                        xy5 xy5Var2 = ukVar2.e;
                        do {
                            value = xy5Var2.getValue();
                        } while (!xy5Var2.h(value, q90.a((q90) value, null, null, 0, false, false, false, false, 0, null, new da0(strJ), 511)));
                    }
                }
            }
        });
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        webView.getClass();
        str.getClass();
        this.b.p = str;
        kg5.n.getClass();
        String strJ = wz7.j(str, null);
        if (strJ != null) {
            this.b.q = strJ;
        } else {
            m35 m35Var = uk.C;
            if (!m78.d(str, "")) {
                this.b.q = null;
            }
        }
        uk ukVar = this.b;
        ukVar.a(webView, (kj5) ukVar.d.k.getValue());
        xy5 xy5Var = this.b.e;
        q90 q90Var = (q90) xy5Var.getValue();
        m35 m35Var2 = uk.C;
        q90 q90VarA = q90.a(q90Var, str, null, 0, true, false, false, false, 0, m78.e(str), null, 114);
        xy5Var.getClass();
        xy5Var.j(null, q90VarA);
        uk.p(this.b, str, null, 2);
    }

    @Override // androidx.webkit.WebViewClientCompat, android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        webView.getClass();
        webResourceRequest.getClass();
        webResourceResponse.getClass();
        if (!webResourceRequest.isForMainFrame() || webResourceResponse.getStatusCode() < 400) {
            return;
        }
        int statusCode = webResourceResponse.getStatusCode();
        String reasonPhrase = webResourceResponse.getReasonPhrase();
        if (reasonPhrase == null) {
            reasonPhrase = "";
        }
        String string = j06.K0("HTTP " + statusCode + ": " + reasonPhrase).toString();
        uk ukVar = this.b;
        xy5 xy5Var = ukVar.e;
        q90 q90VarA = q90.a((q90) xy5Var.getValue(), null, null, 0, false, false, false, false, 0, null, new ca0(string), 503);
        xy5Var.getClass();
        xy5Var.j(null, q90VarA);
        ukVar.f.B(new f90(webResourceRequest.getUrl().toString(), string));
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Object value;
        q90 q90Var;
        h55 h55VarB;
        webView.getClass();
        webResourceRequest.getClass();
        nj5 nj5Var = ((kj5) this.b.d.k.getValue()).a;
        String str = this.b.p;
        boolean z = (str == null || (h55VarB = nj5Var.b(str)) == null) ? nj5Var.m : h55VarB.b;
        if (!webResourceRequest.isForMainFrame() && z) {
            uk ukVar = this.b;
            lf6 lf6Var = (lf6) ukVar.b.m;
            String str2 = ukVar.p;
            String string = webResourceRequest.getUrl().toString();
            string.getClass();
            lf6Var.getClass();
            String strA = lf6.a(string);
            if (strA != null) {
                String strA2 = str2 != null ? lf6.a(str2) : null;
                if (strA2 == null || (!strA2.equals(strA) && !q06.U(strA2, ".".concat(strA), false) && !q06.U(strA, ".".concat(strA2), false))) {
                    mf6 mf6Var = (mf6) lf6Var.a.get();
                    mf6Var.getClass();
                    if (mf6.b(strA, mf6Var.a) && !mf6.b(strA, mf6Var.b)) {
                        xy5 xy5Var = this.b.e;
                        do {
                            value = xy5Var.getValue();
                            q90Var = (q90) value;
                        } while (!xy5Var.h(value, q90.a(q90Var, null, null, 0, false, false, false, false, q90Var.h + 1, null, null, 895)));
                        m35 m35Var = uk.C;
                        Map mapSingletonMap = Collections.singletonMap("Cache-Control", "no-store");
                        mapSingletonMap.getClass();
                        return new WebResourceResponse("text/plain", "UTF-8", 204, "No Content", mapSingletonMap, new ByteArrayInputStream(new byte[0]));
                    }
                }
            }
        }
        return null;
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Object a65Var;
        webView.getClass();
        webResourceRequest.getClass();
        String string = webResourceRequest.getUrl().toString();
        string.getClass();
        if (!webResourceRequest.isForMainFrame()) {
            return false;
        }
        boolean zA = aa8.a(string);
        uk ukVar = this.b;
        if (zA) {
            String userAgentString = webView.getSettings().getUserAgentString();
            if (userAgentString == null) {
                userAgentString = "";
            }
            ukVar.h(string, userAgentString, webView.getUrl());
            return true;
        }
        if (!string.equals("about:blank")) {
            try {
                a65Var = new URI(string).getScheme();
            } catch (Throwable th) {
                a65Var = new a65(th);
            }
            if (a65Var instanceof a65) {
                a65Var = null;
            }
            String str = (String) a65Var;
            if (!q06.V(str, "http", true) && !q06.V(str, "https", true)) {
                ukVar.f.B(new b90(string));
                return true;
            }
        }
        String strK = ukVar.k(string);
        if (strK == null) {
            return true;
        }
        if (strK.equals(string)) {
            return false;
        }
        webView.loadUrl(strK);
        return true;
    }
}
