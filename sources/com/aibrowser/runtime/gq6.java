package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gq6 extends eq6 {
    public final String k;
    public final List l;
    public final int m;
    public final ed0 n;
    public final float o;
    public final ed0 p;
    public final float q;
    public final float r;
    public final int s;
    public final int t;
    public final float u;
    public final float v;
    public final float w;
    public final float x;

    public gq6(String str, List list, int i, ed0 ed0Var, float f, ed0 ed0Var2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        this.k = str;
        this.l = list;
        this.m = i;
        this.n = ed0Var;
        this.o = f;
        this.p = ed0Var2;
        this.q = f2;
        this.r = f3;
        this.s = i2;
        this.t = i3;
        this.u = f4;
        this.v = f5;
        this.w = f6;
        this.x = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gq6.class != obj.getClass()) {
            return false;
        }
        gq6 gq6Var = (gq6) obj;
        return this.k.equals(gq6Var.k) && qp2.o(this.n, gq6Var.n) && this.o == gq6Var.o && qp2.o(this.p, gq6Var.p) && this.q == gq6Var.q && this.r == gq6Var.r && this.s == gq6Var.s && this.t == gq6Var.t && this.u == gq6Var.u && this.v == gq6Var.v && this.w == gq6Var.w && this.x == gq6Var.x && this.m == gq6Var.m && qp2.o(this.l, gq6Var.l);
    }

    public final int hashCode() {
        int iE = gt2.e(this.k.hashCode() * 31, 31, this.l);
        ed0 ed0Var = this.n;
        int iB = l8.b(this.o, (iE + (ed0Var != null ? ed0Var.hashCode() : 0)) * 31, 31);
        ed0 ed0Var2 = this.p;
        return Integer.hashCode(this.m) + l8.b(this.x, l8.b(this.w, l8.b(this.v, l8.b(this.u, ps4.b(this.t, ps4.b(this.s, l8.b(this.r, l8.b(this.q, (iB + (ed0Var2 != null ? ed0Var2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
