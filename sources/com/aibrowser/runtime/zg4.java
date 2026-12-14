package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zg4 extends ah4 implements Iterable, az2 {
    public final List k;
    public final Object l;
    public final Object m;
    public final int n;
    public final int o;

    static {
        new zg4(lq1.k, null, null, 0, 0);
    }

    public zg4(List list, Integer num, Integer num2, int i, int i2) {
        this.k = list;
        this.l = num;
        this.m = num2;
        this.n = i;
        this.o = i2;
        if (i != Integer.MIN_VALUE && i < 0) {
            lw.n("itemsBefore cannot be negative");
            throw null;
        }
        if (i2 == Integer.MIN_VALUE || i2 >= 0) {
            return;
        }
        lw.n("itemsAfter cannot be negative");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zg4)) {
            return false;
        }
        zg4 zg4Var = (zg4) obj;
        return this.k.equals(zg4Var.k) && qp2.o(this.l, zg4Var.l) && qp2.o(this.m, zg4Var.m) && this.n == zg4Var.n && this.o == zg4Var.o;
    }

    public final int hashCode() {
        int iHashCode = this.k.hashCode() * 31;
        Object obj = this.l;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.m;
        return Integer.hashCode(this.o) + ps4.b(this.n, (iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31, 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.k.listIterator();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoadResult.Page(\n                    |   data size: ");
        List list = this.k;
        sb.append(list.size());
        sb.append("\n                    |   first Item: ");
        sb.append(is0.F0(list));
        sb.append("\n                    |   last Item: ");
        sb.append(is0.O0(list));
        sb.append("\n                    |   nextKey: ");
        sb.append(this.m);
        sb.append("\n                    |   prevKey: ");
        sb.append(this.l);
        sb.append("\n                    |   itemsBefore: ");
        sb.append(this.n);
        sb.append("\n                    |   itemsAfter: ");
        sb.append(this.o);
        sb.append("\n                    |) ");
        return k06.O(sb.toString());
    }
}
