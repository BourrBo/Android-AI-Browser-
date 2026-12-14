package com.aibrowser.runtime;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rj1 implements uj1 {
    @Override // com.aibrowser.runtime.uj1
    public final qj3 a(tj1 tj1Var) {
        dc dcVar = jn4.a;
        jn4.a.getClass();
        return new qj3(p56.l, cl2.b, tj1Var);
    }

    @Override // com.aibrowser.runtime.uj1
    public final List b(String str) throws UnknownHostException {
        str.getClass();
        dc dcVar = jn4.a;
        jn4.a.getClass();
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            allByName.getClass();
            return ix.d1(allByName);
        } catch (NullPointerException e) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
            unknownHostException.initCause(e);
            throw unknownHostException;
        }
    }

    public final String toString() {
        return "Dns.SYSTEM";
    }
}
