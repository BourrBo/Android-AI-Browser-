package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import java.net.URI;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ok extends g45 {
    public boolean b;
    public final /* synthetic */ uk c;
    public final /* synthetic */ WebView d;

    public ok(WebView webView, uk ukVar) {
        this.c = ukVar;
        this.d = webView;
    }

    @Override // com.aibrowser.runtime.g45
    public final void c(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        this.c.u.remove(this.d);
        webView.destroy();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    public final void d(String str) {
        Object a65Var;
        String strK;
        uk ukVar = this.c;
        lq5 lq5Var = ukVar.f;
        if (this.b) {
            return;
        }
        this.b = true;
        if (str.equals("about:blank")) {
            m35 m35Var = uk.C;
            strK = ukVar.k(str);
            if (strK != null) {
                lq5Var.B(new g90(strK));
            }
        } else {
            try {
                a65Var = new URI(str).getScheme();
            } catch (Throwable th) {
                a65Var = new a65(th);
            }
            if (a65Var instanceof a65) {
                a65Var = null;
            }
            String str2 = (String) a65Var;
            if (q06.V(str2, "http", true) || q06.V(str2, "https", true)) {
                m35 m35Var2 = uk.C;
                strK = ukVar.k(str);
                if (strK != null) {
                    lq5Var.B(new g90(strK));
                }
            } else {
                lq5Var.B(new b90(str));
            }
        }
        LinkedHashSet linkedHashSet = ukVar.u;
        WebView webView = this.d;
        linkedHashSet.remove(webView);
        webView.destroy();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        webView.getClass();
        str.getClass();
        if (str.equals("about:blank")) {
            return;
        }
        d(str);
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        webView.getClass();
        webResourceRequest.getClass();
        String string = webResourceRequest.getUrl().toString();
        string.getClass();
        d(string);
        return true;
    }
}
