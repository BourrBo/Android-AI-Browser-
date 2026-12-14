package com.aibrowser.runtime;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mz0 implements bc1 {
    @Override // com.aibrowser.runtime.bc1
    public final boolean a(SSLSocket sSLSocket) {
        return oz0.b && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // com.aibrowser.runtime.bc1
    public final gw5 e(SSLSocket sSLSocket) {
        return new oz0();
    }
}
