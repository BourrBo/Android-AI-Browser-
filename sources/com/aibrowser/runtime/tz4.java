package com.aibrowser.runtime;

import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tz4 extends jh2 implements lv1 {
    public final p56 b;
    public final ca5 c;
    public final Socket d;
    public final Socket e;
    public final sd2 f;
    public final nx4 g;
    public final oz5 h;
    public final int i;
    public lh2 j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public int p;
    public final ArrayList q;
    public long r;

    public tz4(p56 p56Var, yo1 yo1Var, ca5 ca5Var, Socket socket, Socket socket2, sd2 sd2Var, nx4 nx4Var, oz5 oz5Var, int i) {
        p56Var.getClass();
        ca5Var.getClass();
        socket.getClass();
        socket2.getClass();
        nx4Var.getClass();
        oz5Var.getClass();
        this.b = p56Var;
        this.c = ca5Var;
        this.d = socket;
        this.e = socket2;
        this.f = sd2Var;
        this.g = nx4Var;
        this.h = oz5Var;
        this.i = i;
        this.p = 1;
        this.q = new ArrayList();
        this.r = Long.MAX_VALUE;
    }

    public static void c(r34 r34Var, ca5 ca5Var, IOException iOException) {
        r34Var.getClass();
        ca5Var.getClass();
        iOException.getClass();
        if (ca5Var.b.type() != Proxy.Type.DIRECT) {
            f6 f6Var = ca5Var.a;
            f6Var.h.connectFailed(f6Var.i.j(), ca5Var.b.address(), iOException);
        }
        fr2 fr2Var = r34Var.E;
        synchronized (fr2Var) {
            ((LinkedHashSet) fr2Var.l).add(ca5Var);
        }
    }

    @Override // com.aibrowser.runtime.jh2
    public final void a(lh2 lh2Var, lo5 lo5Var) {
        lo5Var.getClass();
        synchronized (this) {
            this.p = (lo5Var.a & 8) != 0 ? lo5Var.b[3] : Integer.MAX_VALUE;
        }
    }

    @Override // com.aibrowser.runtime.lv1
    public final void cancel() {
        mz6.c(this.d);
    }

    @Override // com.aibrowser.runtime.lv1
    public final void d(sz4 sz4Var, IOException iOException) {
        synchronized (this) {
            try {
                if (!(iOException instanceof tz5)) {
                    if (!(this.j != null) || (iOException instanceof vy0)) {
                        this.k = true;
                        if (this.n == 0) {
                            if (iOException != null) {
                                c(sz4Var.k, this.c, iOException);
                            }
                            this.m++;
                        }
                    }
                } else if (((tz5) iOException).k == ju1.REFUSED_STREAM) {
                    int i = this.o + 1;
                    this.o = i;
                    if (i > 1) {
                        this.k = true;
                        this.m++;
                    }
                } else if (((tz5) iOException).k != ju1.CANCEL || !sz4Var.A) {
                    this.k = true;
                    this.m++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e(f6 f6Var, List list) {
        zh2 zh2Var = f6Var.i;
        String str = zh2Var.d;
        TimeZone timeZone = mz6.a;
        if (this.q.size() < this.p && !this.k) {
            ca5 ca5Var = this.c;
            f6 f6Var2 = ca5Var.a;
            f6 f6Var3 = ca5Var.a;
            if (f6Var2.a(f6Var)) {
                if (!qp2.o(str, f6Var3.i.d)) {
                    if (this.j != null && list != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ca5 ca5Var2 = (ca5) it.next();
                            Proxy.Type type = ca5Var2.b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && ca5Var.b.type() == type2 && qp2.o(ca5Var.c, ca5Var2.c)) {
                                if (f6Var.d != m34.a) {
                                    break;
                                }
                                TimeZone timeZone2 = mz6.a;
                                zh2 zh2Var2 = f6Var3.i;
                                if (zh2Var.e != zh2Var2.e) {
                                    break;
                                }
                                boolean zO = qp2.o(str, zh2Var2.d);
                                sd2 sd2Var = this.f;
                                if (!zO) {
                                    if (!this.l && sd2Var != null) {
                                        List listA = sd2Var.a();
                                        if (!listA.isEmpty()) {
                                            Object obj = listA.get(0);
                                            obj.getClass();
                                            if (!m34.c(str, (X509Certificate) obj)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    ym0 ym0Var = f6Var.e;
                                    ym0Var.getClass();
                                    sd2Var.getClass();
                                    List listA2 = sd2Var.a();
                                    str.getClass();
                                    listA2.getClass();
                                    ym0Var.a(new f30((Object) ym0Var, (Object) listA2, (Object) str, (byte) 4), str);
                                    return true;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.lv1
    public final void f() {
        synchronized (this) {
            this.k = true;
        }
    }

    public final boolean g(boolean z) {
        long j;
        TimeZone timeZone = mz6.a;
        long jNanoTime = System.nanoTime();
        if (this.d.isClosed() || this.e.isClosed() || this.e.isInputShutdown() || this.e.isOutputShutdown()) {
            return false;
        }
        lh2 lh2Var = this.j;
        if (lh2Var != null) {
            synchronized (lh2Var) {
                if (lh2Var.p) {
                    return false;
                }
                return lh2Var.y >= lh2Var.x || jNanoTime < lh2Var.z;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.r;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        Socket socket = this.e;
        oz4 oz4Var = (oz4) this.h.m;
        socket.getClass();
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !oz4Var.a();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    @Override // com.aibrowser.runtime.lv1
    public final ca5 h() {
        return this.c;
    }

    public final void i() throws SocketException {
        this.r = System.nanoTime();
        nx4 nx4Var = this.g;
        if (nx4Var == nx4.HTTP_2 || nx4Var == nx4.H2_PRIOR_KNOWLEDGE) {
            this.e.setSoTimeout(0);
            pc2 pc2Var = pc2.o;
            g12 g12Var = g12.a;
            cp cpVar = new cp(this.b);
            oz5 oz5Var = this.h;
            String str = this.c.a.i.d;
            oz5Var.getClass();
            str.getClass();
            cpVar.c = oz5Var;
            cpVar.d = mz6.b + ' ' + str;
            cpVar.e = this;
            cpVar.a = this.i;
            cpVar.f = g12Var;
            lh2 lh2Var = new lh2(cpVar);
            this.j = lh2Var;
            lo5 lo5Var = lh2.K;
            this.p = (lo5Var.a & 8) != 0 ? lo5Var.b[3] : Integer.MAX_VALUE;
            th2 th2Var = lh2Var.H;
            synchronized (th2Var) {
                try {
                    if (th2Var.n) {
                        throw new IOException("closed");
                    }
                    Logger logger = th2.p;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(mz6.d(">> CONNECTION " + ch2.a.e(), new Object[0]));
                    }
                    th2Var.k.a0(ch2.a);
                    th2Var.k.flush();
                } catch (Throwable th) {
                    throw th;
                }
            }
            th2 th2Var2 = lh2Var.H;
            lo5 lo5Var2 = lh2Var.B;
            th2Var2.getClass();
            lo5Var2.getClass();
            synchronized (th2Var2) {
                try {
                    if (th2Var2.n) {
                        throw new IOException("closed");
                    }
                    th2Var2.d(0, Integer.bitCount(lo5Var2.a) * 6, 4, 0);
                    for (int i = 0; i < 10; i++) {
                        boolean z = true;
                        if (((1 << i) & lo5Var2.a) == 0) {
                            z = false;
                        }
                        if (z) {
                            nz4 nz4Var = th2Var2.k;
                            if (nz4Var.m) {
                                throw new IllegalStateException("closed");
                            }
                            id0 id0Var = nz4Var.l;
                            xj5 xj5VarI0 = id0Var.i0(2);
                            byte[] bArr = xj5VarI0.a;
                            int i2 = xj5VarI0.c;
                            bArr[i2] = (byte) ((i >>> 8) & 255);
                            bArr[i2 + 1] = (byte) (i & 255);
                            xj5VarI0.c = i2 + 2;
                            id0Var.l += 2;
                            nz4Var.a();
                            th2Var2.k.b(lo5Var2.b[i]);
                        }
                    }
                    th2Var2.k.flush();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            int iA = lh2Var.B.a();
            if (iA != 65535) {
                lh2Var.H.x(iA - 65535, 0);
            }
            o56.b(lh2Var.q.d(), lh2Var.m, lh2Var.I);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        ca5 ca5Var = this.c;
        sb.append(ca5Var.a.i.d);
        sb.append(':');
        sb.append(ca5Var.a.i.e);
        sb.append(", proxy=");
        sb.append(ca5Var.b);
        sb.append(" hostAddress=");
        sb.append(ca5Var.c);
        sb.append(" cipherSuite=");
        sd2 sd2Var = this.f;
        sb.append(sd2Var != null ? sd2Var.b : "none");
        sb.append(" protocol=");
        sb.append(this.g);
        sb.append('}');
        return sb.toString();
    }
}
