package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hh3 {
    public final List a;
    public final vc0 b;

    public hh3(List list, vc0 vc0Var) {
        list.getClass();
        vc0Var.getClass();
        this.a = list;
        this.b = vc0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hh3)) {
            return false;
        }
        hh3 hh3Var = (hh3) obj;
        return qp2.o(this.a, hh3Var.a) && qp2.o(this.b, hh3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LocalSources(recent=" + this.a + ", session=" + this.b + ")";
    }
}
