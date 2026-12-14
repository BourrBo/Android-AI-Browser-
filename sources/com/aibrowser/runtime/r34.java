package com.aibrowser.runtime;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class r34 implements sj0 {
    public static final List H = mz6.f(nx4.HTTP_2, nx4.HTTP_1_1);
    public static final List I = mz6.f(xy0.e, xy0.f);
    public final int A;
    public final int B;
    public final int C;
    public final long D;
    public final fr2 E;
    public final p56 F;
    public final sj3 G;
    public final o a;
    public final List b;
    public final List c;
    public final b35 d;
    public final boolean e;
    public final boolean f;
    public final sr8 g;
    public final boolean h;
    public final boolean i;
    public final sr8 j;
    public final qi0 k;
    public final uj1 l;
    public final Proxy m;
    public final ProxySelector n;
    public final sr8 o;
    public final SocketFactory p;
    public final SSLSocketFactory q;
    public final X509TrustManager r;
    public final List s;
    public final List t;
    public final HostnameVerifier u;
    public final ym0 v;
    public final gc8 w;
    public final int x;
    public final int y;
    public final int z;

    public r34(q34 q34Var) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelectorX;
        X509TrustManager x509TrustManagerG;
        SSLSocketFactory sSLSocketFactoryC;
        gc8 gc8VarD;
        this.a = q34Var.j();
        this.b = mz6.l(q34Var.q());
        this.c = mz6.l(q34Var.s());
        this.d = q34Var.l();
        this.e = q34Var.z();
        this.f = q34Var.m();
        this.g = q34Var.a();
        this.h = q34Var.n();
        this.i = q34Var.o();
        this.j = q34Var.i();
        this.k = q34Var.b();
        this.l = q34Var.k();
        this.m = q34Var.v();
        if (q34Var.v() != null) {
            proxySelectorX = x04.a;
        } else {
            proxySelectorX = q34Var.x();
            if (proxySelectorX == null && (proxySelectorX = ProxySelector.getDefault()) == null) {
                proxySelectorX = x04.a;
            }
        }
        this.n = proxySelectorX;
        this.o = q34Var.w();
        this.p = q34Var.B();
        List listH = q34Var.h();
        this.s = listH;
        this.t = q34Var.u();
        this.u = q34Var.p();
        this.x = q34Var.c();
        this.y = q34Var.f();
        this.z = q34Var.y();
        this.A = q34Var.F();
        this.B = q34Var.t();
        this.C = q34Var.E();
        this.D = q34Var.r();
        fr2 fr2VarA = q34Var.A();
        this.E = fr2VarA == null ? new fr2((byte) 20) : fr2VarA;
        p56 p56VarD = q34Var.D();
        this.F = p56VarD == null ? p56.l : p56VarD;
        sj3 sj3VarG = q34Var.g();
        if (sj3VarG == null) {
            sj3VarG = new sj3((byte) 11);
            q34Var.H(sj3VarG);
        }
        this.G = sj3VarG;
        if (listH != null && listH.isEmpty()) {
            this.q = null;
            this.w = null;
            this.r = null;
            this.v = ym0.c;
            sSLSocketFactoryC = null;
            gc8VarD = null;
            x509TrustManagerG = null;
            break;
        }
        Iterator it = listH.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.q = null;
                this.w = null;
                this.r = null;
                this.v = ym0.c;
                sSLSocketFactoryC = null;
                gc8VarD = null;
                x509TrustManagerG = null;
                break;
            }
            if (((xy0) it.next()).c()) {
                if (q34Var.C() != null) {
                    sSLSocketFactoryC = q34Var.C();
                    this.q = sSLSocketFactoryC;
                    gc8VarD = q34Var.d();
                    gc8VarD.getClass();
                    this.w = gc8VarD;
                    x509TrustManagerG = q34Var.G();
                    x509TrustManagerG.getClass();
                    this.r = x509TrustManagerG;
                    this.v = q34Var.e().b(gc8VarD);
                    break;
                }
                dc dcVar = jn4.a;
                jn4.a.getClass();
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                trustManagers.getClass();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                        this.r = x509TrustManager;
                        dc dcVar2 = jn4.a;
                        dcVar2.getClass();
                        try {
                            SSLContext sSLContextC = dcVar2.c();
                            sSLContextC.init(null, new TrustManager[]{x509TrustManager}, null);
                            SSLSocketFactory socketFactory = sSLContextC.getSocketFactory();
                            socketFactory.getClass();
                            this.q = socketFactory;
                            gc8 gc8VarA = dc8.a(x509TrustManager);
                            this.w = gc8VarA;
                            this.v = q34Var.e().b(gc8VarA);
                            x509TrustManagerG = x509TrustManager;
                            sSLSocketFactoryC = socketFactory;
                            gc8VarD = gc8VarA;
                            break;
                        } catch (GeneralSecurityException e) {
                            throw new AssertionError("No System TLS: " + e, e);
                        }
                    }
                }
                String string = Arrays.toString(trustManagers);
                string.getClass();
                zu3.e("Unexpected default trust managers: ".concat(string));
                throw null;
            }
        }
        List list = this.c;
        List list2 = this.b;
        list2.getClass();
        if (list2.contains(null)) {
            zu3.g("Null interceptor: ", list2);
            throw null;
        }
        list.getClass();
        if (list.contains(null)) {
            zu3.g("Null network interceptor: ", list);
            throw null;
        }
        List list3 = this.s;
        if (list3 == null || !list3.isEmpty()) {
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                if (((xy0) it2.next()).c()) {
                    if (sSLSocketFactoryC == null) {
                        lw.r("sslSocketFactory == null");
                        throw null;
                    }
                    if (gc8VarD == null) {
                        lw.r("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManagerG != null) {
                        return;
                    }
                    lw.r("x509TrustManager == null");
                    throw null;
                }
            }
        }
        if (sSLSocketFactoryC != null) {
            lw.r("Check failed.");
            throw null;
        }
        if (gc8VarD != null) {
            lw.r("Check failed.");
            throw null;
        }
        if (x509TrustManagerG != null) {
            lw.r("Check failed.");
            throw null;
        }
        if (qp2.o(this.v, ym0.c)) {
            return;
        }
        lw.r("Check failed.");
        throw null;
    }

    @Override // com.aibrowser.runtime.sj0
    public final sz4 a(t45 t45Var) {
        t45Var.getClass();
        return new sz4(this, t45Var);
    }
}
