package com.aibrowser.runtime;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x04 extends ProxySelector {
    public static final x04 a = new x04();

    @Override // java.net.ProxySelector
    public final List select(URI uri) {
        if (uri != null) {
            return qp2.V(Proxy.NO_PROXY);
        }
        lw.n("uri must not be null");
        return null;
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }
}
