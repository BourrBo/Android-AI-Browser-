package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zn2 {
    public static final zn2 e = new zn2(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public zn2(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final long a() {
        return (((long) ((b() / 2) + this.b)) & 4294967295L) | (((long) ((c() / 2) + this.a)) << 32);
    }

    public final int b() {
        return this.d - this.b;
    }

    public final int c() {
        return this.c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zn2)) {
            return false;
        }
        zn2 zn2Var = (zn2) obj;
        return this.a == zn2Var.a && this.b == zn2Var.b && this.c == zn2Var.c && this.d == zn2Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ps4.b(this.c, ps4.b(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbQ = ps4.q("IntRect.fromLTRB(", this.a, ", ", this.b, ", ");
        sbQ.append(this.c);
        sbQ.append(", ");
        sbQ.append(this.d);
        sbQ.append(")");
        return sbQ.toString();
    }
}
