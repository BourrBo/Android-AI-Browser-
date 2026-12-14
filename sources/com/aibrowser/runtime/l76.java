package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l76 implements CharSequence {
    public final List k;
    public final za6 l;
    public final CharSequence m;
    public final long n;
    public final zb6 o;
    public final gh4 p;

    public l76(CharSequence charSequence, long j, zb6 zb6Var, gh4 gh4Var, List list, List list2, za6 za6Var, int i) {
        zb6Var = (i & 4) != 0 ? null : zb6Var;
        gh4Var = (i & 8) != 0 ? null : gh4Var;
        list = (i & 16) != 0 ? null : list;
        za6Var = (i & 64) != 0 ? null : za6Var;
        this.k = list;
        this.l = za6Var;
        this.m = charSequence instanceof l76 ? ((l76) charSequence).m : charSequence;
        this.n = fo2.j(j, charSequence.length());
        this.o = zb6Var != null ? new zb6(fo2.j(zb6Var.a, charSequence.length())) : null;
        this.p = gh4Var != null ? new gh4(gh4Var.k, new zb6(fo2.j(((zb6) gh4Var.l).a, charSequence.length()))) : null;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.m.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l76.class != obj.getClass()) {
            return false;
        }
        l76 l76Var = (l76) obj;
        if (zb6.c(this.n, l76Var.n) && qp2.o(this.o, l76Var.o) && qp2.o(this.p, l76Var.p) && qp2.o(this.k, l76Var.k)) {
            return q06.R(this.m, l76Var.m) && qp2.o(this.l, l76Var.l);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.m.hashCode() * 31;
        int i = zb6.c;
        int iG = gt2.g(this.n, iHashCode, 31);
        zb6 zb6Var = this.o;
        int iHashCode2 = (iG + (zb6Var != null ? Long.hashCode(zb6Var.a) : 0)) * 31;
        gh4 gh4Var = this.p;
        int iHashCode3 = (iHashCode2 + (gh4Var != null ? gh4Var.hashCode() : 0)) * 31;
        List list = this.k;
        int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        za6 za6Var = this.l;
        return iHashCode4 + (za6Var != null ? za6Var.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.m.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.m.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.m.toString();
    }
}
