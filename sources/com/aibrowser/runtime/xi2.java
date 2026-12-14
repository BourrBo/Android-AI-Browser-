package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xi2 {
    public final u21 a;
    public final u21 b;
    public final u21 c;
    public final st5 d;
    public final dd5 e;
    public final rr4 f;

    public xi2(u21 u21Var, u21 u21Var2, u21 u21Var3, st5 st5Var, dd5 dd5Var, rr4 rr4Var) {
        this.a = u21Var;
        this.b = u21Var2;
        this.c = u21Var3;
        this.d = st5Var;
        this.e = dd5Var;
        this.f = rr4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xi2)) {
            return false;
        }
        xi2 xi2Var = (xi2) obj;
        return qp2.o(this.a, xi2Var.a) && qp2.o(this.b, xi2Var.b) && qp2.o(this.c, xi2Var.c) && qp2.o(this.d, xi2Var.d) && this.e == xi2Var.e && this.f == xi2Var.f;
    }

    public final int hashCode() {
        u21 u21Var = this.a;
        int iHashCode = (u21Var == null ? 0 : u21Var.hashCode()) * 31;
        u21 u21Var2 = this.b;
        int iHashCode2 = (iHashCode + (u21Var2 == null ? 0 : u21Var2.hashCode())) * 31;
        u21 u21Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (u21Var3 == null ? 0 : u21Var3.hashCode())) * 923521;
        dj6 dj6Var = dj6.v;
        int iHashCode4 = (dj6Var.hashCode() + ((dj6Var.hashCode() + ((dj6Var.hashCode() + iHashCode3) * 31)) * 31)) * 31;
        st5 st5Var = this.d;
        int iHashCode5 = (iHashCode4 + (st5Var == null ? 0 : st5Var.hashCode())) * 31;
        dd5 dd5Var = this.e;
        int iHashCode6 = (iHashCode5 + (dd5Var == null ? 0 : dd5Var.hashCode())) * 31;
        rr4 rr4Var = this.f;
        return iHashCode6 + (rr4Var != null ? rr4Var.hashCode() : 0);
    }

    public final String toString() {
        dj6 dj6Var = dj6.v;
        return "Defined(fileSystem=null, interceptorCoroutineContext=" + this.a + ", fetcherCoroutineContext=" + this.b + ", decoderCoroutineContext=" + this.c + ", memoryCachePolicy=null, diskCachePolicy=null, networkCachePolicy=null, placeholderFactory=" + dj6Var + ", errorFactory=" + dj6Var + ", fallbackFactory=" + dj6Var + ", sizeResolver=" + this.d + ", scale=" + this.e + ", precision=" + this.f + ")";
    }
}
