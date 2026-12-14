package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ce2 {
    public static final xf0 d;
    public static final xf0 e;
    public static final xf0 f;
    public static final xf0 g;
    public static final xf0 h;
    public static final xf0 i;
    public final xf0 a;
    public final xf0 b;
    public final int c;

    static {
        xf0 xf0Var = xf0.n;
        d = pc2.h(":");
        e = pc2.h(":status");
        f = pc2.h(":method");
        g = pc2.h(":path");
        h = pc2.h(":scheme");
        i = pc2.h(":authority");
    }

    public ce2(xf0 xf0Var, xf0 xf0Var2) {
        xf0Var.getClass();
        xf0Var2.getClass();
        this.a = xf0Var;
        this.b = xf0Var2;
        this.c = xf0Var2.d() + xf0Var.d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ce2)) {
            return false;
        }
        ce2 ce2Var = (ce2) obj;
        return qp2.o(this.a, ce2Var.a) && qp2.o(this.b, ce2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.s() + ": " + this.b.s();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ce2(String str, String str2) {
        this(pc2.h(str), pc2.h(str2));
        xf0 xf0Var = xf0.n;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ce2(xf0 xf0Var, String str) {
        this(xf0Var, pc2.h(str));
        xf0Var.getClass();
        str.getClass();
        xf0 xf0Var2 = xf0.n;
    }
}
