package com.aibrowser.runtime;

import android.net.http.X509TrustManagerExtensions;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i68 {
    public static final long a(long j, int i, int i2, int i3) {
        int i4;
        int iG = zb6.g(j);
        int iF = zb6.f(j);
        if (iF < i) {
            return j;
        }
        if (iG <= i && i2 <= iF) {
            i4 = i3 - (i2 - i);
            if (iG == iF) {
            }
            i = iF + i4;
            return fo2.d(iG, i);
        }
        if (iG > i && iF < i2) {
            i += i3;
            iG = i;
        } else if (iG >= i2) {
            i4 = i3 - (i2 - i);
        } else if (i < iG) {
            iG = i + i3;
            i = (i3 - (i2 - i)) + iF;
        }
        return fo2.d(iG, i);
        iG += i4;
        i = iF + i4;
        return fo2.d(iG, i);
    }

    public static wc b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        if (x509TrustManagerExtensions != null) {
            return new wc(x509TrustManager, x509TrustManagerExtensions);
        }
        return null;
    }

    public static final void c(k76 k76Var, int i, int i2) {
        k76Var.g(fo2.d(et2.o(i, 0, k76Var.l.length()), et2.o(i2, 0, k76Var.l.length())));
    }
}
