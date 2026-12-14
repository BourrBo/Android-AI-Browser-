package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cq6 extends eq6 implements Iterable, az2 {
    public final String k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final float q;
    public final float r;
    public final List s;
    public final ArrayList t;

    public cq6(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, ArrayList arrayList) {
        this.k = str;
        this.l = f;
        this.m = f2;
        this.n = f3;
        this.o = f4;
        this.p = f5;
        this.q = f6;
        this.r = f7;
        this.s = list;
        this.t = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof cq6)) {
            return false;
        }
        cq6 cq6Var = (cq6) obj;
        return qp2.o(this.k, cq6Var.k) && this.l == cq6Var.l && this.m == cq6Var.m && this.n == cq6Var.n && this.o == cq6Var.o && this.p == cq6Var.p && this.q == cq6Var.q && this.r == cq6Var.r && qp2.o(this.s, cq6Var.s) && this.t.equals(cq6Var.t);
    }

    public final int hashCode() {
        return this.t.hashCode() + gt2.e(l8.b(this.r, l8.b(this.q, l8.b(this.p, l8.b(this.o, l8.b(this.n, l8.b(this.m, l8.b(this.l, this.k.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.s);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new em4(this);
    }
}
