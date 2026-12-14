package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wr5 extends v0 {
    public final vy2 l;
    public final List m;
    public final boolean n;
    public final List o;
    public final a03 p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final gy2 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr5(vy2 vy2Var, List list, boolean z, List list2, a03 a03Var, boolean z2, boolean z3, boolean z4, gy2 gy2Var, z72 z72Var) {
        super(z72Var);
        vy2Var.getClass();
        list.getClass();
        list2.getClass();
        this.l = vy2Var;
        this.m = list;
        this.n = z;
        this.o = list2;
        this.p = a03Var;
        this.q = z2;
        this.r = z3;
        this.s = z4;
        this.t = gy2Var;
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean A() {
        return this.r;
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean F() {
        return false;
    }

    @Override // com.aibrowser.runtime.a03
    public final List I() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.a03
    public final vy2 J() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean K() {
        return this.s;
    }

    @Override // com.aibrowser.runtime.v0
    public final v0 O() {
        return null;
    }

    @Override // com.aibrowser.runtime.v0
    public final v0 P(boolean z) {
        return new wr5(this.l, this.m, this.n && !z, this.o, this.p, z, this.r, this.s, this.t, null);
    }

    @Override // com.aibrowser.runtime.v0
    public final v0 S(boolean z) {
        gy2 gy2Var;
        vy2 vy2Var = this.l;
        boolean z2 = vy2Var instanceof gy2;
        vy2 vy2VarB = vy2Var;
        if (z2) {
            gy2Var = (gy2) vy2Var;
            if (z) {
                vy2VarB = f35.a.b(hw2.n(gy2Var));
            } else {
                Class clsO = hw2.o(gy2Var);
                if (clsO != null) {
                    vy2VarB = gy2Var;
                    vy2VarB = f35.a.b(clsO);
                }
            }
        }
        vy2VarB = gy2Var;
        return new wr5(vy2VarB, this.m, z, this.o, this.p, false, this.r, this.s, this.t, null);
    }

    @Override // com.aibrowser.runtime.v0
    public final v0 T() {
        return null;
    }

    @Override // com.aibrowser.runtime.v0
    public final a03 a() {
        return this.p;
    }

    @Override // com.aibrowser.runtime.v0
    public final gy2 f() {
        return this.t;
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean w() {
        return this.q;
    }

    @Override // com.aibrowser.runtime.a03
    public final boolean z() {
        return this.n;
    }
}
