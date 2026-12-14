package com.aibrowser.runtime;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c05 {
    public final sz4 a;
    public final ArrayList b;
    public final int c;
    public final ld1 d;
    public final t45 e;
    public final int f;
    public final int g;
    public final int h;
    public final sr8 i;
    public final qi0 j;
    public final ym0 k;
    public final sj3 l;
    public final sr8 m;
    public final uj1 n;
    public final HostnameVerifier o;
    public final Proxy p;
    public final sr8 q;
    public final ProxySelector r;
    public final boolean s;
    public final SocketFactory t;
    public final SSLSocketFactory u;
    public final X509TrustManager v;
    public final gc8 w;
    public int x;

    public c05(sz4 sz4Var, ArrayList arrayList, int i, ld1 ld1Var, t45 t45Var, int i2, int i3, int i4, sr8 sr8Var, qi0 qi0Var, ym0 ym0Var, sj3 sj3Var, sr8 sr8Var2, uj1 uj1Var, HostnameVerifier hostnameVerifier, Proxy proxy, sr8 sr8Var3, ProxySelector proxySelector, boolean z, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager, gc8 gc8Var) {
        t45Var.getClass();
        sr8Var.getClass();
        ym0Var.getClass();
        sj3Var.getClass();
        sr8Var2.getClass();
        uj1Var.getClass();
        hostnameVerifier.getClass();
        sr8Var3.getClass();
        proxySelector.getClass();
        socketFactory.getClass();
        this.a = sz4Var;
        this.b = arrayList;
        this.c = i;
        this.d = ld1Var;
        this.e = t45Var;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = sr8Var;
        this.j = qi0Var;
        this.k = ym0Var;
        this.l = sj3Var;
        this.m = sr8Var2;
        this.n = uj1Var;
        this.o = hostnameVerifier;
        this.p = proxy;
        this.q = sr8Var3;
        this.r = proxySelector;
        this.s = z;
        this.t = socketFactory;
        this.u = sSLSocketFactory;
        this.v = x509TrustManager;
        this.w = gc8Var;
    }

    public static c05 a(c05 c05Var, int i, ld1 ld1Var, t45 t45Var, int i2) {
        int i3 = (i2 & 1) != 0 ? c05Var.c : i;
        ld1 ld1Var2 = (i2 & 2) != 0 ? c05Var.d : ld1Var;
        t45 t45Var2 = (i2 & 4) != 0 ? c05Var.e : t45Var;
        int i4 = c05Var.f;
        int i5 = c05Var.g;
        int i6 = c05Var.h;
        sr8 sr8Var = c05Var.i;
        qi0 qi0Var = c05Var.j;
        ym0 ym0Var = c05Var.k;
        sj3 sj3Var = c05Var.l;
        sr8 sr8Var2 = c05Var.m;
        uj1 uj1Var = c05Var.n;
        HostnameVerifier hostnameVerifier = c05Var.o;
        Proxy proxy = c05Var.p;
        sr8 sr8Var3 = c05Var.q;
        ProxySelector proxySelector = c05Var.r;
        boolean z = c05Var.s;
        SocketFactory socketFactory = c05Var.t;
        SSLSocketFactory sSLSocketFactory = c05Var.u;
        X509TrustManager x509TrustManager = c05Var.v;
        gc8 gc8Var = c05Var.w;
        t45Var2.getClass();
        sr8Var.getClass();
        ym0Var.getClass();
        sj3Var.getClass();
        sr8Var2.getClass();
        uj1Var.getClass();
        hostnameVerifier.getClass();
        sr8Var3.getClass();
        proxySelector.getClass();
        socketFactory.getClass();
        return new c05(c05Var.a, c05Var.b, i3, ld1Var2, t45Var2, i4, i5, i6, sr8Var, qi0Var, ym0Var, sj3Var, sr8Var2, uj1Var, hostnameVerifier, proxy, sr8Var3, proxySelector, z, socketFactory, sSLSocketFactory, x509TrustManager, gc8Var);
    }

    public final t55 b(t45 t45Var) {
        t45Var.getClass();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = this.c;
        if (i >= size) {
            lw.r("Check failed.");
            return null;
        }
        this.x++;
        ld1 ld1Var = this.d;
        if (ld1Var != null) {
            g05 g05VarC = ((nv1) ld1Var.d).c();
            zh2 zh2Var = t45Var.a;
            g05VarC.getClass();
            zh2Var.getClass();
            zh2 zh2Var2 = g05VarC.j.i;
            if (zh2Var.e != zh2Var2.e || !qp2.o(zh2Var.d, zh2Var2.d)) {
                lw.p("network interceptor ", arrayList.get(i - 1), " must retain the same host and port");
                return null;
            }
            if (this.x != 1) {
                lw.p("network interceptor ", arrayList.get(i - 1), " must call proceed() exactly once");
                return null;
            }
        }
        int i2 = i + 1;
        c05 c05VarA = a(this, i2, null, t45Var, 2097146);
        qo2 qo2Var = (qo2) arrayList.get(i);
        t55 t55VarA = qo2Var.a(c05VarA);
        if (t55VarA == null) {
            throw new NullPointerException("interceptor " + qo2Var + " returned null");
        }
        if (ld1Var == null || i2 >= arrayList.size() || c05VarA.x == 1) {
            return t55VarA;
        }
        lw.p("network interceptor ", qo2Var, " must call proceed() exactly once");
        return null;
    }
}
