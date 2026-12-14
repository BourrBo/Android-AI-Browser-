package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a92 extends s {
    public static final aq0 v = new aq0(ey5.k, cv3.e("Function"));
    public static final aq0 w = new aq0(ey5.i, cv3.e("KFunction"));
    public final ci3 o;
    public final ie4 p;
    public final o92 q;
    public final int r;
    public final z82 s;
    public final c92 t;
    public final List u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a92(ci3 ci3Var, oe0 oe0Var, o92 o92Var, int i) {
        super(ci3Var, o92Var.a(i));
        oe0Var.getClass();
        this.o = ci3Var;
        this.p = oe0Var;
        this.q = o92Var;
        this.r = i;
        this.s = new z82(this);
        this.t = new c92(ci3Var, this, (byte) 0);
        ArrayList arrayList = new ArrayList();
        yn2 yn2Var = new yn2(1, i, 1);
        ArrayList arrayList2 = new ArrayList(js0.p0(yn2Var, 10));
        Iterator it = yn2Var.iterator();
        while (((xn2) it).m) {
            arrayList.add(uj6.w0(this, yp6.n, cv3.e(hy5.m + ((rn2) it).nextInt()), arrayList.size(), this.o));
            arrayList2.add(nm6.a);
        }
        arrayList.add(uj6.w0(this, yp6.o, cv3.e("R"), arrayList.size(), this.o));
        this.u = is0.j1(arrayList);
        o92 o92Var2 = this.q;
        b92.k.getClass();
        o92Var2.getClass();
        if (o92Var2.equals(k92.d) || o92Var2.equals(n92.d) || o92Var2.equals(l92.d)) {
            return;
        }
        o92Var2.equals(m92.d);
    }

    @Override // com.aibrowser.runtime.uq3
    public final Collection B() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean C() {
        return false;
    }

    @Override // com.aibrowser.runtime.h91
    public final qw5 d() {
        return qw5.h;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3, com.aibrowser.runtime.k91
    public final uf1 e() {
        uf1 uf1Var = vf1.e;
        uf1Var.getClass();
        return uf1Var;
    }

    @Override // com.aibrowser.runtime.uq3
    public final cq0 f0() {
        return cq0.l;
    }

    @Override // com.aibrowser.runtime.vm
    public final wn getAnnotations() {
        return pm8.m;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean j() {
        return false;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean j0() {
        return false;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean l() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.qq0
    public final List l0() {
        return this.u;
    }

    @Override // com.aibrowser.runtime.pq0
    public final zi6 m() {
        return this.s;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3
    public final fq3 n() {
        return fq3.o;
    }

    @Override // com.aibrowser.runtime.qq0
    public final boolean o() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 o0() {
        return tm3.b;
    }

    @Override // com.aibrowser.runtime.f91
    public final f91 q() {
        return this.p;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 s0(x43 x43Var) {
        return this.t;
    }

    @Override // com.aibrowser.runtime.uq3
    public final qp0 t0() {
        return null;
    }

    public final String toString() {
        String strB = getName().b();
        strB.getClass();
        return strB;
    }

    @Override // com.aibrowser.runtime.uq3
    public final lp6 u0() {
        return null;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean v0() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean w0() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean x0() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3
    public final boolean y0() {
        return false;
    }
}
