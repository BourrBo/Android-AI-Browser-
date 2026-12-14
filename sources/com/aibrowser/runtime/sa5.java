package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class sa5 {
    public final boolean a;
    public final boolean b;
    public final List c;
    public final String d;
    public final boolean e;
    public final String f;

    public sa5(boolean z, boolean z2, List list, String str, boolean z3, String str2) {
        list.getClass();
        this.a = z;
        this.b = z2;
        this.c = list;
        this.d = str;
        this.e = z3;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sa5)) {
            return false;
        }
        sa5 sa5Var = (sa5) obj;
        return this.a == sa5Var.a && this.b == sa5Var.b && qp2.o(this.c, sa5Var.c) && qp2.o(this.d, sa5Var.d) && this.e == sa5Var.e && qp2.o(this.f, sa5Var.f);
    }

    public final int hashCode() {
        int iE = gt2.e(gt2.f(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iF = gt2.f((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.e);
        String str2 = this.f;
        return iF + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "RuntimeSecurityStatus(debuggerAttached=" + this.a + ", debuggableBuild=" + this.b + ", rootIndicators=" + this.c + ", signingCertificateSha256=" + this.d + ", signingIdentityVerified=" + this.e + ", installerPackage=" + this.f + ")";
    }
}
