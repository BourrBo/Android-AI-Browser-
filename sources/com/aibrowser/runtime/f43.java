package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f43 extends c43 implements ez2 {
    public final b73 m;
    public final b73 n;

    public f43() {
        e43 e43Var = new e43(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.m = hw2.t(fc3Var, e43Var);
        this.n = hw2.t(fc3Var, new e43(this, (byte) 1));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f43) && qp2.o(V(), ((f43) obj).V());
    }

    @Override // com.aibrowser.runtime.ey2
    public final List g() {
        return is0.U0(V().g(), this.m.getValue());
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return l8.j(new StringBuilder("<set-"), V().p.b, '>');
    }

    public final int hashCode() {
        return V().hashCode();
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        a03 a03Var = by5.a;
        return by5.e;
    }

    @Override // com.aibrowser.runtime.s25, com.aibrowser.runtime.r25
    public final List r() {
        return is0.U0(V().r(), this.m.getValue());
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return (jk0) this.n.getValue();
    }

    public final String toString() {
        return "setter of " + V();
    }
}
