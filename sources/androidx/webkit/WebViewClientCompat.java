package androidx.webkit;

import android.webkit.SafeBrowsingResponse;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.aibrowser.runtime.d14;
import com.aibrowser.runtime.ln3;
import com.aibrowser.runtime.ru6;
import com.aibrowser.runtime.su6;
import com.aibrowser.runtime.x60;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewClientBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WebViewClientCompat extends WebViewClient implements WebViewClientBoundaryInterface {
    public static final String[] a = {"VISUAL_STATE_CALLBACK", "RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_HTTP_ERROR", "SHOULD_OVERRIDE_WITH_REDIRECTS", "SAFE_BROWSING_HIT"};

    public void a(WebView webView, WebResourceRequest webResourceRequest, d14 d14Var) {
        WebResourceErrorBoundaryInterface webResourceErrorBoundaryInterface = (WebResourceErrorBoundaryInterface) d14Var.m;
        if (ru6.b("WEB_RESOURCE_ERROR_GET_CODE") && ru6.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION") && webResourceRequest.isForMainFrame()) {
            WebResourceError webResourceError = (WebResourceError) d14Var.l;
            if (webResourceError == null) {
                ln3 ln3Var = su6.a;
                webResourceError = (WebResourceError) ((WebkitToCompatConverterBoundaryInterface) ln3Var.l).convertWebResourceError(Proxy.getInvocationHandler(webResourceErrorBoundaryInterface));
                d14Var.l = webResourceError;
            }
            int errorCode = webResourceError.getErrorCode();
            WebResourceError webResourceError2 = (WebResourceError) d14Var.l;
            if (webResourceError2 == null) {
                ln3 ln3Var2 = su6.a;
                webResourceError2 = (WebResourceError) ((WebkitToCompatConverterBoundaryInterface) ln3Var2.l).convertWebResourceError(Proxy.getInvocationHandler(webResourceErrorBoundaryInterface));
                d14Var.l = webResourceError2;
            }
            onReceivedError(webView, errorCode, webResourceError2.getDescription().toString(), webResourceRequest.getUrl().toString());
        }
    }

    public void b(WebView webView, WebResourceRequest webResourceRequest, d14 d14Var) {
        if (!ru6.b("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL")) {
            throw ru6.a();
        }
        ru6.b.getClass();
        SafeBrowsingResponse safeBrowsingResponse = (SafeBrowsingResponse) d14Var.l;
        if (safeBrowsingResponse == null) {
            ln3 ln3Var = su6.a;
            safeBrowsingResponse = (SafeBrowsingResponse) ((WebkitToCompatConverterBoundaryInterface) ln3Var.l).convertSafeBrowsingResponse(Proxy.getInvocationHandler((SafeBrowsingResponseBoundaryInterface) d14Var.m));
            d14Var.l = safeBrowsingResponse;
        }
        safeBrowsingResponse.showInterstitial(true);
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return a;
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, InvocationHandler invocationHandler) {
        d14 d14Var = new d14((byte) 28, false);
        d14Var.m = (WebResourceErrorBoundaryInterface) x60.a(WebResourceErrorBoundaryInterface.class, invocationHandler);
        a(webView, webResourceRequest, d14Var);
    }

    @Override // org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, InvocationHandler invocationHandler) {
        d14 d14Var = new d14((byte) 15, false);
        d14Var.m = (SafeBrowsingResponseBoundaryInterface) x60.a(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
        b(webView, webResourceRequest, d14Var);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        d14 d14Var = new d14((byte) 28, false);
        d14Var.l = webResourceError;
        a(webView, webResourceRequest, d14Var);
    }

    @Override // android.webkit.WebViewClient
    public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        d14 d14Var = new d14((byte) 15, false);
        d14Var.l = safeBrowsingResponse;
        b(webView, webResourceRequest, d14Var);
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public final void onPageCommitVisible(WebView webView, String str) {
    }

    @Override // android.webkit.WebViewClient, org.chromium.support_lib_boundary.WebViewClientBoundaryInterface
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
    }
}
