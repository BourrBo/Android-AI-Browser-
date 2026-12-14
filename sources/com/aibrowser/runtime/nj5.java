package com.aibrowser.runtime;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@tn5
public final class nj5 {
    public static final mj5 Companion = new mj5();
    public static final b73[] u;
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
    public final boolean r;
    public final String s;
    public final Map t;

    static {
        ol3 ol3Var = new ol3((byte) 12);
        fc3 fc3Var = fc3.k;
        u = new b73[]{hw2.t(fc3Var, ol3Var), null, null, hw2.t(fc3Var, new ol3((byte) 13)), null, null, null, hw2.t(fc3Var, new ol3((byte) 14)), hw2.t(fc3Var, new ol3((byte) 15)), null, null, hw2.t(fc3Var, new ol3((byte) 16)), null, null, null, null, null, null, null, hw2.t(fc3Var, new ol3((byte) 17))};
    }

    public /* synthetic */ nj5(int i, vv vvVar, boolean z, boolean z2, ue6 ue6Var, boolean z3, boolean z4, boolean z5, mr mrVar, Set set, boolean z6, boolean z7, p11 p11Var, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, String str, Map map) {
        this.a = (i & 1) == 0 ? vv.l : vvVar;
        if ((i & 2) == 0) {
            this.b = true;
        } else {
            this.b = z;
        }
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z2;
        }
        if ((i & 8) == 0) {
            this.d = ue6.l;
        } else {
            this.d = ue6Var;
        }
        if ((i & 16) == 0) {
            this.e = true;
        } else {
            this.e = z3;
        }
        if ((i & 32) == 0) {
            this.f = true;
        } else {
            this.f = z4;
        }
        if ((i & 64) == 0) {
            this.g = true;
        } else {
            this.g = z5;
        }
        if ((i & 128) == 0) {
            this.h = mr.SYSTEM;
        } else {
            this.h = mrVar;
        }
        if ((i & 256) == 0) {
            this.i = sq1.k;
        } else {
            this.i = set;
        }
        if ((i & 512) == 0) {
            this.j = true;
        } else {
            this.j = z6;
        }
        if ((i & 1024) == 0) {
            this.k = true;
        } else {
            this.k = z7;
        }
        if ((i & 2048) == 0) {
            this.l = p11.m;
        } else {
            this.l = p11Var;
        }
        if ((i & 4096) == 0) {
            this.m = true;
        } else {
            this.m = z8;
        }
        if ((i & 8192) == 0) {
            this.n = true;
        } else {
            this.n = z9;
        }
        if ((i & 16384) == 0) {
            this.o = true;
        } else {
            this.o = z10;
        }
        if ((32768 & i) == 0) {
            this.p = true;
        } else {
            this.p = z11;
        }
        if ((65536 & i) == 0) {
            this.q = false;
        } else {
            this.q = z12;
        }
        if ((131072 & i) == 0) {
            this.r = false;
        } else {
            this.r = z13;
        }
        this.s = (262144 & i) == 0 ? "" : str;
        this.t = (i & 524288) == 0 ? mq1.k : map;
    }

    public static nj5 a(nj5 nj5Var, vv vvVar, boolean z, boolean z2, ue6 ue6Var, boolean z3, boolean z4, boolean z5, mr mrVar, Set set, boolean z6, boolean z7, p11 p11Var, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, String str, Map map, int i) {
        vv vvVar2 = (i & 1) != 0 ? nj5Var.a : vvVar;
        boolean z13 = (i & 2) != 0 ? nj5Var.b : z;
        boolean z14 = (i & 4) != 0 ? nj5Var.c : z2;
        ue6 ue6Var2 = (i & 8) != 0 ? nj5Var.d : ue6Var;
        boolean z15 = (i & 16) != 0 ? nj5Var.e : z3;
        boolean z16 = (i & 32) != 0 ? nj5Var.f : z4;
        boolean z17 = (i & 64) != 0 ? nj5Var.g : z5;
        mr mrVar2 = (i & 128) != 0 ? nj5Var.h : mrVar;
        Set set2 = (i & 256) != 0 ? nj5Var.i : set;
        boolean z18 = (i & 512) != 0 ? nj5Var.j : z6;
        boolean z19 = (i & 1024) != 0 ? nj5Var.k : z7;
        p11 p11Var2 = (i & 2048) != 0 ? nj5Var.l : p11Var;
        boolean z20 = (i & 4096) != 0 ? nj5Var.m : z8;
        boolean z21 = (i & 8192) != 0 ? nj5Var.n : z9;
        vv vvVar3 = vvVar2;
        boolean z22 = (i & 16384) != 0 ? nj5Var.o : z10;
        boolean z23 = (i & 32768) != 0 ? nj5Var.p : z11;
        boolean z24 = (i & 65536) != 0 ? nj5Var.q : false;
        boolean z25 = (i & 131072) != 0 ? nj5Var.r : z12;
        String str2 = (i & 262144) != 0 ? nj5Var.s : str;
        Map map2 = (i & 524288) != 0 ? nj5Var.t : map;
        nj5Var.getClass();
        vvVar3.getClass();
        ue6Var2.getClass();
        mrVar2.getClass();
        set2.getClass();
        p11Var2.getClass();
        str2.getClass();
        map2.getClass();
        return new nj5(vvVar3, z13, z14, ue6Var2, z15, z16, z17, mrVar2, set2, z18, z19, p11Var2, z20, z21, z22, z23, z24, z25, str2, map2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    public final h55 b(String str) {
        boolean zBooleanValue;
        boolean z;
        str.getClass();
        String strA = ft5.a(str);
        if (strA == null) {
            return null;
        }
        it5 it5Var = (it5) this.t.get(strA);
        if (it5Var == null) {
            it5Var = new it5();
        }
        it5 it5Var2 = it5Var;
        p11 p11Var = p11.n;
        p11 p11Var2 = this.l;
        boolean z2 = true;
        if (p11Var2 != p11Var) {
            zBooleanValue = false;
            z = true;
        } else {
            zBooleanValue = false;
            z = false;
        }
        Boolean boolB = it5Var2.b();
        boolean zBooleanValue2 = boolB != null ? boolB.booleanValue() : this.m;
        if (z) {
            Boolean boolA = it5Var2.a();
            if (boolA != null) {
                zBooleanValue = boolA.booleanValue();
            } else if (p11Var2 != p11.l) {
            }
            z2 = zBooleanValue;
        }
        return new h55(strA, zBooleanValue2, z2, z, it5Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nj5)) {
            return false;
        }
        nj5 nj5Var = (nj5) obj;
        return this.a == nj5Var.a && this.b == nj5Var.b && this.c == nj5Var.c && this.d == nj5Var.d && this.e == nj5Var.e && this.f == nj5Var.f && this.g == nj5Var.g && this.h == nj5Var.h && qp2.o(this.i, nj5Var.i) && this.j == nj5Var.j && this.k == nj5Var.k && this.l == nj5Var.l && this.m == nj5Var.m && this.n == nj5Var.n && this.o == nj5Var.o && this.p == nj5Var.p && this.q == nj5Var.q && this.r == nj5Var.r && qp2.o(this.s, nj5Var.s) && qp2.o(this.t, nj5Var.t);
    }

    public final int hashCode() {
        return this.t.hashCode() + ps4.c(gt2.f(gt2.f(gt2.f(gt2.f(gt2.f(gt2.f((this.l.hashCode() + gt2.f(gt2.f((this.i.hashCode() + ((this.h.hashCode() + gt2.f(gt2.f(gt2.f((this.d.hashCode() + gt2.f(gt2.f(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31, this.e), 31, this.f), 31, this.g)) * 31)) * 31, 31, this.j), 31, this.k)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), this.s, 31);
    }

    public final String toString() {
        return "SecuritySettings(theme=" + this.a + ", dynamicColor=" + this.b + ", highContrast=" + this.c + ", toolbarPlacement=" + this.d + ", showHomeShortcuts=" + this.e + ", showHomePrivacyCard=" + this.f + ", showHomePrivacyDashboard=" + this.g + ", appLanguage=" + this.h + ", enabledExtensionIds=" + this.i + ", httpsOnly=" + this.j + ", safeBrowsing=" + this.k + ", cookiePolicy=" + this.l + ", blockTrackers=" + this.m + ", fingerprintingProtection=" + this.n + ", blockSuspiciousNavigation=" + this.o + ", blockRiskyDownloads=" + this.p + ", biometricAppLock=" + this.q + ", clearSiteDataOnBackground=" + this.r + ", customUserAgent=" + this.s + ", siteProtections=" + this.t + ")";
    }

    public nj5(vv vvVar, boolean z, boolean z2, ue6 ue6Var, boolean z3, boolean z4, boolean z5, mr mrVar, Set set, boolean z6, boolean z7, p11 p11Var, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, String str, Map map) {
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
        this.r = z13;
        this.s = str;
        this.t = map;
    }

    public /* synthetic */ nj5() {
        this(vv.l, true, false, ue6.l, true, true, true, mr.SYSTEM, sq1.k, true, true, p11.m, true, true, true, true, false, false, "", mq1.k);
    }
}
