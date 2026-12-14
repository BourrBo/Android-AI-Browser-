package com.aibrowser.runtime;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wy3 implements am0 {
    public final zj6 k;
    public z72 l;
    public final wy3 m;
    public final tj6 n;
    public final b73 o;

    public wy3(zj6 zj6Var, z72 z72Var, wy3 wy3Var, tj6 tj6Var) {
        zj6Var.getClass();
        this.k = zj6Var;
        this.l = z72Var;
        this.m = wy3Var;
        this.n = tj6Var;
        this.o = hw2.t(fc3.k, new nz2(this, (byte) 10));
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
        List list = (List) this.o.getValue();
        return list == null ? lq1.k : list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!wy3.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        wy3 wy3Var = (wy3) obj;
        wy3 wy3Var2 = this.m;
        if (wy3Var2 != null) {
            this = wy3Var2;
        }
        wy3 wy3Var3 = wy3Var.m;
        if (wy3Var3 != null) {
            obj = wy3Var3;
        }
        return this == obj;
    }

    @Override // com.aibrowser.runtime.zi6
    public final y23 f() {
        s43 s43VarB = this.k.b();
        s43VarB.getClass();
        return u98.e(s43VarB);
    }

    @Override // com.aibrowser.runtime.zi6
    public final List g() {
        return lq1.k;
    }

    public final int hashCode() {
        wy3 wy3Var = this.m;
        return wy3Var != null ? wy3Var.hashCode() : super.hashCode();
    }

    public final String toString() {
        return "CapturedType(" + this.k + ')';
    }

    public /* synthetic */ wy3(zj6 zj6Var, cg1 cg1Var, tj6 tj6Var, int i) {
        this(zj6Var, (i & 2) != 0 ? null : cg1Var, (wy3) null, (i & 8) != 0 ? null : tj6Var);
    }
}
