package com.aibrowser.runtime;

import android.security.NetworkSecurityPolicy;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g05 {
    public final p56 a;
    public final yo1 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final f6 j;
    public final fr2 k;
    public final sz4 l;
    public final boolean m;
    public oa n;
    public d05 o;
    public ca5 p;
    public final uw q;

    public g05(p56 p56Var, yo1 yo1Var, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, f6 f6Var, fr2 fr2Var, sz4 sz4Var, t45 t45Var) {
        p56Var.getClass();
        fr2Var.getClass();
        this.a = p56Var;
        this.b = yo1Var;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = z;
        this.i = z2;
        this.j = f6Var;
        this.k = fr2Var;
        this.l = sz4Var;
        this.m = !qp2.o(t45Var.b, "GET");
        this.q = new uw();
    }

    public final boolean a(tz4 tz4Var) {
        d05 d05Var;
        ca5 ca5Var;
        if (this.q.isEmpty() && this.p == null) {
            if (tz4Var != null) {
                synchronized (tz4Var) {
                    ca5Var = null;
                    if (tz4Var.m == 0 && tz4Var.k && mz6.a(tz4Var.c.a.i, this.j.i)) {
                        ca5Var = tz4Var.c;
                    }
                }
                if (ca5Var != null) {
                    this.p = ca5Var;
                    return true;
                }
            }
            oa oaVar = this.n;
            if ((oaVar == null || oaVar.l >= ((ArrayList) oaVar.m).size()) && (d05Var = this.o) != null) {
                return d05Var.a();
            }
        }
        return true;
    }

    public final ha5 b() {
        Socket socketK;
        q65 q65Var;
        oy0 oy0VarC;
        String hostAddress;
        int port;
        ArrayList arrayList;
        List<ca5> listT;
        boolean zContains;
        tz4 tz4Var = this.l.s;
        if (tz4Var == null) {
            q65Var = null;
        } else {
            boolean zG = tz4Var.g(this.m);
            synchronized (tz4Var) {
                boolean z = tz4Var.k;
                try {
                    if (!zG) {
                        tz4Var.k = true;
                        socketK = this.l.k();
                    } else if (!z) {
                        zh2 zh2Var = tz4Var.c.a.i;
                        zh2 zh2Var2 = this.j.i;
                        socketK = !(zh2Var.e == zh2Var2.e && qp2.o(zh2Var.d, zh2Var2.d)) ? this.l.k() : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.l.s == null) {
                if (socketK != null) {
                    mz6.c(socketK);
                }
                this.l.n.getClass();
                q65Var = null;
            } else {
                if (socketK != null) {
                    lw.r("Check failed.");
                    return null;
                }
                q65Var = new q65(tz4Var);
            }
        }
        if (q65Var != null) {
            return q65Var;
        }
        q65 q65VarD = d(null, null);
        if (q65VarD != null) {
            return q65VarD;
        }
        if (!this.q.isEmpty()) {
            return (ha5) this.q.removeFirst();
        }
        ca5 ca5Var = this.p;
        if (ca5Var != null) {
            this.p = null;
            oy0VarC = c(ca5Var, null);
        } else {
            oa oaVar = this.n;
            if (oaVar == null || oaVar.l >= ((ArrayList) oaVar.m).size()) {
                d05 d05Var = this.o;
                if (d05Var == null) {
                    d05Var = new d05(this.j, this.k, this.l, this.i);
                    this.o = d05Var;
                }
                if (!d05Var.a()) {
                    lw.u("exhausted all routes");
                    return null;
                }
                if (!d05Var.a()) {
                    zu3.r();
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                while (d05Var.c < d05Var.b.size()) {
                    if (d05Var.c >= d05Var.b.size()) {
                        throw new SocketException("No route to " + ((f6) d05Var.d).i.d + "; exhausted proxy configurations: " + d05Var.b);
                    }
                    List list = d05Var.b;
                    int i = d05Var.c;
                    d05Var.c = i + 1;
                    Proxy proxy = (Proxy) list.get(i);
                    if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                        zh2 zh2Var3 = ((f6) d05Var.d).i;
                        hostAddress = zh2Var3.d;
                        port = zh2Var3.e;
                    } else {
                        SocketAddress socketAddressAddress = proxy.address();
                        if (!(socketAddressAddress instanceof InetSocketAddress)) {
                            zu3.o("Proxy.address() is not an InetSocketAddress: ", socketAddressAddress.getClass());
                            return null;
                        }
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                        InetAddress address = inetSocketAddress.getAddress();
                        if (address == null) {
                            hostAddress = inetSocketAddress.getHostName();
                            hostAddress.getClass();
                        } else {
                            hostAddress = address.getHostAddress();
                            hostAddress.getClass();
                        }
                        port = inetSocketAddress.getPort();
                    }
                    if (1 > port || port >= 65536) {
                        throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                    }
                    if (proxy.type() == Proxy.Type.SOCKS) {
                        f6 f6Var = (f6) d05Var.d;
                        InetSocketAddress inetSocketAddressCreateUnresolved = InetSocketAddress.createUnresolved(hostAddress, port);
                        inetSocketAddressCreateUnresolved.getClass();
                        listT = qp2.V(new ca5(f6Var, proxy, inetSocketAddressCreateUnresolved, null));
                    } else {
                        m35 m35Var = iz6.a;
                        hostAddress.getClass();
                        if (iz6.a.d(hostAddress)) {
                            listT = qp2.V(new ca5((f6) d05Var.d, proxy, new InetSocketAddress(InetAddress.getByName(hostAddress), port), null));
                        } else {
                            ((sz4) d05Var.f).n.getClass();
                            ((f6) d05Var.d).a.a(new tj1((((f6) d05Var.d).i.f() || port != 80) ? port : -1, hostAddress));
                            List listB = ((f6) d05Var.d).a.b(hostAddress);
                            ArrayList arrayList3 = new ArrayList(js0.p0(listB, 10));
                            Iterator it = listB.iterator();
                            while (it.hasNext()) {
                                arrayList3.add(new ca5((f6) d05Var.d, proxy, new InetSocketAddress((InetAddress) it.next(), port), null));
                            }
                            if (arrayList3.isEmpty()) {
                                throw new UnknownHostException(((f6) d05Var.d).a + " returned no addresses for " + hostAddress);
                            }
                            cv1 cv1Var = ((sz4) d05Var.f).n;
                            ArrayList arrayList4 = new ArrayList(js0.p0(arrayList3, 10));
                            Iterator it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                                arrayList4.add(((ca5) it2.next()).c.getAddress());
                            }
                            cv1Var.getClass();
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj : arrayList3) {
                                if (((ca5) obj).d != null) {
                                    arrayList5.add(obj);
                                }
                            }
                            boolean zIsEmpty = arrayList5.isEmpty();
                            arrayList = arrayList5;
                            if (zIsEmpty) {
                                arrayList = arrayList3;
                            }
                            listT = arrayList;
                            if (d05Var.a && arrayList.size() >= 2) {
                                listT = arrayList;
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = new ArrayList();
                                for (Object obj2 : arrayList) {
                                    if (((ca5) obj2).c.getAddress() instanceof Inet6Address) {
                                        arrayList6.add(obj2);
                                    } else {
                                        arrayList7.add(obj2);
                                    }
                                }
                                listT = arrayList;
                                if (!arrayList6.isEmpty() && !arrayList7.isEmpty()) {
                                    listT = arrayList;
                                    byte[] bArr = kz6.a;
                                    Iterator it3 = arrayList6.iterator();
                                    Iterator it4 = arrayList7.iterator();
                                    df3 df3VarF = qp2.F();
                                    while (true) {
                                        if (!it3.hasNext() && !it4.hasNext()) {
                                            break;
                                        }
                                        if (it3.hasNext()) {
                                            df3VarF.add(it3.next());
                                        }
                                        if (it4.hasNext()) {
                                            df3VarF.add(it4.next());
                                        }
                                    }
                                    listT = qp2.t(df3VarF);
                                }
                            }
                        }
                    }
                    listT = arrayList;
                    listT = arrayList;
                    for (ca5 ca5Var2 : listT) {
                        fr2 fr2Var = (fr2) d05Var.e;
                        synchronized (fr2Var) {
                            ca5Var2.getClass();
                            zContains = ((LinkedHashSet) fr2Var.l).contains(ca5Var2);
                        }
                        if (zContains) {
                            ((ArrayList) d05Var.g).add(ca5Var2);
                        } else {
                            arrayList2.add(ca5Var2);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                }
                if (arrayList2.isEmpty()) {
                    ns0.s0(arrayList2, (ArrayList) d05Var.g);
                    ((ArrayList) d05Var.g).clear();
                }
                oa oaVar2 = new oa(arrayList2);
                this.n = oaVar2;
                if (this.l.A) {
                    lw.u("Canceled");
                    return null;
                }
                if (oaVar2.l >= arrayList2.size()) {
                    zu3.r();
                    return null;
                }
                int i2 = oaVar2.l;
                oaVar2.l = i2 + 1;
                oy0VarC = c((ca5) arrayList2.get(i2), arrayList2);
            } else {
                int i3 = oaVar.l;
                ArrayList arrayList8 = (ArrayList) oaVar.m;
                if (i3 >= arrayList8.size()) {
                    zu3.r();
                    return null;
                }
                int i4 = oaVar.l;
                oaVar.l = i4 + 1;
                oy0VarC = c((ca5) arrayList8.get(i4), null);
            }
        }
        q65 q65VarD2 = d(oy0VarC, oy0VarC.l);
        return q65VarD2 != null ? q65VarD2 : oy0VarC;
    }

    public final oy0 c(ca5 ca5Var, ArrayList arrayList) throws UnknownServiceException {
        nx4 nx4Var = nx4.H2_PRIOR_KNOWLEDGE;
        ca5Var.getClass();
        f6 f6Var = ca5Var.a;
        if (f6Var.c == null) {
            if (!f6Var.k.contains(xy0.f)) {
                throw new UnknownServiceException("CLEARTEXT communication not enabled for client");
            }
            String str = ca5Var.a.i.d;
            dc dcVar = jn4.a;
            jn4.a.getClass();
            str.getClass();
            if (!NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str)) {
                throw new UnknownServiceException(ps4.l("CLEARTEXT communication to ", str, " not permitted by network security policy"));
            }
        } else if (f6Var.j.contains(nx4Var)) {
            throw new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
        }
        t45 t45Var = null;
        if (ca5Var.b.type() == Proxy.Type.HTTP) {
            f6 f6Var2 = ca5Var.a;
            if (f6Var2.c != null || f6Var2.j.contains(nx4Var)) {
                rr rrVar = new rr((byte) 6);
                rrVar.l = ca5Var.a.i;
                rrVar.i("CONNECT", null);
                f6 f6Var3 = ca5Var.a;
                rrVar.g("Host", mz6.k(f6Var3.i, true));
                rrVar.g("Proxy-Connection", "Keep-Alive");
                rrVar.g("User-Agent", "okhttp/5.5.0");
                t45Var = new t45(rrVar);
                u55 u55Var = v55.k;
                fe2 fe2Var = new fe2();
                ki6.g("Proxy-Authenticate");
                ki6.h("OkHttp-Preemptive", "Proxy-Authenticate");
                fe2Var.f("Proxy-Authenticate");
                ki6.a(fe2Var, "Proxy-Authenticate", "OkHttp-Preemptive");
                ki6.b(fe2Var);
                u55Var.getClass();
                f6Var3.f.getClass();
            }
        }
        return new oy0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.l, this, ca5Var, arrayList, t45Var, -1, false, null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0040 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:14:0x0033, B:22:0x0040, B:25:0x0047), top: B:53:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #1 {all -> 0x003e, blocks: (B:14:0x0033, B:22:0x0040, B:25:0x0047), top: B:53:0x0033 }] */
    public final q65 d(oy0 oy0Var, List list) {
        tz4 tz4Var;
        boolean z;
        Socket socketK;
        yo1 yo1Var = this.b;
        boolean z2 = this.m;
        f6 f6Var = this.j;
        sz4 sz4Var = this.l;
        boolean z3 = oy0Var != null && oy0Var.c();
        Iterator it = ((ConcurrentLinkedQueue) yo1Var.d).iterator();
        it.getClass();
        while (true) {
            if (!it.hasNext()) {
                tz4Var = null;
                break;
            }
            tz4Var = (tz4) it.next();
            tz4Var.getClass();
            synchronized (tz4Var) {
                if (z3) {
                    try {
                        if (!(tz4Var.j != null)) {
                            z = false;
                        } else if (tz4Var.e(f6Var, list)) {
                            sz4Var.a(tz4Var);
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (tz4Var.e(f6Var, list)) {
                    z = false;
                } else {
                    sz4Var.a(tz4Var);
                    z = true;
                }
            }
            if (z) {
                if (tz4Var.g(z2)) {
                    break;
                }
                synchronized (tz4Var) {
                    tz4Var.k = true;
                    socketK = sz4Var.k();
                }
                if (socketK != null) {
                    mz6.c(socketK);
                }
            }
        }
        if (tz4Var == null) {
            return null;
        }
        if (oy0Var != null) {
            this.p = oy0Var.k;
            Socket socket = oy0Var.s;
            if (socket != null) {
                mz6.c(socket);
            }
        }
        this.l.n.getClass();
        return new q65(tz4Var);
    }
}
