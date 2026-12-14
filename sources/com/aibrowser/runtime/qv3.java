package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qv3 extends hq2 {
    public final pv3 a;

    public qv3(pv3 pv3Var) {
        this.a = pv3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qv3.class != obj.getClass()) {
            return false;
        }
        return qp2.o(this.a, ((qv3) obj).a);
    }

    public final int hashCode() {
        pv3 pv3Var = this.a;
        if (pv3Var != null) {
            return pv3Var.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "NavBackStackEntryInfo(visibleEntry=" + this.a + ")";
    }
}
