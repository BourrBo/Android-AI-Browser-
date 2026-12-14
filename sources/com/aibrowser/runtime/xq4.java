package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class xq4 {
    public static final wq4 Companion = new wq4();
    public static final b73[] t;
    public final vv a;
    public final boolean b;
    public final boolean c;
    public final ue6 d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final mr h;
    public final Set i;
    public final boolean j;
    public final boolean k;
    public final p11 l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final String r;
    public final String s;

    static {
        nq4 nq4Var = new nq4((byte) 7);
        fc3 fc3Var = fc3.k;
        t = new b73[]{hw2.t(fc3Var, nq4Var), null, null, hw2.t(fc3Var, new nq4((byte) 8)), null, null, null, hw2.t(fc3Var, new nq4((byte) 9)), hw2.t(fc3Var, new nq4((byte) 10)), null, null, hw2.t(fc3Var, new nq4((byte) 11)), null, null, null, null, null, null, null};
    }

    public /* synthetic */ xq4(int i, vv vvVar, boolean z, boolean z2, ue6 ue6Var, boolean z3, boolean z4, boolean z5, mr mrVar, Set set, boolean z6, boolean z7, p11 p11Var, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, String str, String str2) {
        if (524287 != (i & 524287)) {
            ll7.a(i, 524287, vq4.a.d());
            throw null;
        }
        this.a = vvVar;
        this.b = z;
        this.c = z2;
        this.d = ue6Var;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = mrVar;
        this.i = set;
        this.j = z6;
        this.k = z7;
        this.l = p11Var;
        this.m = z8;
        this.n = z9;
        this.o = z10;
        this.p = z11;
        this.q = z12;
        this.r = str;
        this.s = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xq4)) {
            return false;
        }
        xq4 xq4Var = (xq4) obj;
        return this.a == xq4Var.a && this.b == xq4Var.b && this.c == xq4Var.c && this.d == xq4Var.d && this.e == xq4Var.e && this.f == xq4Var.f && this.g == xq4Var.g && this.h == xq4Var.h && qp2.o(this.i, xq4Var.i) && this.j == xq4Var.j && this.k == xq4Var.k && this.l == xq4Var.l && this.m == xq4Var.m && this.n == xq4Var.n && this.o == xq4Var.o && this.p == xq4Var.p && this.q == xq4Var.q && qp2.o(this.r, xq4Var.r) && qp2.o(this.s, xq4Var.s);
    }

    public final int hashCode() {
        return this.s.hashCode() + ps4.c(gt2.f(gt2.f(gt2.f(gt2.f(gt2.f((this.l.hashCode() + gt2.f(gt2.f((this.i.hashCode() + ((this.h.hashCode() + gt2.f(gt2.f(gt2.f((this.d.hashCode() + gt2.f(gt2.f(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31, this.e), 31, this.f), 31, this.g)) * 31)) * 31, 31, this.j), 31, this.k)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), this.r, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PortablePreferences(theme=");
        sb.append(this.a);
        sb.append(", dynamicColor=");
        sb.append(this.b);
        sb.append(", highContrast=");
        sb.append(this.c);
        sb.append(", toolbarPlacement=");
        sb.append(this.d);
        sb.append(", showHomeShortcuts=");
        sb.append(this.e);
        sb.append(", showHomePrivacyCard=");
        sb.append(this.f);
        sb.append(", showHomePrivacyDashboard=");
        sb.append(this.g);
        sb.append(", appLanguage=");
        sb.append(this.h);
        sb.append(", enabledExtensionIds=");
        sb.append(this.i);
        sb.append(", httpsOnly=");
        sb.append(this.j);
        sb.append(", safeBrowsing=");
        sb.append(this.k);
        sb.append(", cookiePolicy=");
        sb.append(this.l);
        sb.append(", blockTrackers=");
        sb.append(this.m);
        sb.append(", fingerprintingProtection=");
        sb.append(this.n);
        sb.append(", blockSuspiciousNavigation=");
        sb.append(this.o);
        sb.append(", blockRiskyDownloads=");
        sb.append(this.p);
        sb.append(", clearSiteDataOnBackground=");
        sb.append(this.q);
        sb.append(", customUserAgent=");
        sb.append(this.r);
        sb.append(", searchEngineId=");
        return ps4.n(sb, this.s, ")");
    }

    public xq4(vv vvVar, boolean z, boolean z2, ue6 ue6Var, boolean z3, boolean z4, boolean z5, mr mrVar, Set set, boolean z6, boolean z7, p11 p11Var, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, String str, String str2) {
        vvVar.getClass();
        ue6Var.getClass();
        mrVar.getClass();
        set.getClass();
        p11Var.getClass();
        str.getClass();
        this.a = vvVar;
        this.b = z;
        this.c = z2;
        this.d = ue6Var;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = mrVar;
        this.i = set;
        this.j = z6;
        this.k = z7;
        this.l = p11Var;
        this.m = z8;
        this.n = z9;
        this.o = z10;
        this.p = z11;
        this.q = z12;
        this.r = str;
        this.s = str2;
    }
}
