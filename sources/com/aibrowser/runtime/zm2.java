package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zm2 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public zm2(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zm2)) {
            return false;
        }
        zm2 zm2Var = (zm2) obj;
        return this.a == zm2Var.a && this.b == zm2Var.b && this.c == zm2Var.c && this.d == zm2Var.d;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sbQ = ps4.q("InsetsValues(left=", this.a, ", top=", this.b, ", right=");
        sbQ.append(this.c);
        sbQ.append(", bottom=");
        sbQ.append(this.d);
        sbQ.append(")");
        return sbQ.toString();
    }
}
