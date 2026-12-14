package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k7 {
    public final String a;
    public final boolean b;
    public final Set c;
    public final boolean d;
    public final String e;

    public k7(String str, boolean z, Set set, boolean z2, String str2) {
        this.a = str;
        this.b = z;
        this.c = set;
        this.d = z2;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k7)) {
            return false;
        }
        k7 k7Var = (k7) obj;
        return qp2.o(this.a, k7Var.a) && this.b == k7Var.b && this.c.equals(k7Var.c) && this.d == k7Var.d && qp2.o(this.e, k7Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iF = gt2.f((this.c.hashCode() + gt2.f((str == null ? 0 : str.hashCode()) * 31, 31, this.b)) * 31, 31, this.d);
        String str2 = this.e;
        return iF + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiBrowserSearchConnectionSecurity(endpoint=");
        sb.append(this.a);
        sb.append(", authenticated=");
        sb.append(this.b);
        sb.append(", certificatePins=");
        sb.append(this.c);
        sb.append(", trustPairedSelfSignedCertificate=");
        sb.append(this.d);
        sb.append(", pairedCertificateDer=");
        return ps4.n(sb, this.e, ")");
    }
}
