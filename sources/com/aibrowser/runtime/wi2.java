package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wi2 {
    public static final wi2 o;
    public final ty1 a;
    public final u21 b;
    public final u21 c;
    public final u21 d;
    public final aj0 e;
    public final aj0 f;
    public final aj0 g;
    public final k82 h;
    public final k82 i;
    public final k82 j;
    public final st5 k;
    public final dd5 l;
    public final rr4 m;
    public final cx1 n;

    static {
        dj6 dj6Var = dj6.v;
        vx2 vx2Var = ty1.k;
        za1 za1Var = ui1.a;
        qa1 qa1Var = qa1.m;
        h05 h05Var = st5.g;
        rr4 rr4Var = rr4.k;
        cx1 cx1Var = cx1.b;
        iq1 iq1Var = iq1.k;
        aj0 aj0Var = aj0.ENABLED;
        o = new wi2(vx2Var, iq1Var, qa1Var, qa1Var, aj0Var, aj0Var, aj0Var, dj6Var, dj6Var, dj6Var, h05Var, dd5.l, rr4Var, cx1Var);
    }

    public wi2(ty1 ty1Var, u21 u21Var, u21 u21Var2, u21 u21Var3, aj0 aj0Var, aj0 aj0Var2, aj0 aj0Var3, k82 k82Var, k82 k82Var2, k82 k82Var3, st5 st5Var, dd5 dd5Var, rr4 rr4Var, cx1 cx1Var) {
        this.a = ty1Var;
        this.b = u21Var;
        this.c = u21Var2;
        this.d = u21Var3;
        this.e = aj0Var;
        this.f = aj0Var2;
        this.g = aj0Var3;
        this.h = k82Var;
        this.i = k82Var2;
        this.j = k82Var3;
        this.k = st5Var;
        this.l = dd5Var;
        this.m = rr4Var;
        this.n = cx1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wi2)) {
            return false;
        }
        wi2 wi2Var = (wi2) obj;
        return qp2.o(this.a, wi2Var.a) && qp2.o(this.b, wi2Var.b) && qp2.o(this.c, wi2Var.c) && qp2.o(this.d, wi2Var.d) && this.e == wi2Var.e && this.f == wi2Var.f && this.g == wi2Var.g && qp2.o(this.h, wi2Var.h) && qp2.o(this.i, wi2Var.i) && qp2.o(this.j, wi2Var.j) && qp2.o(this.k, wi2Var.k) && this.l == wi2Var.l && this.m == wi2Var.m && qp2.o(this.n, wi2Var.n);
    }

    public final int hashCode() {
        return this.n.a.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + l8.c(l8.c(l8.c((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.h), 31, this.i), 31, this.j)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Defaults(fileSystem=" + this.a + ", interceptorCoroutineContext=" + this.b + ", fetcherCoroutineContext=" + this.c + ", decoderCoroutineContext=" + this.d + ", memoryCachePolicy=" + this.e + ", diskCachePolicy=" + this.f + ", networkCachePolicy=" + this.g + ", placeholderFactory=" + this.h + ", errorFactory=" + this.i + ", fallbackFactory=" + this.j + ", sizeResolver=" + this.k + ", scale=" + this.l + ", precision=" + this.m + ", extras=" + this.n + ")";
    }
}
