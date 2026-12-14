package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r53 {
    public final int a;
    public final int b;
    public final boolean c;

    public r53(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r53)) {
            return false;
        }
        r53 r53Var = (r53) obj;
        return this.a == r53Var.a && this.b == r53Var.b && this.c == r53Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ps4.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbQ = ps4.q("BidiRun(start=", this.a, ", end=", this.b, ", isRtl=");
        sbQ.append(this.c);
        sbQ.append(")");
        return sbQ.toString();
    }
}
