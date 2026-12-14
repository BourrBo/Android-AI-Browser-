package com.aibrowser.runtime;

import android.os.Message;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pk extends WebChromeClient {
    public final /* synthetic */ uk a;

    public pk(uk ukVar) {
        this.a = ukVar;
    }

    public final void a(ks2 ks2Var, String str, JsResult jsResult) {
        this.a.n.L(new ls2(ks2Var, str, null), new ik3(jsResult, (byte) 6));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        webView.getClass();
        message.getClass();
        if (!z2) {
            return false;
        }
        uk ukVar = this.a;
        if (ukVar.g) {
            return false;
        }
        Object obj = message.obj;
        WebView.WebViewTransport webViewTransport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
        if (webViewTransport == null) {
            return false;
        }
        WebView webView2 = new WebView(webView.getContext());
        ukVar.u.add(webView2);
        webView2.setWebViewClient(new ok(webView2, ukVar));
        webViewTransport.setWebView(webView2);
        message.sendToTarget();
        webView2.postDelayed(new ke(ukVar, webView2, (byte) 2), 15000L);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        LinkedHashMap linkedHashMap = this.a.s;
        for (gh4 gh4Var : linkedHashMap.values()) {
            ((GeolocationPermissions.Callback) gh4Var.l).invoke((String) gh4Var.k, false, false);
        }
        linkedHashMap.clear();
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        gh4 gh4Var;
        GeolocationPermissions.Callback callback2;
        str.getClass();
        callback.getClass();
        String string = UUID.randomUUID().toString();
        string.getClass();
        uk ukVar = this.a;
        LinkedHashMap linkedHashMap = ukVar.s;
        linkedHashMap.put(string, new gh4(str, callback));
        if (ukVar.f.B(new m90(new zs5(string, str, hw2.w(ys5.m)))) || (gh4Var = (gh4) linkedHashMap.remove(string)) == null || (callback2 = (GeolocationPermissions.Callback) gh4Var.l) == null) {
            return;
        }
        callback2.invoke(str, false, false);
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        this.a.c(true);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        webView.getClass();
        str.getClass();
        str2.getClass();
        jsResult.getClass();
        a(ks2.k, str2, jsResult);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        webView.getClass();
        str.getClass();
        str2.getClass();
        jsResult.getClass();
        a(ks2.n, str2, jsResult);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        webView.getClass();
        str.getClass();
        str2.getClass();
        jsResult.getClass();
        a(ks2.l, str2, jsResult);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        webView.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        jsPromptResult.getClass();
        this.a.n.L(new ls2(ks2.m, str2, str3), new ik3(jsPromptResult, (byte) 5));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        gh4 gh4Var;
        PermissionRequest permissionRequest2;
        uk ukVar = this.a;
        LinkedHashMap linkedHashMap = ukVar.r;
        permissionRequest.getClass();
        String[] resources = permissionRequest.getResources();
        resources.getClass();
        ArrayList<String> arrayList = new ArrayList();
        for (String str : resources) {
            if (uk.G.contains(str)) {
                arrayList.add(str);
            }
        }
        m35 m35Var = uk.C;
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : arrayList) {
            str2.getClass();
            ys5 ys5Var = str2.equals("android.webkit.resource.AUDIO_CAPTURE") ? ys5.l : str2.equals("android.webkit.resource.VIDEO_CAPTURE") ? ys5.k : null;
            if (ys5Var != null) {
                arrayList2.add(ys5Var);
            }
        }
        Set setN1 = is0.n1(arrayList2);
        if (setN1.isEmpty()) {
            permissionRequest.deny();
            return;
        }
        String string = UUID.randomUUID().toString();
        string.getClass();
        linkedHashMap.put(string, new gh4(permissionRequest, arrayList.toArray(new String[0])));
        lq5 lq5Var = ukVar.f;
        String string2 = permissionRequest.getOrigin().toString();
        string2.getClass();
        if (lq5Var.B(new m90(new zs5(string, string2, setN1))) || (gh4Var = (gh4) linkedHashMap.remove(string)) == null || (permissionRequest2 = (PermissionRequest) gh4Var.k) == null) {
            return;
        }
        permissionRequest2.deny();
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        permissionRequest.getClass();
        Set setEntrySet = this.a.r.entrySet();
        setEntrySet.getClass();
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getClass();
            if (qp2.o(((gh4) entry.getValue()).k, permissionRequest)) {
                it.remove();
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        webView.getClass();
        xy5 xy5Var = this.a.e;
        q90 q90VarA = q90.a((q90) xy5Var.getValue(), null, null, et2.o(i, 0, 100), i < 100, false, false, false, 0, null, null, 1011);
        xy5Var.getClass();
        xy5Var.j(null, q90VarA);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        webView.getClass();
        uk.p(this.a, null, str, 1);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        view.getClass();
        customViewCallback.getClass();
        uk ukVar = this.a;
        ukVar.c(true);
        String string = UUID.randomUUID().toString();
        string.getClass();
        ukVar.w = string;
        ukVar.v = customViewCallback;
        if (ukVar.f.B(new l90(new x90(view, string)))) {
            return;
        }
        ukVar.c(false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        List listV;
        ValueCallback valueCallback2;
        webView.getClass();
        valueCallback.getClass();
        fileChooserParams.getClass();
        uk ukVar = this.a;
        LinkedHashMap linkedHashMap = ukVar.t;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((ValueCallback) it.next()).onReceiveValue(null);
        }
        linkedHashMap.clear();
        String string = UUID.randomUUID().toString();
        string.getClass();
        linkedHashMap.put(string, valueCallback);
        m35 m35Var = u90.a;
        String[] acceptTypes = fileChooserParams.getAcceptTypes();
        acceptTypes.getClass();
        mj1 mj1Var = new mj1(new ez1(new fz1(new eg6(new i02(ix.r0(acceptTypes), new o20((byte) 6), ln5.r), new o20((byte) 7)), true, new m8(1, u90.a, m35.class, "matches", "matches(Ljava/lang/CharSequence;)Z", 0, (byte) 7))), new uc5((byte) 27));
        if (mj1Var.hasNext()) {
            Object next = mj1Var.next();
            if (mj1Var.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (mj1Var.hasNext()) {
                    arrayList.add(mj1Var.next());
                }
                listV = arrayList;
            } else {
                listV = qp2.V(next);
            }
        } else {
            listV = lq1.k;
        }
        if (listV.isEmpty()) {
            listV = qp2.V("*/*");
        }
        boolean zB = ukVar.f.B(new c90(new v90(string, listV, fileChooserParams.getMode() == 1, fileChooserParams.isCaptureEnabled())));
        if (!zB && (valueCallback2 = (ValueCallback) linkedHashMap.remove(string)) != null) {
            valueCallback2.onReceiveValue(null);
        }
        return zB;
    }
}
