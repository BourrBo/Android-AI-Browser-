package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zf2 {
    public final String a;
    public final boolean b;
    public final kg5 c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public zf2(String str, boolean z, kg5 kg5Var, String str2, boolean z2, boolean z3, boolean z4) {
        str.getClass();
        kg5Var.getClass();
        this.a = str;
        this.b = z;
        this.c = kg5Var;
        this.d = str2;
        this.e = z2;
        this.f = z3;
        this.g = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zf2)) {
            return false;
        }
        zf2 zf2Var = (zf2) obj;
        return qp2.o(this.a, zf2Var.a) && this.b == zf2Var.b && this.c == zf2Var.c && qp2.o(this.d, zf2Var.d) && this.e == zf2Var.e && this.f == zf2Var.f && this.g == zf2Var.g;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + gt2.f(this.a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.d;
        return Boolean.hashCode(this.g) + gt2.f(gt2.f((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31, this.f);
    }

    public final String toString() {
        return "HomeUiState(address=" + this.a + ", isPrivacyNoticeVisible=" + this.b + ", selectedSearchEngine=" + this.c + ", aiBrowserBaseUrl=" + this.d + ", showShortcuts=" + this.e + ", showPrivacyCard=" + this.f + ", showPrivacyDashboard=" + this.g + ")";
    }
}
