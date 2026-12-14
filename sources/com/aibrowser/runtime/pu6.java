package com.aibrowser.runtime;

import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pu6 {
    public static final WeakHashMap a;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = new WeakHashMap();
    }

    public static ud5 a(WebView webView, String str, Set set) {
        if (!ru6.d.a()) {
            throw ru6.a();
        }
        uu6 uu6VarB = b(webView);
        return new ud5((ScriptHandlerBoundaryInterface) x60.a(ScriptHandlerBoundaryInterface.class, uu6VarB.a.addDocumentStartJavaScript(str, (String[]) set.toArray(new String[0]))));
    }

    public static uu6 b(WebView webView) {
        if (!ru6.f.a()) {
            return new uu6(tu6.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = a;
        uu6 uu6Var = (uu6) weakHashMap.get(webView);
        if (uu6Var != null) {
            return uu6Var;
        }
        uu6 uu6Var2 = new uu6(tu6.a.createWebView(webView));
        weakHashMap.put(webView, uu6Var2);
        return uu6Var2;
    }
}
