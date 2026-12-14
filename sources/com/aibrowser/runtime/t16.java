package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t16 implements cj2 {
    public final ni2 a;
    public final yi2 b;
    public final j51 c;
    public final xm3 d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public t16(ni2 ni2Var, yi2 yi2Var, j51 j51Var, xm3 xm3Var, String str, boolean z, boolean z2) {
        this.a = ni2Var;
        this.b = yi2Var;
        this.c = j51Var;
        this.d = xm3Var;
        this.e = str;
        this.f = z;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t16)) {
            return false;
        }
        t16 t16Var = (t16) obj;
        return qp2.o(this.a, t16Var.a) && qp2.o(this.b, t16Var.b) && this.c == t16Var.c && qp2.o(this.d, t16Var.d) && qp2.o(this.e, t16Var.e) && this.f == t16Var.f && this.g == t16Var.g;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        xm3 xm3Var = this.d;
        int iHashCode2 = (iHashCode + (xm3Var == null ? 0 : xm3Var.hashCode())) * 31;
        String str = this.e;
        return Boolean.hashCode(this.g) + gt2.f((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f);
    }

    @Override // com.aibrowser.runtime.cj2
    public final ni2 j() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.cj2
    public final yi2 k() {
        return this.b;
    }

    public final String toString() {
        return "SuccessResult(image=" + this.a + ", request=" + this.b + ", dataSource=" + this.c + ", memoryCacheKey=" + this.d + ", diskCacheKey=" + this.e + ", isSampled=" + this.f + ", isPlaceholderCached=" + this.g + ")";
    }
}
