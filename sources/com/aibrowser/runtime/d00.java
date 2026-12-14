package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d00 extends jy3 {
    public final iy3 a;
    public final hy3 b;

    public d00(iy3 iy3Var, hy3 hy3Var) {
        this.a = iy3Var;
        this.b = hy3Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jy3) {
            jy3 jy3Var = (jy3) obj;
            iy3 iy3Var = this.a;
            if (iy3Var != null ? iy3Var.equals(((d00) jy3Var).a) : ((d00) jy3Var).a == null) {
                hy3 hy3Var = this.b;
                if (hy3Var != null ? hy3Var.equals(((d00) jy3Var).b) : ((d00) jy3Var).b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        iy3 iy3Var = this.a;
        int iHashCode = ((iy3Var == null ? 0 : iy3Var.hashCode()) ^ 1000003) * 1000003;
        hy3 hy3Var = this.b;
        return iHashCode ^ (hy3Var != null ? hy3Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
