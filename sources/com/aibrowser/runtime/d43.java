package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d43 extends c43 implements tz2 {
    public final b73 m = hw2.t(fc3.k, new nz2(this, 6));

    @Override // com.aibrowser.runtime.c43
    public final m23 U() {
        return V().p.c;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d43) && qp2.o(V(), ((d43) obj).V());
    }

    @Override // com.aibrowser.runtime.ey2
    public final List g() {
        return V().g();
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return l8.j(new StringBuilder("<get-"), V().p.b, '>');
    }

    public final int hashCode() {
        return V().hashCode();
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        return V().k();
    }

    @Override // com.aibrowser.runtime.s25, com.aibrowser.runtime.r25
    public final List r() {
        return V().r();
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return (jk0) this.m.getValue();
    }

    public final String toString() {
        return "getter of " + V();
    }
}
