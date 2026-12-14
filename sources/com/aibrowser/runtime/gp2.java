package com.aibrowser.runtime;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gp2 implements zi6, aj6 {
    public s43 k;
    public final LinkedHashSet l;
    public final int m;

    public gp2(AbstractCollection abstractCollection) {
        abstractCollection.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(abstractCollection);
        this.l = linkedHashSet;
        this.m = linkedHashSet.hashCode();
    }

    @Override // com.aibrowser.runtime.zi6
    public final pq0 A() {
        return null;
    }

    @Override // com.aibrowser.runtime.zi6
    public final boolean F() {
        return false;
    }

    public final zr5 a() {
        ui6.l.getClass();
        return yo8.e(ui6.m, this, lq1.k, false, j98.a("member scope for intersection type", this.l), new m(this, (byte) 15));
    }

    public final String b(k82 k82Var) {
        k82Var.getClass();
        return is0.L0(is0.d1(this.l, new ix1(k82Var, (byte) 2)), " & ", "{", "}", new fp2(k82Var, (byte) 0), 24);
    }

    @Override // com.aibrowser.runtime.zi6
    public final Collection d() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gp2)) {
            return false;
        }
        return this.l.equals(((gp2) obj).l);
    }

    @Override // com.aibrowser.runtime.zi6
    public final y23 f() {
        y23 y23VarF = ((s43) this.l.iterator().next()).o0().f();
        y23VarF.getClass();
        return y23VarF;
    }

    @Override // com.aibrowser.runtime.zi6
    public final List g() {
        return lq1.k;
    }

    public final int hashCode() {
        return this.m;
    }

    public final String toString() {
        return b(lf1.v);
    }
}
