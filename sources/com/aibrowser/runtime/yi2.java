package com.aibrowser.runtime;

import android.content.Context;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yi2 {
    public final Context a;
    public final Object b;
    public final g56 c;
    public final Map d;
    public final ty1 e;
    public final u21 f;
    public final u21 g;
    public final u21 h;
    public final aj0 i;
    public final aj0 j;
    public final aj0 k;
    public final k82 l;
    public final k82 m;
    public final k82 n;
    public final st5 o;
    public final dd5 p;
    public final rr4 q;
    public final cx1 r;
    public final xi2 s;
    public final wi2 t;

    public yi2(Context context, Object obj, g56 g56Var, Map map, ty1 ty1Var, u21 u21Var, u21 u21Var2, u21 u21Var3, aj0 aj0Var, aj0 aj0Var2, aj0 aj0Var3, k82 k82Var, k82 k82Var2, k82 k82Var3, st5 st5Var, dd5 dd5Var, rr4 rr4Var, cx1 cx1Var, xi2 xi2Var, wi2 wi2Var) {
        this.a = context;
        this.b = obj;
        this.c = g56Var;
        this.d = map;
        this.e = ty1Var;
        this.f = u21Var;
        this.g = u21Var2;
        this.h = u21Var3;
        this.i = aj0Var;
        this.j = aj0Var2;
        this.k = aj0Var3;
        this.l = k82Var;
        this.m = k82Var2;
        this.n = k82Var3;
        this.o = st5Var;
        this.p = dd5Var;
        this.q = rr4Var;
        this.r = cx1Var;
        this.s = xi2Var;
        this.t = wi2Var;
    }

    public static vi2 a(yi2 yi2Var) {
        Context context = yi2Var.a;
        yi2Var.getClass();
        return new vi2(yi2Var, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi2)) {
            return false;
        }
        yi2 yi2Var = (yi2) obj;
        return qp2.o(this.a, yi2Var.a) && this.b.equals(yi2Var.b) && qp2.o(this.c, yi2Var.c) && this.d.equals(yi2Var.d) && qp2.o(this.e, yi2Var.e) && qp2.o(this.f, yi2Var.f) && qp2.o(this.g, yi2Var.g) && qp2.o(this.h, yi2Var.h) && this.i == yi2Var.i && this.j == yi2Var.j && this.k == yi2Var.k && qp2.o(this.l, yi2Var.l) && qp2.o(this.m, yi2Var.m) && qp2.o(this.n, yi2Var.n) && qp2.o(this.o, yi2Var.o) && this.p == yi2Var.p && this.q == yi2Var.q && this.r.equals(yi2Var.r) && this.s.equals(yi2Var.s) && qp2.o(this.t, yi2Var.t);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        g56 g56Var = this.c;
        return this.t.hashCode() + ((this.s.hashCode() + ((this.r.a.hashCode() + ((this.q.hashCode() + ((this.p.hashCode() + ((this.o.hashCode() + l8.c(l8.c(l8.c((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((iHashCode + (g56Var == null ? 0 : g56Var.hashCode())) * 29791)) * 961)) * 29791)) * 31)) * 31)) * 31)) * 31)) * 31)) * 961, 31, this.l), 31, this.m), 31, this.n)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ImageRequest(context=" + this.a + ", data=" + this.b + ", target=" + this.c + ", listener=null, memoryCacheKey=null, memoryCacheKeyExtras=" + this.d + ", diskCacheKey=null, fileSystem=" + this.e + ", fetcherFactory=null, decoderFactory=null, interceptorCoroutineContext=" + this.f + ", fetcherCoroutineContext=" + this.g + ", decoderCoroutineContext=" + this.h + ", memoryCachePolicy=" + this.i + ", diskCachePolicy=" + this.j + ", networkCachePolicy=" + this.k + ", placeholderMemoryCacheKey=null, placeholderFactory=" + this.l + ", errorFactory=" + this.m + ", fallbackFactory=" + this.n + ", sizeResolver=" + this.o + ", scale=" + this.p + ", precision=" + this.q + ", extras=" + this.r + ", defined=" + this.s + ", defaults=" + this.t + ")";
    }
}
