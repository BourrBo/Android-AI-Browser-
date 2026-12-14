package com.aibrowser.runtime;

import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dc8 {
    public static gc8 a(X509TrustManager x509TrustManager) {
        dc dcVar = jn4.a;
        return jn4.a.a(x509TrustManager);
    }

    public static boolean b(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }
}
