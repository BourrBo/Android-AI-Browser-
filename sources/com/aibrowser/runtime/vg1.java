package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vg1 extends i91 implements mg1, qq0 {
    public zr5 A;
    public final ci3 o;
    public final uf1 p;
    public List q;
    public final e2 r;
    public final tw4 s;
    public final ev3 t;
    public final ri1 u;
    public final cr6 v;
    public final jg1 w;
    public zr5 x;
    public zr5 y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg1(ci3 ci3Var, f91 f91Var, wn wnVar, cv3 cv3Var, uf1 uf1Var, tw4 tw4Var, ev3 ev3Var, ri1 ri1Var, cr6 cr6Var, jg1 jg1Var) {
        super(f91Var, wnVar, cv3Var, qw5.h);
        ci3Var.getClass();
        f91Var.getClass();
        uf1Var.getClass();
        tw4Var.getClass();
        ev3Var.getClass();
        ri1Var.getClass();
        cr6Var.getClass();
        ci3Var.getClass();
        f91Var.getClass();
        uf1Var.getClass();
        this.o = ci3Var;
        this.p = uf1Var;
        ci3Var.a(new d2(this, (byte) 0));
        this.r = new e2(this);
        this.s = tw4Var;
        this.t = ev3Var;
        this.u = ri1Var;
        this.v = cr6Var;
        this.w = jg1Var;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean C() {
        return false;
    }

    @Override // com.aibrowser.runtime.mg1
    public final ri1 H() {
        return this.u;
    }

    @Override // com.aibrowser.runtime.mg1
    public final ev3 L() {
        return this.t;
    }

    @Override // com.aibrowser.runtime.mg1
    public final jg1 M() {
        return this.w;
    }

    @Override // com.aibrowser.runtime.pq0
    public final zr5 Z() {
        zr5 zr5Var = this.A;
        if (zr5Var != null) {
            return zr5Var;
        }
        qp2.m0("defaultTypeImpl");
        throw null;
    }

    @Override // com.aibrowser.runtime.km3, com.aibrowser.runtime.k91
    public final uf1 e() {
        return this.p;
    }

    @Override // com.aibrowser.runtime.q16
    public final h91 g(gk6 gk6Var) {
        gk6Var.getClass();
        if (gk6Var.a.e()) {
            return this;
        }
        f91 f91VarQ = q();
        f91VarQ.getClass();
        wn annotations = getAnnotations();
        annotations.getClass();
        cv3 name = getName();
        name.getClass();
        vg1 vg1Var = new vg1(this.o, f91VarQ, annotations, name, this.p, this.s, this.t, this.u, this.v, this.w);
        List listL0 = l0();
        zr5 zr5VarV0 = v0();
        yp6 yp6Var = yp6.m;
        vg1Var.w0(listL0, r98.a(gk6Var.f(zr5VarV0, yp6Var)), r98.a(gk6Var.f(u0(), yp6Var)));
        return vg1Var;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean j0() {
        return false;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean l() {
        return false;
    }

    @Override // com.aibrowser.runtime.qq0
    public final List l0() {
        List list = this.q;
        if (list != null) {
            return list;
        }
        qp2.m0("declaredTypeParametersImpl");
        throw null;
    }

    @Override // com.aibrowser.runtime.pq0
    public final zi6 m() {
        return this.r;
    }

    @Override // com.aibrowser.runtime.qq0
    public final boolean o() {
        return lk6.c(v0(), new m(this, (byte) 4), null);
    }

    public final uq3 t0() {
        if (zo8.a(u0())) {
            return null;
        }
        pq0 pq0VarA = u0().o0().A();
        if (pq0VarA instanceof uq3) {
            return (uq3) pq0VarA;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.g91
    public final String toString() {
        return "typealias " + getName().b();
    }

    public final zr5 u0() {
        zr5 zr5Var = this.y;
        if (zr5Var != null) {
            return zr5Var;
        }
        qp2.m0("expandedType");
        throw null;
    }

    public final zr5 v0() {
        zr5 zr5Var = this.x;
        if (zr5Var != null) {
            return zr5Var;
        }
        qp2.m0("underlyingType");
        throw null;
    }

    @Override // com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return j91Var.l(this, obj);
    }

    public final void w0(List list, zr5 zr5Var, zr5 zr5Var2) {
        um3 um3VarR0;
        zr5 zr5VarE;
        zr5Var.getClass();
        zr5Var2.getClass();
        this.q = list;
        this.x = zr5Var;
        this.y = zr5Var2;
        this.z = o98.c(this);
        uq3 uq3VarT0 = t0();
        if (uq3VarT0 == null || (um3VarR0 = uq3VarT0.r0()) == null) {
            um3VarR0 = tm3.b;
        }
        um3 um3Var = um3VarR0;
        dj6 dj6Var = new dj6(this, (byte) 11);
        tu1 tu1Var = lk6.a;
        if (xu1.f(this)) {
            zr5VarE = xu1.c(vu1.u, toString());
        } else {
            zi6 zi6VarM = m();
            if (zi6VarM == null) {
                lk6.a(12);
                throw null;
            }
            List listD = lk6.d(((e2) zi6VarM).g());
            ui6.l.getClass();
            zr5VarE = yo8.e(ui6.m, zi6VarM, listD, false, um3Var, dj6Var);
        }
        this.A = zr5VarE;
    }

    @Override // com.aibrowser.runtime.mg1
    public final d1 y() {
        return this.s;
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.g91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final f91 s0() {
        return this;
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.g91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final pq0 s0() {
        return this;
    }

    @Override // com.aibrowser.runtime.i91
    public final h91 s0() {
        return this;
    }
}
