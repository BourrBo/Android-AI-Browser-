package com.aibrowser.runtime;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f6 {
    public final uj1 a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final ym0 e;
    public final sr8 f;
    public final Proxy g;
    public final ProxySelector h;
    public final zh2 i;
    public final List j;
    public final List k;

    public f6(String str, int i, uj1 uj1Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, ym0 ym0Var, sr8 sr8Var, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        uj1Var.getClass();
        socketFactory.getClass();
        sr8Var.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.a = uj1Var;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = ym0Var;
        this.f = sr8Var;
        this.g = proxy;
        this.h = proxySelector;
        yh2 yh2Var = new yh2();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            yh2Var.a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                lw.n("unexpected scheme: ".concat(str2));
                throw null;
            }
            yh2Var.a = "https";
        }
        String strB = iz6.b(yu7.d(0, 0, 7, str));
        if (strB == null) {
            lw.n("unexpected host: ".concat(str));
            throw null;
        }
        yh2Var.d = strB;
        if (1 > i || i >= 65536) {
            lw.e(ps4.h(i, "unexpected port: "));
            throw null;
        }
        yh2Var.e = i;
        this.i = yh2Var.b();
        this.j = mz6.l(list);
        this.k = mz6.l(list2);
    }

    public final boolean a(f6 f6Var) {
        return qp2.o(this.a, f6Var.a) && qp2.o(this.f, f6Var.f) && this.j.equals(f6Var.j) && this.k.equals(f6Var.k) && qp2.o(this.h, f6Var.h) && qp2.o(this.g, f6Var.g) && qp2.o(this.c, f6Var.c) && qp2.o(this.d, f6Var.d) && qp2.o(this.e, f6Var.e) && this.i.e == f6Var.i.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f6)) {
            return false;
        }
        f6 f6Var = (f6) obj;
        return this.i.equals(f6Var.i) && a(f6Var);
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((Objects.hashCode(this.g) + ((this.h.hashCode() + gt2.e(gt2.e((this.f.hashCode() + ((this.a.hashCode() + ps4.c(527, this.i.i, 31)) * 31)) * 31, 31, this.j), 31, this.k)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        zh2 zh2Var = this.i;
        sb.append(zh2Var.d);
        sb.append(':');
        sb.append(zh2Var.e);
        sb.append(", ");
        Proxy proxy = this.g;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.h;
        }
        return l8.j(sb, str, '}');
    }
}
