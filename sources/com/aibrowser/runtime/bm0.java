package com.aibrowser.runtime;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bm0 implements am0 {
    public final zj6 k;
    public wy3 l;

    public bm0(zj6 zj6Var) {
        zj6Var.getClass();
        this.k = zj6Var;
        zj6Var.a();
    }

    @Override // com.aibrowser.runtime.zi6
    public final pq0 A() {
        return null;
    }

    @Override // com.aibrowser.runtime.zi6
    public final boolean F() {
        return false;
    }

    @Override // com.aibrowser.runtime.am0
    public final zj6 K() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.zi6
    public final Collection d() {
        zj6 zj6Var = this.k;
        s43 s43VarB = zj6Var.a() == yp6.o ? zj6Var.b() : f().p();
        s43VarB.getClass();
        return qp2.V(s43VarB);
    }

    @Override // com.aibrowser.runtime.zi6
    public final y23 f() {
        y23 y23VarF = this.k.b().o0().f();
        y23VarF.getClass();
        return y23VarF;
    }

    @Override // com.aibrowser.runtime.zi6
    public final List g() {
        return lq1.k;
    }

    public final String toString() {
        return "CapturedTypeConstructor(" + this.k + ')';
    }
}
