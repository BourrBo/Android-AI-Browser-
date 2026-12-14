package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ki5 {
    public final String A;
    public final boolean B;
    public final lz0 C;
    public final boolean D;
    public final String E;
    public final String F;
    public final String G;
    public final String a;
    public final kg5 b;
    public final List c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String g;
    public final hi5 h;
    public final hh5 i;
    public final boolean j;
    public final List k;
    public final mf5 l;
    public final ji5 m;
    public final yg5 n;
    public final ob5 o;
    public final boolean p;
    public final String q;
    public final String r;
    public final boolean s;
    public final String t;
    public final List u;
    public final gi5 v;
    public final List w;
    public final int x;
    public final tg5 y;
    public final List z;

    public ki5(String str, kg5 kg5Var, List list, String str2, String str3, boolean z, String str4, hi5 hi5Var, hh5 hh5Var, boolean z2, List list2, mf5 mf5Var, ji5 ji5Var, yg5 yg5Var, ob5 ob5Var, boolean z3, String str5, String str6, boolean z4, String str7, List list3, gi5 gi5Var, List list4, int i, tg5 tg5Var, List list5, String str8, boolean z5, lz0 lz0Var, boolean z6, String str9, String str10, String str11) {
        str.getClass();
        kg5Var.getClass();
        list.getClass();
        hi5Var.getClass();
        list2.getClass();
        mf5Var.getClass();
        ji5Var.getClass();
        yg5Var.getClass();
        ob5Var.getClass();
        str6.getClass();
        str7.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        str8.getClass();
        lz0Var.getClass();
        str9.getClass();
        str10.getClass();
        this.a = str;
        this.b = kg5Var;
        this.c = list;
        this.d = str2;
        this.e = str3;
        this.f = z;
        this.g = str4;
        this.h = hi5Var;
        this.i = hh5Var;
        this.j = z2;
        this.k = list2;
        this.l = mf5Var;
        this.m = ji5Var;
        this.n = yg5Var;
        this.o = ob5Var;
        this.p = z3;
        this.q = str5;
        this.r = str6;
        this.s = z4;
        this.t = str7;
        this.u = list3;
        this.v = gi5Var;
        this.w = list4;
        this.x = i;
        this.y = tg5Var;
        this.z = list5;
        this.A = str8;
        this.B = z5;
        this.C = lz0Var;
        this.D = z6;
        this.E = str9;
        this.F = str10;
        this.G = str11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ki5)) {
            return false;
        }
        ki5 ki5Var = (ki5) obj;
        return qp2.o(this.a, ki5Var.a) && this.b == ki5Var.b && qp2.o(this.c, ki5Var.c) && qp2.o(this.d, ki5Var.d) && this.e.equals(ki5Var.e) && this.f == ki5Var.f && qp2.o(this.g, ki5Var.g) && this.h == ki5Var.h && qp2.o(this.i, ki5Var.i) && this.j == ki5Var.j && qp2.o(this.k, ki5Var.k) && this.l == ki5Var.l && this.m == ki5Var.m && this.n == ki5Var.n && this.o == ki5Var.o && this.p == ki5Var.p && qp2.o(this.q, ki5Var.q) && qp2.o(this.r, ki5Var.r) && this.s == ki5Var.s && qp2.o(this.t, ki5Var.t) && qp2.o(this.u, ki5Var.u) && qp2.o(this.v, ki5Var.v) && qp2.o(this.w, ki5Var.w) && this.x == ki5Var.x && this.y.equals(ki5Var.y) && qp2.o(this.z, ki5Var.z) && qp2.o(this.A, ki5Var.A) && this.B == ki5Var.B && this.C == ki5Var.C && this.D == ki5Var.D && qp2.o(this.E, ki5Var.E) && qp2.o(this.F, ki5Var.F) && qp2.o(this.G, ki5Var.G);
    }

    public final int hashCode() {
        int iE = gt2.e((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        String str = this.d;
        int iF = gt2.f(ps4.c((iE + (str == null ? 0 : str.hashCode())) * 31, this.e, 31), 31, this.f);
        String str2 = this.g;
        int iHashCode = (this.h.hashCode() + ((iF + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        hh5 hh5Var = this.i;
        int iF2 = gt2.f((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + gt2.e(gt2.f((iHashCode + (hh5Var == null ? 0 : hh5Var.hashCode())) * 31, 31, this.j), 31, this.k)) * 31)) * 31)) * 31)) * 31, 31, this.p);
        String str3 = this.q;
        int iE2 = gt2.e(ps4.c(gt2.f(ps4.c((iF2 + (str3 == null ? 0 : str3.hashCode())) * 31, this.r, 31), 31, this.s), this.t, 31), 31, this.u);
        gi5 gi5Var = this.v;
        int iC = ps4.c(ps4.c(gt2.f((this.C.hashCode() + gt2.f(ps4.c(gt2.e((this.y.hashCode() + ps4.b(this.x, gt2.e((iE2 + (gi5Var == null ? 0 : gi5Var.hashCode())) * 31, 31, this.w), 31)) * 31, 31, this.z), this.A, 31), 31, this.B)) * 31, 31, this.D), this.E, 31), this.F, 31);
        String str4 = this.G;
        return iC + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchUiState(query=");
        sb.append(this.a);
        sb.append(", selectedEngine=");
        sb.append(this.b);
        sb.append(", suggestions=");
        sb.append(this.c);
        sb.append(", aiBrowserBaseUrl=");
        sb.append(this.d);
        sb.append(", aiBrowserEndpointDraft=");
        sb.append(this.e);
        sb.append(", aiBrowserEndpointError=");
        sb.append(this.f);
        sb.append(", nativeResultQuery=");
        sb.append(this.g);
        sb.append(", serviceHealth=");
        sb.append(this.h);
        sb.append(", researchAnswer=");
        sb.append(this.i);
        sb.append(", isResearching=");
        sb.append(this.j);
        sb.append(", openTabMatches=");
        sb.append(this.k);
        sb.append(", category=");
        sb.append(this.l);
        sb.append(", timeRange=");
        sb.append(this.m);
        sb.append(", language=");
        sb.append(this.n);
        sb.append(", safeSearch=");
        sb.append(this.o);
        sb.append(", safeSearchSaveError=");
        sb.append(this.p);
        sb.append(", domainScope=");
        l8.o(sb, this.q, ", domainDraft=", this.r, ", domainError=");
        sb.append(this.s);
        sb.append(", workspaceNameDraft=");
        sb.append(this.t);
        sb.append(", savedWorkspaces=");
        sb.append(this.u);
        sb.append(", serviceCapabilities=");
        sb.append(this.v);
        sb.append(", relatedQueries=");
        sb.append(this.w);
        sb.append(", unavailableEngineCount=");
        sb.append(this.x);
        sb.append(", healthSummary=");
        sb.append(this.y);
        sb.append(", connectors=");
        sb.append(this.z);
        sb.append(", connectorEndpointDraft=");
        sb.append(this.A);
        sb.append(", connectorConsent=");
        sb.append(this.B);
        sb.append(", connectorSetupState=");
        sb.append(this.C);
        sb.append(", connectorAuthenticationEnabled=");
        sb.append(this.D);
        sb.append(", connectorBearerTokenDraft=");
        l8.o(sb, this.E, ", connectorCertificatePinsDraft=", this.F, ", editingConnectorId=");
        return ps4.n(sb, this.G, ")");
    }
}
