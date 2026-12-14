package com.aibrowser.runtime;

import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lk8 {
    public static sd2 a(SSLSession sSLSession) throws IOException {
        List listM;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            lw.r("cipherSuite == null");
            return null;
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") || cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            lw.u("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        op0 op0VarN = op0.b.n(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            lw.r("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            lw.u("tlsVersion == NONE");
            return null;
        }
        ge6.l.getClass();
        ge6 ge6VarB = nb5.b(protocol);
        try {
            listM = mz6.m(sSLSession.getPeerCertificates());
        } catch (SSLPeerUnverifiedException unused) {
            listM = lq1.k;
        }
        return new sd2(ge6VarB, op0VarN, mz6.m(sSLSession.getLocalCertificates()), new rd2(listM, (byte) 0));
    }
}
