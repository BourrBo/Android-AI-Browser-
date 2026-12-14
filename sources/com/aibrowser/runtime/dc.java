package com.aibrowser.runtime;

import android.content.Context;
import android.os.StrictMode;
import android.util.Log;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import javax.net.ssl.SSLContext;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class dc extends jn4 {
    public Context c;
    public final ArrayList d;

    public dc() {
        ArrayList arrayListI0 = ix.I0(new gw5[]{v58.a(), new ec(), new cc1(pi.e), new cc1(oz0.a), new cc1(u60.a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListI0) {
            if (((gw5) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.d = arrayList;
    }

    public final gc8 a(X509TrustManager x509TrustManager) {
        wc wcVarB = i68.b(x509TrustManager);
        if (wcVarB != null) {
            return wcVarB;
        }
        StrictMode.noteSlowCall("buildTrustRootIndex");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        return new y10(new p30((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length)));
    }

    public final void b(String str, int i, Throwable th) {
        if (i == 5) {
            e78.d();
            Log.w("OkHttp", str, th);
        } else {
            e78.d();
            Log.i("OkHttp", str, th);
        }
    }

    public final SSLContext c() throws NoSuchAlgorithmException {
        StrictMode.noteSlowCall("newSSLContext");
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.getClass();
        return sSLContext;
    }
}
