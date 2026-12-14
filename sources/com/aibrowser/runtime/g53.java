package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g53 {
    public final boolean a;
    public final String b;
    public final String c;

    public g53(String str, int i, String str2) {
        boolean z = (i & 1) == 0;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g53)) {
            return false;
        }
        g53 g53Var = (g53) obj;
        return this.a == g53Var.a && qp2.o(this.b, g53Var.b) && qp2.o(this.c, g53Var.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LanSearchPairingUiState(inProgress=");
        sb.append(this.a);
        sb.append(", successMessage=");
        sb.append(this.b);
        sb.append(", errorMessage=");
        return ps4.n(sb, this.c, ")");
    }
}
