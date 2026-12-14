package com.aibrowser.runtime;

import java.security.KeyPair;
import java.security.cert.X509Certificate;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class le2 {
    public final KeyPair a;
    public final X509Certificate b;

    static {
        Pattern.compile("-----BEGIN ([!-,.-~ ]*)-----([^-]*)-----END \\1-----").getClass();
    }

    public le2(KeyPair keyPair, X509Certificate x509Certificate) {
        this.a = keyPair;
        this.b = x509Certificate;
    }
}
