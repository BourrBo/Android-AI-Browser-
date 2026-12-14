package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m04 extends up0 {
    public final boolean q;
    public final ArrayList r;
    public final iq0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m04(ci3 ci3Var, fq0 fq0Var, cv3 cv3Var, boolean z, int i) {
        super(ci3Var, fq0Var, cv3Var, qw5.h);
        fq0Var.getClass();
        this.q = z;
        yn2 yn2VarR = et2.R(0, i);
        ArrayList arrayList = new ArrayList(js0.p0(yn2VarR, 10));
        Iterator it = yn2VarR.iterator();
        while (((xn2) it).m) {
            int iNextInt = ((rn2) it).nextInt();
            arrayList.add(uj6.w0(this, yp6.m, cv3.e("T" + iNextInt), iNextInt, ci3Var));
        }
        this.r = arrayList;
        List listC = o98.c(this);
        int i2 = tf1.a;
        xq3 xq3VarC = rf1.c(this);
        xq3VarC.getClass();
        this.s = new iq0(this, listC, hw2.w(xq3VarC.f().e()), ci3Var);
    }

    @Override // com.aibrowser.runtime.uq3
    public final Collection B() {
        return sq1.k;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean C() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3, com.aibrowser.runtime.k91
    public final uf1 e() {
        uf1 uf1Var = vf1.e;
        uf1Var.getClass();
        return uf1Var;
    }

    @Override // com.aibrowser.runtime.uq3
    public final cq0 f0() {
        return cq0.k;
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

    @Override // com.aibrowser.runtime.up0, com.aibrowser.runtime.km3
    public final boolean l() {
        return false;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.qq0
    public final List l0() {
        return this.r;
    }

    @Override // com.aibrowser.runtime.pq0
    public final zi6 m() {
        return this.s;
    }

    @Override // com.aibrowser.runtime.uq3, com.aibrowser.runtime.km3
    public final fq3 n() {
        return fq3.l;
    }

    @Override // com.aibrowser.runtime.qq0
    public final boolean o() {
        return this.q;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 o0() {
        return tm3.b;
    }

    @Override // com.aibrowser.runtime.uq3
    public final um3 s0(x43 x43Var) {
        return tm3.b;
    }

    @Override // com.aibrowser.runtime.uq3
    public final qp0 t0() {
        return null;
    }

    public final String toString() {
        return "class " + getName() + " (not found)";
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
