package com.aibrowser.runtime;

import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d05 {
    public final boolean a;
    public final List b;
    public int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public d05(f6 f6Var, fr2 fr2Var, sz4 sz4Var, boolean z) {
        List<Proxy> listSelect;
        List listM;
        fr2Var.getClass();
        this.d = f6Var;
        this.e = fr2Var;
        this.f = sz4Var;
        this.a = z;
        this.b = lq1.k;
        this.g = new ArrayList();
        zh2 zh2Var = f6Var.i;
        Proxy proxy = f6Var.g;
        sz4Var.n.getClass();
        if (proxy != null) {
            listM = qp2.V(proxy);
        } else {
            URI uriJ = zh2Var.j();
            if (uriJ.getHost() == null) {
                listM = mz6.m(new Proxy[]{Proxy.NO_PROXY});
            } else {
                try {
                    listSelect = f6Var.h.select(uriJ);
                } catch (IllegalArgumentException unused) {
                    listSelect = null;
                }
                listM = (listSelect == null || listSelect.isEmpty()) ? mz6.m(new Proxy[]{Proxy.NO_PROXY}) : mz6.l(listSelect);
            }
        }
        this.b = listM;
        this.c = 0;
        cv1 cv1Var = ((sz4) this.f).n;
        List list = this.b;
        cv1Var.getClass();
        list.getClass();
    }

    public boolean a() {
        return this.c < this.b.size() || !((ArrayList) this.g).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public Object b(h11 h11Var) {
        b05 b05Var;
        us1 us1Var;
        yi2 yi2Var = (yi2) this.d;
        int i = this.c;
        if (h11Var instanceof b05) {
            b05Var = (b05) h11Var;
            int i2 = b05Var.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                b05Var.n = i2 - Integer.MIN_VALUE;
            } else {
                b05Var = new b05(this, h11Var);
            }
        } else {
            b05Var = new b05(this, h11Var);
        }
        b05 b05Var2 = b05Var;
        Object objD = b05Var2.l;
        int i3 = b05Var2.n;
        if (i3 == 0) {
            et2.M(objD);
            us1 us1Var2 = (us1) this.b.get(i);
            d05 d05Var = new d05(yi2Var, this.b, i + 1, (yi2) this.e, (jt5) this.f, (pc2) this.g, this.a);
            b05Var2.k = us1Var2;
            b05Var2.n = 1;
            objD = us1Var2.d(d05Var, b05Var2);
            e31 e31Var = e31.k;
            if (objD == e31Var) {
                return e31Var;
            }
            us1Var = us1Var2;
        } else {
            if (i3 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            us1Var = b05Var2.k;
            et2.M(objD);
        }
        cj2 cj2Var = (cj2) objD;
        yi2 yi2VarK = cj2Var.k();
        if (yi2VarK.a != yi2Var.a) {
            lw.p("Interceptor '", us1Var, "' cannot modify the request's context.");
            return null;
        }
        if (yi2VarK.b == y04.a) {
            lw.p("Interceptor '", us1Var, "' cannot set the request's data to null.");
            return null;
        }
        if (yi2VarK.c != yi2Var.c) {
            lw.p("Interceptor '", us1Var, "' cannot modify the request's target.");
            return null;
        }
        if (yi2VarK.o == yi2Var.o) {
            return cj2Var;
        }
        lw.p("Interceptor '", us1Var, "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.");
        return null;
    }

    public d05(yi2 yi2Var, List list, int i, yi2 yi2Var2, jt5 jt5Var, pc2 pc2Var, boolean z) {
        this.d = yi2Var;
        this.b = list;
        this.c = i;
        this.e = yi2Var2;
        this.f = jt5Var;
        this.g = pc2Var;
        this.a = z;
    }
}
