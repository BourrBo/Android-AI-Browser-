package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h23 {
    public final gy2 a;

    public h23(gy2 gy2Var) {
        gy2Var.getClass();
        this.a = gy2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h23) {
            return qp2.o(this.a, ((h23) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return hw2.m(this.a).getName();
    }
}
