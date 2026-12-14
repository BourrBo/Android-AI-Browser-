package com.aibrowser.runtime;

import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tk implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl0 b;
    public final /* synthetic */ uk c;

    public /* synthetic */ tk(jl0 jl0Var, uk ukVar, byte b) {
        this.a = b;
        this.b = jl0Var;
        this.c = ukVar;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) throws ni1 {
        gu6 gu6Var;
        byte b = this.a;
        jl0 jl0Var = this.b;
        uk ukVar = this.c;
        switch (b) {
            case 0:
                String str = (String) obj;
                if (jl0Var.s() instanceof j04) {
                    m35 m35Var = uk.C;
                    str.getClass();
                    String string = j06.K0(m78.a(str)).toString();
                    String url = ukVar.B.getUrl();
                    if (url == null) {
                        url = "";
                    }
                    ou6 ou6VarA = vk.a(url);
                    ou6 ou6VarA2 = vk.a(string);
                    if (ou6VarA != null && ou6VarA.equals(ou6VarA2) && ou6VarA.a.equals("https")) {
                        String userAgentString = ukVar.B.getSettings().getUserAgentString();
                        gu6Var = new gu6(url, string, userAgentString != null ? userAgentString : "", CookieManager.getInstance().getCookie(string));
                    } else {
                        gu6Var = null;
                    }
                    jl0Var.resumeWith(gu6Var);
                    break;
                }
                break;
            default:
                String str2 = (String) obj;
                WebView webView = ukVar.B;
                if (jl0Var.s() instanceof j04) {
                    m35 m35Var2 = uk.C;
                    str2.getClass();
                    String strA = m78.a(str2);
                    String url2 = webView.getUrl();
                    if (url2 == null) {
                        url2 = "";
                    }
                    String title = webView.getTitle();
                    jl0Var.resumeWith(new gz4(url2, title != null ? title : "", strA));
                    break;
                }
                break;
        }
    }
}
