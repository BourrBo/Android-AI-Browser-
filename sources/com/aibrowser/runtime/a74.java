package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a74 {
    public final Context a;
    public final jt5 b;
    public final dd5 c;
    public final rr4 d;
    public final String e;
    public final ty1 f;
    public final aj0 g;
    public final aj0 h;
    public final aj0 i;
    public final cx1 j;

    public a74(Context context, jt5 jt5Var, dd5 dd5Var, rr4 rr4Var, String str, ty1 ty1Var, aj0 aj0Var, aj0 aj0Var2, aj0 aj0Var3, cx1 cx1Var) {
        this.a = context;
        this.b = jt5Var;
        this.c = dd5Var;
        this.d = rr4Var;
        this.e = str;
        this.f = ty1Var;
        this.g = aj0Var;
        this.h = aj0Var2;
        this.i = aj0Var3;
        this.j = cx1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a74)) {
            return false;
        }
        a74 a74Var = (a74) obj;
        return qp2.o(this.a, a74Var.a) && qp2.o(this.b, a74Var.b) && this.c == a74Var.c && this.d == a74Var.d && qp2.o(this.e, a74Var.e) && qp2.o(this.f, a74Var.f) && this.g == a74Var.g && this.h == a74Var.h && this.i == a74Var.i && qp2.o(this.j, a74Var.j);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        String str = this.e;
        return this.j.a.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Options(context=" + this.a + ", size=" + this.b + ", scale=" + this.c + ", precision=" + this.d + ", diskCacheKey=" + this.e + ", fileSystem=" + this.f + ", memoryCachePolicy=" + this.g + ", diskCachePolicy=" + this.h + ", networkCachePolicy=" + this.i + ", extras=" + this.j + ")";
    }
}
