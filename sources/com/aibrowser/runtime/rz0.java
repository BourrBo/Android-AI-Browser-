package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rz0 {
    public final Object a;

    public rz0(Object obj) {
        this.a = obj;
    }

    public s43 a(xq3 xq3Var) {
        xq3Var.getClass();
        return ((jn) this.a).getType();
    }

    public Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Object objB = b();
        rz0 rz0Var = obj instanceof rz0 ? (rz0) obj : null;
        return qp2.o(objB, rz0Var != null ? rz0Var.b() : null);
    }

    public final int hashCode() {
        Object objB = b();
        if (objB != null) {
            return objB.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(b());
    }
}
