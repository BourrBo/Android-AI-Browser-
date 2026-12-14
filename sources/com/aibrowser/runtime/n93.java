package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class n93 {
    public final int a;
    public final int b;

    public n93(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (!(i >= 0)) {
            ul2.a("negative start index");
        }
        if (i2 >= i) {
            return;
        }
        ul2.a("end index greater than start");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n93)) {
            return false;
        }
        n93 n93Var = (n93) obj;
        return this.a == n93Var.a && this.b == n93Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return ps4.j("Interval(start=", this.a, ", end=", this.b, ")");
    }
}
