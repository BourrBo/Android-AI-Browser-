package com.aibrowser.runtime;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class cc1 implements gw5 {
    public final bc1 a;
    public gw5 b;

    public cc1(bc1 bc1Var) {
        this.a = bc1Var;
    }

    @Override // com.aibrowser.runtime.gw5
    public final boolean a(SSLSocket sSLSocket) {
        return this.a.a(sSLSocket);
    }

    @Override // com.aibrowser.runtime.gw5
    public final boolean b() {
        return true;
    }

    @Override // com.aibrowser.runtime.gw5
    public final String c(SSLSocket sSLSocket) {
        gw5 gw5VarE = e(sSLSocket);
        if (gw5VarE != null) {
            return gw5VarE.c(sSLSocket);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.gw5
    public final void d(SSLSocket sSLSocket, String str, List list, xf0 xf0Var) {
        gw5 gw5VarE = e(sSLSocket);
        if (gw5VarE != null) {
            gw5VarE.d(sSLSocket, str, list, xf0Var);
        }
    }

    public final synchronized gw5 e(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.a(sSLSocket)) {
                this.b = this.a.e(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }
}
