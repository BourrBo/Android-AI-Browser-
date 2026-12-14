package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fq4 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final short f;

    public fq4(boolean z, gj5 gj5Var, boolean z2, boolean z3, int i) {
        zn1 zn1Var = uh.a;
        int i2 = !z ? 262152 : 262144;
        i2 = gj5Var == gj5.l ? i2 | 8192 : i2;
        i2 = z3 ? i2 : i2 | 512;
        boolean z4 = gj5Var == gj5.k;
        this.a = i2;
        this.b = z4;
        this.c = true;
        this.d = true;
        this.e = z2;
        this.f = (short) 1002;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq4)) {
            return false;
        }
        fq4 fq4Var = (fq4) obj;
        return this.a == fq4Var.a && this.b == fq4Var.b && this.c == fq4Var.c && this.d == fq4Var.d && this.e == fq4Var.e && this.f == fq4Var.f;
    }

    public final int hashCode() {
        return (gt2.f(gt2.f(gt2.f(gt2.f(gt2.f(this.a * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, false) + this.f) * 31;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public fq4(int i, int i2) {
        gj5 gj5Var;
        boolean z = (i & 1) == 0;
        if ((i & 8) != 0) {
            gj5Var = gj5.k;
        } else {
            gj5Var = gj5.l;
        }
        this(z, gj5Var, true, (i & 32) != 0, 0);
    }

    public fq4(boolean z) {
        this(z, gj5.k, true, true, 0);
    }
}
