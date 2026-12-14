package com.aibrowser.runtime;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class u60 implements gw5 {
    public static final s60 a = new s60();
    public static final boolean b;

    static {
        boolean z = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, t60.class.getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        b = z;
    }

    @Override // com.aibrowser.runtime.gw5
    public final boolean a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // com.aibrowser.runtime.gw5
    public final boolean b() {
        return b;
    }

    @Override // com.aibrowser.runtime.gw5
    public final String c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null || applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // com.aibrowser.runtime.gw5
    public final void d(SSLSocket sSLSocket, String str, List list, xf0 xf0Var) {
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            dc dcVar = jn4.a;
            parameters.setApplicationProtocols((String[]) lr0.c(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
