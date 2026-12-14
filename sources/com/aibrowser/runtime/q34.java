package com.aibrowser.runtime;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q34 {
    public int A;
    public final int B;
    public final int C;
    public final int D;
    public final long E;
    public fr2 F;
    public final p56 G;
    public final o a;
    public sj3 b;
    public final ArrayList c;
    public final ArrayList d;
    public final b35 e;
    public boolean f;
    public final boolean g;
    public final sr8 h;
    public final boolean i;
    public final boolean j;
    public final sr8 k;
    public qi0 l;
    public final uj1 m;
    public final Proxy n;
    public final ProxySelector o;
    public final sr8 p;
    public final SocketFactory q;
    public SSLSocketFactory r;
    public X509TrustManager s;
    public final List t;
    public final List u;
    public final HostnameVerifier v;
    public ym0 w;
    public gc8 x;
    public int y;
    public int z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q34(r34 r34Var) {
        this();
        r34Var.getClass();
        this.a = r34Var.a;
        this.b = r34Var.G;
        ns0.s0(this.c, r34Var.b);
        ns0.s0(this.d, r34Var.c);
        this.e = r34Var.d;
        this.f = r34Var.e;
        this.g = r34Var.f;
        this.h = r34Var.g;
        this.i = r34Var.h;
        this.j = r34Var.i;
        this.k = r34Var.j;
        this.l = r34Var.k;
        this.m = r34Var.l;
        this.n = r34Var.m;
        this.o = r34Var.n;
        this.p = r34Var.o;
        this.q = r34Var.p;
        this.r = r34Var.q;
        this.s = r34Var.r;
        this.t = r34Var.s;
        this.u = r34Var.t;
        this.v = r34Var.u;
        this.w = r34Var.v;
        this.x = r34Var.w;
        this.y = r34Var.x;
        this.z = r34Var.y;
        this.A = r34Var.z;
        this.B = r34Var.A;
        this.C = r34Var.B;
        this.D = r34Var.C;
        this.E = r34Var.D;
        this.F = r34Var.E;
        this.G = r34Var.F;
    }

    public final fr2 A() {
        return this.F;
    }

    public final SocketFactory B() {
        return this.q;
    }

    public final SSLSocketFactory C() {
        return this.r;
    }

    public final p56 D() {
        return this.G;
    }

    public final int E() {
        return this.D;
    }

    public final int F() {
        return this.B;
    }

    public final X509TrustManager G() {
        return this.s;
    }

    public final void H(sj3 sj3Var) {
        this.b = sj3Var;
    }

    public final sr8 a() {
        return this.h;
    }

    public final qi0 b() {
        return this.l;
    }

    public final int c() {
        return this.y;
    }

    public final gc8 d() {
        return this.x;
    }

    public final ym0 e() {
        return this.w;
    }

    public final int f() {
        return this.z;
    }

    public final sj3 g() {
        return this.b;
    }

    public final List h() {
        return this.t;
    }

    public final sr8 i() {
        return this.k;
    }

    public final o j() {
        return this.a;
    }

    public final uj1 k() {
        return this.m;
    }

    public final b35 l() {
        return this.e;
    }

    public final boolean m() {
        return this.g;
    }

    public final boolean n() {
        return this.i;
    }

    public final boolean o() {
        return this.j;
    }

    public final HostnameVerifier p() {
        return this.v;
    }

    public final ArrayList q() {
        return this.c;
    }

    public final long r() {
        return this.E;
    }

    public final ArrayList s() {
        return this.d;
    }

    public final int t() {
        return this.C;
    }

    public final List u() {
        return this.u;
    }

    public final Proxy v() {
        return this.n;
    }

    public final sr8 w() {
        return this.p;
    }

    public final ProxySelector x() {
        return this.o;
    }

    public final int y() {
        return this.A;
    }

    public final boolean z() {
        return this.f;
    }

    public q34() {
        this.a = new o((byte) 9);
        this.c = new ArrayList();
        this.d = new ArrayList();
        TimeZone timeZone = mz6.a;
        this.e = new b35((byte) 9);
        this.f = true;
        this.g = true;
        sr8 sr8Var = sr8.m;
        this.h = sr8Var;
        this.i = true;
        this.j = true;
        this.k = sr8.o;
        this.m = uj1.a;
        this.p = sr8Var;
        dc dcVar = jn4.a;
        jn4.a.getClass();
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.q = socketFactory;
        this.t = r34.I;
        this.u = r34.H;
        this.v = m34.a;
        this.w = ym0.c;
        this.z = 10000;
        this.A = 10000;
        this.B = 10000;
        this.D = 60000;
        this.E = 1024L;
    }
}
