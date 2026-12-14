package com.aibrowser.runtime;

import android.net.ssl.EchConfigList;
import android.os.Build;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oy0 implements ha5, lv1 {
    public final p56 a;
    public final yo1 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final boolean h;
    public final sz4 i;
    public final g05 j;
    public final ca5 k;
    public final List l;
    public final t45 m;
    public final int n;
    public final boolean o;
    public final io1 p;
    public volatile boolean q;
    public Socket r;
    public Socket s;
    public sd2 t;
    public nx4 u;
    public oz5 v;
    public tz4 w;

    public oy0(p56 p56Var, yo1 yo1Var, int i, int i2, int i3, int i4, int i5, boolean z, sz4 sz4Var, g05 g05Var, ca5 ca5Var, List list, t45 t45Var, int i6, boolean z2, io1 io1Var) {
        p56Var.getClass();
        ca5Var.getClass();
        this.a = p56Var;
        this.b = yo1Var;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = z;
        this.i = sz4Var;
        this.j = g05Var;
        this.k = ca5Var;
        this.l = list;
        this.m = t45Var;
        this.n = i6;
        this.o = z2;
        this.p = io1Var;
    }

    public static oy0 l(oy0 oy0Var, ca5 ca5Var, int i, boolean z, io1 io1Var, int i2) {
        return new oy0(oy0Var.a, oy0Var.b, oy0Var.c, oy0Var.d, oy0Var.e, oy0Var.f, oy0Var.g, oy0Var.h, oy0Var.i, oy0Var.j, (i2 & 1) != 0 ? oy0Var.k : ca5Var, oy0Var.l, oy0Var.m, (i2 & 8) != 0 ? oy0Var.n : i, (i2 & 16) != 0 ? oy0Var.o : z, (i2 & 32) != 0 ? oy0Var.p : io1Var);
    }

    @Override // com.aibrowser.runtime.ha5
    public final ha5 a() {
        return new oy0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p);
    }

    @Override // com.aibrowser.runtime.ha5
    public final tz4 b() {
        fr2 fr2Var = this.i.k.E;
        ca5 ca5Var = this.k;
        synchronized (fr2Var) {
            ca5Var.getClass();
            ((LinkedHashSet) fr2Var.l).remove(ca5Var);
        }
        tz4 tz4Var = this.w;
        tz4Var.getClass();
        this.k.getClass();
        q65 q65VarD = this.j.d(this, this.l);
        if (q65VarD != null) {
            return q65VarD.a;
        }
        synchronized (tz4Var) {
            yo1 yo1Var = this.b;
            TimeZone timeZone = mz6.a;
            ((ConcurrentLinkedQueue) yo1Var.d).add(tz4Var);
            ((o56) yo1Var.b).g((ii1) yo1Var.c, 0L);
            this.i.a(tz4Var);
        }
        this.i.n.getClass();
        return tz4Var;
    }

    @Override // com.aibrowser.runtime.ha5
    public final boolean c() {
        return this.u != null;
    }

    @Override // com.aibrowser.runtime.ha5
    public final void cancel() {
        this.q = true;
        Socket socket = this.r;
        if (socket != null) {
            mz6.c(socket);
        }
    }

    @Override // com.aibrowser.runtime.ha5
    public final ga5 e() {
        Socket socket;
        Socket socket2;
        if (this.r != null) {
            lw.r("TCP already connected");
            return null;
        }
        this.i.C.add(this);
        boolean z = false;
        try {
            try {
                cv1 cv1Var = this.i.n;
                ca5 ca5Var = this.k;
                InetSocketAddress inetSocketAddress = ca5Var.c;
                Proxy proxy = ca5Var.b;
                cv1Var.getClass();
                inetSocketAddress.getClass();
                proxy.getClass();
                this.k.getClass();
                i();
                z = true;
                ga5 ga5Var = new ga5(this, (Throwable) null, 6);
                this.i.C.remove(this);
                return ga5Var;
            } catch (IOException e) {
                ca5 ca5Var2 = this.k;
                if (ca5Var2.a.g == null && ca5Var2.b.type() != Proxy.Type.DIRECT) {
                    f6 f6Var = this.k.a;
                    f6Var.h.connectFailed(f6Var.i.j(), this.k.b.address(), e);
                }
                cv1 cv1Var2 = this.i.n;
                ca5 ca5Var3 = this.k;
                InetSocketAddress inetSocketAddress2 = ca5Var3.c;
                Proxy proxy2 = ca5Var3.b;
                cv1Var2.getClass();
                inetSocketAddress2.getClass();
                proxy2.getClass();
                this.k.getClass();
                ga5 ga5Var2 = new ga5(this, e, 2);
                this.i.C.remove(this);
                if (!z && (socket2 = this.r) != null) {
                    mz6.c(socket2);
                }
                return ga5Var2;
            }
        } catch (Throwable th) {
            this.i.C.remove(this);
            if (!z && (socket = this.r) != null) {
                mz6.c(socket);
            }
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.ha5
    public final ga5 g() throws Throwable {
        Socket socket = this.r;
        if (socket == null) {
            lw.n("TCP not connected");
            return null;
        }
        if (c()) {
            lw.r("already connected");
            return null;
        }
        List list = this.k.a.k;
        this.i.C.add(this);
        boolean z = false;
        try {
            try {
                if (this.m != null) {
                    ga5 ga5VarK = k();
                    if (ga5VarK.c != null) {
                        this.i.C.remove(this);
                        Socket socket2 = this.s;
                        if (socket2 != null) {
                            mz6.c(socket2);
                        }
                        mz6.c(socket);
                        return ga5VarK;
                    }
                }
                f6 f6Var = this.k.a;
                if (f6Var.c != null) {
                    oz5 oz5Var = this.v;
                    if (oz5Var == null) {
                        qp2.m0("socket");
                        throw null;
                    }
                    if (((oz4) oz5Var.m).l.w()) {
                        oz5 oz5Var2 = this.v;
                        if (oz5Var2 == null) {
                            qp2.m0("socket");
                            throw null;
                        }
                        if (((nz4) oz5Var2.n).l.w()) {
                            this.i.n.getClass();
                            f6 f6Var2 = this.k.a;
                            SSLSocketFactory sSLSocketFactory = f6Var2.c;
                            zh2 zh2Var = f6Var2.i;
                            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, zh2Var.d, zh2Var.e, true);
                            socketCreateSocket.getClass();
                            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
                            oy0 oy0VarO = o(list, sSLSocket);
                            xy0 xy0Var = (xy0) list.get(oy0VarO.n);
                            xy0Var.a(sSLSocket, oy0VarO.o);
                            try {
                                j(sSLSocket, xy0Var);
                                this.i.n.getClass();
                            } catch (SSLException e) {
                                oy0VarO.n(list, sSLSocket, e);
                                throw e;
                            }
                        }
                    }
                    throw new IOException("TLS tunnel buffered too many bytes!");
                }
                this.s = socket;
                List list2 = f6Var.j;
                nx4 nx4Var = nx4.H2_PRIOR_KNOWLEDGE;
                if (!list2.contains(nx4Var)) {
                    nx4Var = nx4.HTTP_1_1;
                }
                this.u = nx4Var;
                p56 p56Var = this.a;
                yo1 yo1Var = this.b;
                ca5 ca5Var = this.k;
                Socket socket3 = this.s;
                socket3.getClass();
                sd2 sd2Var = this.t;
                nx4 nx4Var2 = this.u;
                nx4Var2.getClass();
                oz5 oz5Var3 = this.v;
                if (oz5Var3 == null) {
                    qp2.m0("socket");
                    throw null;
                }
                tz4 tz4Var = new tz4(p56Var, yo1Var, ca5Var, socket, socket3, sd2Var, nx4Var2, oz5Var3, this.g);
                this.w = tz4Var;
                tz4Var.i();
                cv1 cv1Var = this.i.n;
                ca5 ca5Var2 = this.k;
                InetSocketAddress inetSocketAddress = ca5Var2.c;
                Proxy proxy = ca5Var2.b;
                cv1Var.getClass();
                inetSocketAddress.getClass();
                proxy.getClass();
                try {
                    ga5 ga5Var = new ga5(this, (Throwable) null, 6);
                    this.i.C.remove(this);
                    return ga5Var;
                } catch (IOException e2) {
                    e = e2;
                    z = true;
                    cv1 cv1Var2 = this.i.n;
                    ca5 ca5Var3 = this.k;
                    InetSocketAddress inetSocketAddress2 = ca5Var3.c;
                    Proxy proxy2 = ca5Var3.b;
                    cv1Var2.getClass();
                    inetSocketAddress2.getClass();
                    proxy2.getClass();
                    this.k.getClass();
                    ga5 ga5Var2 = new ga5(this, (oy0) null, e);
                    this.i.C.remove(this);
                    if (!z) {
                        Socket socket4 = this.s;
                        if (socket4 != null) {
                            mz6.c(socket4);
                        }
                        mz6.c(socket);
                    }
                    return ga5Var2;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    this.i.C.remove(this);
                    if (!z) {
                        Socket socket5 = this.s;
                        if (socket5 != null) {
                            mz6.c(socket5);
                        }
                        mz6.c(socket);
                    }
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.aibrowser.runtime.lv1
    public final ca5 h() {
        return this.k;
    }

    public final void i() throws IOException {
        Socket socketCreateSocket;
        Proxy.Type type = this.k.b.type();
        int i = type == null ? -1 : ny0.a[type.ordinal()];
        if (i == 1 || i == 2) {
            socketCreateSocket = this.k.a.b.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(this.k.b);
        }
        this.r = socketCreateSocket;
        if (this.q) {
            lw.u("canceled");
            return;
        }
        socketCreateSocket.setSoTimeout(this.f);
        try {
            dc dcVar = jn4.a;
            dc dcVar2 = jn4.a;
            InetSocketAddress inetSocketAddress = this.k.c;
            int i2 = this.e;
            dcVar2.getClass();
            inetSocketAddress.getClass();
            socketCreateSocket.connect(inetSocketAddress, i2);
            try {
                this.v = new oz5(new o(socketCreateSocket));
            } catch (NullPointerException e) {
                if (qp2.o(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.k.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void j(SSLSocket sSLSocket, xy0 xy0Var) {
        nx4 nx4VarH0;
        Object next;
        Object next2;
        f6 f6Var = this.k.a;
        try {
            String strC = null;
            if (xy0Var.b) {
                dc dcVar = jn4.a;
                dc dcVar2 = jn4.a;
                String str = f6Var.i.d;
                List list = f6Var.j;
                xf0 xf0Var = this.k.d;
                dcVar2.getClass();
                Iterator it = dcVar2.d.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!((gw5) next2).a(sSLSocket));
                gw5 gw5Var = (gw5) next2;
                if (gw5Var != null) {
                    gw5Var.d(sSLSocket, str, list, xf0Var);
                }
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            session.getClass();
            sd2 sd2VarA = lk8.a(session);
            HostnameVerifier hostnameVerifier = f6Var.d;
            hostnameVerifier.getClass();
            if (!hostnameVerifier.verify(f6Var.i.d, session)) {
                List listA = sd2VarA.a();
                if (listA.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + f6Var.i.d + " not verified (no certificates)");
                }
                Object obj = listA.get(0);
                obj.getClass();
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder();
                sb.append("\n            |Hostname ");
                sb.append(f6Var.i.d);
                sb.append(" not verified:\n            |    certificate: ");
                ym0 ym0Var = ym0.c;
                sb.append(hc8.a(x509Certificate));
                sb.append("\n            |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n            |    subjectAltNames: ");
                sb.append(is0.T0(m34.a(x509Certificate, 7), m34.a(x509Certificate, 2)));
                sb.append("\n            ");
                throw new SSLPeerUnverifiedException(k06.O(sb.toString()));
            }
            ym0 ym0Var2 = f6Var.e;
            ym0Var2.getClass();
            sd2 sd2Var = new sd2(sd2VarA.a, sd2VarA.b, sd2VarA.c, new f30(ym0Var2, sd2VarA, f6Var, (byte) 5));
            this.t = sd2Var;
            ym0Var2.a(new s6(sd2Var, (byte) 16), f6Var.i.d);
            if (xy0Var.b) {
                dc dcVar3 = jn4.a;
                dc dcVar4 = jn4.a;
                dcVar4.getClass();
                Iterator it2 = dcVar4.d.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!((gw5) next).a(sSLSocket));
                gw5 gw5Var2 = (gw5) next;
                if (gw5Var2 != null) {
                    strC = gw5Var2.c(sSLSocket);
                }
            }
            this.s = sSLSocket;
            this.v = new oz5(new o(sSLSocket));
            if (strC != null) {
                nx4.l.getClass();
                nx4VarH0 = pm8.H0(strC);
            } else {
                nx4VarH0 = nx4.HTTP_1_1;
            }
            this.u = nx4VarH0;
            dc dcVar5 = jn4.a;
            jn4.a.getClass();
        } catch (Throwable th) {
            dc dcVar6 = jn4.a;
            jn4.a.getClass();
            mz6.c(sSLSocket);
            throw th;
        }
    }

    public final ga5 k() throws IOException {
        t45 t45Var = this.m;
        t45Var.getClass();
        ca5 ca5Var = this.k;
        String str = "CONNECT " + mz6.k(ca5Var.a.i, true) + " HTTP/1.1";
        oz5 oz5Var = this.v;
        if (oz5Var == null) {
            qp2.m0("socket");
            throw null;
        }
        bh2 bh2Var = new bh2(null, this, oz5Var);
        oz5 oz5Var2 = this.v;
        if (oz5Var2 == null) {
            qp2.m0("socket");
            throw null;
        }
        ((oz4) oz5Var2.m).k.e().g(this.c);
        oz5 oz5Var3 = this.v;
        if (oz5Var3 == null) {
            qp2.m0("socket");
            throw null;
        }
        ((nz4) oz5Var3.n).k.e().g(this.d);
        bh2Var.l(t45Var.c, str);
        bh2Var.a();
        r55 r55VarE = bh2Var.e(false);
        r55VarE.getClass();
        r55VarE.a = t45Var;
        t55 t55VarA = r55VarE.a();
        int i = t55VarA.n;
        long jE = mz6.e(t55VarA);
        if (jE != -1) {
            zg2 zg2VarK = bh2Var.k(t55VarA.k.a, jE);
            mz6.h(zg2VarK, Integer.MAX_VALUE);
            zg2VarK.close();
        }
        if (i == 200) {
            return new ga5(this, (Throwable) null, 6);
        }
        if (i != 407) {
            lw.u(ps4.h(i, "Unexpected response code for CONNECT: "));
            return null;
        }
        ca5Var.a.f.getClass();
        lw.u("Failed to authenticate with proxy");
        return null;
    }

    public final oy0 m(List list, SSLSocket sSLSocket) {
        String[] strArr;
        String[] strArr2;
        int i = this.n;
        int size = list.size();
        for (int i2 = i + 1; i2 < size; i2++) {
            xy0 xy0Var = (xy0) list.get(i2);
            xy0Var.getClass();
            if (xy0Var.a && (((strArr = xy0Var.d) == null || kz6.h(strArr, sSLSocket.getEnabledProtocols(), mv3.b)) && ((strArr2 = xy0Var.c) == null || kz6.h(strArr2, sSLSocket.getEnabledCipherSuites(), op0.c)))) {
                return l(this, null, i2, i != -1, null, 39);
            }
        }
        return null;
    }

    public final oy0 n(List list, SSLSocket sSLSocket, SSLException sSLException) throws jo1 {
        io1 io1Var;
        String publicHostname;
        xf0 xf0VarM;
        byte[] bytes;
        if (this.p == null) {
            dc dcVar = jn4.a;
            jn4.a.getClass();
            if (Build.VERSION.SDK_INT < 37 || !cc.i(sSLException) || (publicHostname = cc.c(sSLException).getPublicHostname()) == null) {
                io1Var = null;
            } else {
                m35 m35Var = io1.c;
                EchConfigList retryConfigList = cc.c(sSLException).getRetryConfigList();
                if (retryConfigList == null || (bytes = retryConfigList.toBytes()) == null) {
                    xf0VarM = null;
                } else {
                    xf0 xf0Var = xf0.n;
                    xf0VarM = pc2.m(bytes);
                }
                String strB = iz6.b(publicHostname);
                io1Var = (strB == null || iz6.a.d(strB) || io1.c.d(strB)) ? null : new io1(xf0VarM, publicHostname);
            }
            if (io1Var != null) {
                HostnameVerifier hostnameVerifier = this.k.a.d;
                hostnameVerifier.getClass();
                if (!hostnameVerifier.verify(io1Var.a, sSLSocket.getSession())) {
                    throw new jo1(ps4.n(new StringBuilder("public_name '"), io1Var.a, "' not verified"), sSLException);
                }
                ca5 ca5Var = this.k;
                return l(this, new ca5(ca5Var.a, ca5Var.b, ca5Var.c, io1Var.b), 0, false, io1Var, 30);
            }
            if (this.h && ((!(sSLException instanceof SSLHandshakeException) || !(sSLException.getCause() instanceof CertificateException)) && !(sSLException instanceof SSLPeerUnverifiedException))) {
                return m(list, sSLSocket);
            }
        }
        return null;
    }

    public final oy0 o(List list, SSLSocket sSLSocket) throws UnknownServiceException {
        if (this.n != -1) {
            return this;
        }
        oy0 oy0VarM = m(list, sSLSocket);
        if (oy0VarM != null) {
            return oy0VarM;
        }
        StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb.append(this.o);
        sb.append(", modes=");
        sb.append(list);
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        enabledProtocols.getClass();
        String string = Arrays.toString(enabledProtocols);
        string.getClass();
        sb.append(", supported protocols=");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    @Override // com.aibrowser.runtime.lv1
    public final void f() {
    }

    @Override // com.aibrowser.runtime.lv1
    public final void d(sz4 sz4Var, IOException iOException) {
    }
}
