package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zj6 implements ti6 {
    public yp6 a() {
        return yp6.o;
    }

    public abstract s43 b();

    public boolean c() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj6)) {
            return false;
        }
        zj6 zj6Var = (zj6) obj;
        return c() == zj6Var.c() && a() == zj6Var.a() && b().equals(zj6Var.b());
    }

    public final int hashCode() {
        int iHashCode = a().hashCode();
        if (lk6.l(b())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (c() ? 17 : b().hashCode());
    }

    public final String toString() {
        if (c()) {
            return "*";
        }
        if (a() == yp6.m) {
            return b().toString();
        }
        return a() + " " + b();
    }

    public zj6 d(x43 x43Var) {
        return this;
    }
}
