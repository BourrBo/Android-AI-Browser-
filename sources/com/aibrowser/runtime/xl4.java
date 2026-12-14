package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@tn5
public final class xl4 {
    public static final wl4 Companion = new wl4();
    public final nj5 a;
    public final String b;

    public /* synthetic */ xl4(int i, nj5 nj5Var, String str) {
        this.a = (i & 1) == 0 ? new nj5() : nj5Var;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public static xl4 a(xl4 xl4Var, nj5 nj5Var, String str, int i) {
        if ((i & 1) != 0) {
            nj5Var = xl4Var.a;
        }
        if ((i & 2) != 0) {
            str = xl4Var.b;
        }
        xl4Var.getClass();
        nj5Var.getClass();
        return new xl4(nj5Var, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xl4)) {
            return false;
        }
        xl4 xl4Var = (xl4) obj;
        return qp2.o(this.a, xl4Var.a) && qp2.o(this.b, xl4Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "PersistedSecurityState(settings=" + this.a + ", signingCertificateBaseline=" + this.b + ")";
    }

    public xl4(nj5 nj5Var, String str) {
        this.a = nj5Var;
        this.b = str;
    }

    public /* synthetic */ xl4() {
        this(new nj5(), null);
    }
}
