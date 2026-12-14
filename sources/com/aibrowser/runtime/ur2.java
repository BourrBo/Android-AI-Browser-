package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ur2 extends as2 implements fz2, ez2 {
    public final b73 m;
    public final b73 n;
    public final vr2 o;

    public ur2(vr2 vr2Var) {
        bs2 bs2Var = new bs2(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.m = hw2.t(fc3Var, bs2Var);
        this.n = hw2.t(fc3Var, new bs2(this, (byte) 1));
        this.o = vr2Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws mi2 {
        ((ur2) this.o.t.getValue()).T(obj);
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.sz2
    public final yz2 S() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.as2
    public final ds2 U() {
        return this.o;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ur2) {
            return qp2.o(this.o, ((ur2) obj).o);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.ey2
    public final List g() {
        return is0.U0(this.o.g(), this.m.getValue());
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return "<set-" + this.o.getName() + '>';
    }

    public final int hashCode() {
        return this.o.hashCode();
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        a03 a03Var = by5.a;
        return by5.e;
    }

    @Override // com.aibrowser.runtime.s25, com.aibrowser.runtime.r25
    public final List r() {
        return is0.U0(this.o.r(), this.m.getValue());
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return (jk0) this.n.getValue();
    }

    public final String toString() {
        return "setter of " + this.o;
    }
}
