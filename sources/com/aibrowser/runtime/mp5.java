package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mp5 {
    public final kj5 a;
    public final sa5 b;
    public final rt4 c;
    public final boolean d;
    public final boolean e;
    public final po5 f;

    public mp5(kj5 kj5Var, sa5 sa5Var, rt4 rt4Var, boolean z, boolean z2, po5 po5Var) {
        kj5Var.getClass();
        rt4Var.getClass();
        this.a = kj5Var;
        this.b = sa5Var;
        this.c = rt4Var;
        this.d = z;
        this.e = z2;
        this.f = po5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mp5)) {
            return false;
        }
        mp5 mp5Var = (mp5) obj;
        return qp2.o(this.a, mp5Var.a) && qp2.o(this.b, mp5Var.b) && qp2.o(this.c, mp5Var.c) && this.d == mp5Var.d && this.e == mp5Var.e && this.f == mp5Var.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        sa5 sa5Var = this.b;
        int iF = gt2.f(gt2.f((this.c.hashCode() + ((iHashCode + (sa5Var == null ? 0 : sa5Var.hashCode())) * 31)) * 31, 31, this.d), 31, this.e);
        po5 po5Var = this.f;
        return iF + (po5Var != null ? po5Var.hashCode() : 0);
    }

    public final String toString() {
        return "SettingsUiState(preferences=" + this.a + ", runtimeSecurity=" + this.b + ", privacyFilters=" + this.c + ", isClearingBrowsingData=" + this.d + ", isBackupBusy=" + this.e + ", message=" + this.f + ")";
    }
}
