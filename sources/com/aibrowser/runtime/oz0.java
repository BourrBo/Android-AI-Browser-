package com.aibrowser.runtime;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class oz0 implements gw5 {
    public static final mz0 a = new mz0();
    public static final boolean b;

    static {
        boolean z = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, nz0.class.getClassLoader());
            if (Conscrypt.isAvailable() && nz0.a()) {
                z = true;
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        b = z;
    }

    @Override // com.aibrowser.runtime.gw5
    public final boolean a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // com.aibrowser.runtime.gw5
    public final boolean b() {
        return b;
    }

    @Override // com.aibrowser.runtime.gw5
    public final String c(SSLSocket sSLSocket) {
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.gw5
    public final void d(SSLSocket sSLSocket, String str, List list, xf0 xf0Var) {
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            dc dcVar = jn4.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) lr0.c(list).toArray(new String[0]));
        }
    }
}
