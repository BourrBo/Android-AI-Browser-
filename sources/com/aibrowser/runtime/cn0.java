package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cn0 {
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;

    public cn0(boolean z, int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cn0)) {
            return false;
        }
        cn0 cn0Var = (cn0) obj;
        return this.a == cn0Var.a && this.b == cn0Var.b && this.c == cn0Var.c && this.d == cn0Var.d && this.e == cn0Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ps4.b(this.d, ps4.b(this.c, ps4.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        boolean z = this.e;
        StringBuilder sbQ = ps4.q("Change(preStart=", i, ", preEnd=", i2, ", originalStart=");
        sbQ.append(i3);
        sbQ.append(", originalEnd=");
        sbQ.append(i4);
        sbQ.append(", isFromHardwareSource=");
        sbQ.append(z);
        sbQ.append(")");
        return sbQ.toString();
    }
}
