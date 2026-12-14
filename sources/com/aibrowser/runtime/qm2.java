package com.aibrowser.runtime;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qm2 {
    public static final qm2 e = new qm2(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public qm2(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static qm2 a(qm2 qm2Var, qm2 qm2Var2) {
        return b(Math.max(qm2Var.a, qm2Var2.a), Math.max(qm2Var.b, qm2Var2.b), Math.max(qm2Var.c, qm2Var2.c), Math.max(qm2Var.d, qm2Var2.d));
    }

    public static qm2 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new qm2(i, i2, i3, i4);
    }

    public static qm2 c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return nl8.a(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qm2.class != obj.getClass()) {
            return false;
        }
        qm2 qm2Var = (qm2) obj;
        return this.d == qm2Var.d && this.a == qm2Var.a && this.c == qm2Var.c && this.b == qm2Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
