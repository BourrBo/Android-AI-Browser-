package com.aibrowser.runtime;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ca5 {
    public final f6 a;
    public final Proxy b;
    public final InetSocketAddress c;
    public final xf0 d;

    public ca5(f6 f6Var, Proxy proxy, InetSocketAddress inetSocketAddress, xf0 xf0Var) {
        f6Var.getClass();
        proxy.getClass();
        inetSocketAddress.getClass();
        this.a = f6Var;
        this.b = proxy;
        this.c = inetSocketAddress;
        this.d = xf0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ca5)) {
            return false;
        }
        ca5 ca5Var = (ca5) obj;
        return qp2.o(ca5Var.a, this.a) && qp2.o(ca5Var.b, this.b) && qp2.o(ca5Var.c, this.c) && qp2.o(ca5Var.d, this.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + 527) * 31)) * 31)) * 31;
        xf0 xf0Var = this.d;
        return iHashCode + (xf0Var != null ? xf0Var.hashCode() : 0);
    }

    public final String toString() {
        String hostAddress;
        StringBuilder sb = new StringBuilder();
        f6 f6Var = this.a;
        zh2 zh2Var = f6Var.i;
        zh2 zh2Var2 = f6Var.i;
        String str = zh2Var.d;
        InetSocketAddress inetSocketAddress = this.c;
        InetAddress address = inetSocketAddress.getAddress();
        String strB = (address == null || (hostAddress = address.getHostAddress()) == null) ? null : iz6.b(hostAddress);
        if (j06.g0(str, ':')) {
            sb.append("[");
            sb.append(str);
            sb.append("]");
        } else {
            sb.append(str);
        }
        if (zh2Var2.e != inetSocketAddress.getPort() || str.equals(strB)) {
            sb.append(":");
            sb.append(zh2Var2.e);
        }
        if (!str.equals(strB)) {
            if (qp2.o(this.b, Proxy.NO_PROXY)) {
                sb.append(" at ");
            } else {
                sb.append(" via proxy ");
            }
            if (strB == null) {
                sb.append("<unresolved>");
            } else if (j06.g0(strB, ':')) {
                sb.append("[");
                sb.append(strB);
                sb.append("]");
            } else {
                sb.append(strB);
            }
            sb.append(":");
            sb.append(inetSocketAddress.getPort());
        }
        if (this.d != null) {
            sb.append(" with ECH");
        }
        return sb.toString();
    }
}
