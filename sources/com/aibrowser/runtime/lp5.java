package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lp5 {
    public final sa5 a;
    public final boolean b;
    public final boolean c;
    public final po5 d;

    public lp5(sa5 sa5Var, boolean z, boolean z2, po5 po5Var) {
        this.a = sa5Var;
        this.b = z;
        this.c = z2;
        this.d = po5Var;
    }

    public static lp5 a(lp5 lp5Var, sa5 sa5Var, boolean z, boolean z2, po5 po5Var, int i) {
        if ((i & 1) != 0) {
            sa5Var = lp5Var.a;
        }
        if ((i & 2) != 0) {
            z = lp5Var.b;
        }
        if ((i & 4) != 0) {
            z2 = lp5Var.c;
        }
        if ((i & 8) != 0) {
            po5Var = lp5Var.d;
        }
        lp5Var.getClass();
        return new lp5(sa5Var, z, z2, po5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lp5)) {
            return false;
        }
        lp5 lp5Var = (lp5) obj;
        return qp2.o(this.a, lp5Var.a) && this.b == lp5Var.b && this.c == lp5Var.c && this.d == lp5Var.d;
    }

    public final int hashCode() {
        sa5 sa5Var = this.a;
        int iF = gt2.f(gt2.f((sa5Var == null ? 0 : sa5Var.hashCode()) * 31, 31, this.b), 31, this.c);
        po5 po5Var = this.d;
        return iF + (po5Var != null ? po5Var.hashCode() : 0);
    }

    public final String toString() {
        return "SettingsTransientState(runtimeSecurity=" + this.a + ", isClearingBrowsingData=" + this.b + ", isBackupBusy=" + this.c + ", message=" + this.d + ")";
    }
}
