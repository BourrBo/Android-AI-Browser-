package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gh5 {
    public final List a;
    public final List b;
    public final String c;
    public final boolean d;
    public final lz0 e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;

    public gh5(List list, List list2, String str, boolean z, lz0 lz0Var, boolean z2, String str2, String str3, String str4) {
        list.getClass();
        list2.getClass();
        str.getClass();
        lz0Var.getClass();
        str2.getClass();
        str3.getClass();
        this.a = list;
        this.b = list2;
        this.c = str;
        this.d = z;
        this.e = lz0Var;
        this.f = z2;
        this.g = str2;
        this.h = str3;
        this.i = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh5)) {
            return false;
        }
        gh5 gh5Var = (gh5) obj;
        return qp2.o(this.a, gh5Var.a) && qp2.o(this.b, gh5Var.b) && qp2.o(this.c, gh5Var.c) && this.d == gh5Var.d && this.e == gh5Var.e && this.f == gh5Var.f && qp2.o(this.g, gh5Var.g) && qp2.o(this.h, gh5Var.h) && qp2.o(this.i, gh5Var.i);
    }

    public final int hashCode() {
        int iC = ps4.c(ps4.c(gt2.f((this.e.hashCode() + gt2.f(ps4.c(gt2.e(this.a.hashCode() * 31, 31, this.b), this.c, 31), 31, this.d)) * 31, 31, this.f), this.g, 31), this.h, 31);
        String str = this.i;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchOperationsState(healthSamples=");
        sb.append(this.a);
        sb.append(", connectors=");
        sb.append(this.b);
        sb.append(", connectorDraft=");
        sb.append(this.c);
        sb.append(", connectorConsent=");
        sb.append(this.d);
        sb.append(", connectorSetupState=");
        sb.append(this.e);
        sb.append(", authenticationEnabled=");
        sb.append(this.f);
        sb.append(", bearerTokenDraft=");
        l8.o(sb, this.g, ", certificatePinsDraft=", this.h, ", editingConnectorId=");
        return ps4.n(sb, this.i, ")");
    }
}
