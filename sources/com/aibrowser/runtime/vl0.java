package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vl0 extends v0 implements em0 {
    public final a03 l;
    public final wl0 m;
    public final boolean n;

    public vl0(a03 a03Var, wl0 wl0Var, boolean z) {
        super(ul0.r);
        this.l = a03Var;
        this.m = wl0Var;
        this.n = z;
    }

    @Override // com.aibrowser.runtime.a03
    public final List I() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.a03
    public final vy2 J() {
        return null;
    }

    @Override // com.aibrowser.runtime.v0
    public final v0 S(boolean z) {
        return z == this.n ? this : new vl0(this.l, this.m, z);
    }

    @Override // com.aibrowser.runtime.v0
    public final boolean equals(Object obj) {
        if (!(obj instanceof vl0)) {
            return false;
        }
        vl0 vl0Var = (vl0) obj;
        return qp2.o(this.l, vl0Var.l) && this.m == vl0Var.m && this.n == vl0Var.n;
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.v0
    public final int hashCode() {
        a03 a03Var = this.l;
        int iHashCode = a03Var != null ? a03Var.hashCode() : 0;
        return Boolean.hashCode(this.n) + ((this.m.hashCode() + (iHashCode * 31)) * 31);
    }

    @Override // com.aibrowser.runtime.v0
    public final String toString() {
        return this.m.toString();
    }

    @Override // com.aibrowser.runtime.a03
    public final boolean z() {
        return this.n;
    }
}
