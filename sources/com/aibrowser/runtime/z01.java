package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z01 {
    public final z72 a;
    public final k82 b;
    public final k82 c;
    public final k82 d;
    public final k82 e;
    public final k82 f;
    public final o82 g;

    public z01(z72 z72Var, k82 k82Var, k82 k82Var2, k82 k82Var3, k82 k82Var4, k82 k82Var5, o82 o82Var) {
        z72Var.getClass();
        k82Var.getClass();
        k82Var2.getClass();
        k82Var3.getClass();
        k82Var4.getClass();
        k82Var5.getClass();
        o82Var.getClass();
        this.a = z72Var;
        this.b = k82Var;
        this.c = k82Var2;
        this.d = k82Var3;
        this.e = k82Var4;
        this.f = k82Var5;
        this.g = o82Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z01)) {
            return false;
        }
        z01 z01Var = (z01) obj;
        return qp2.o(this.a, z01Var.a) && qp2.o(this.b, z01Var.b) && qp2.o(this.c, z01Var.c) && qp2.o(this.d, z01Var.d) && qp2.o(this.e, z01Var.e) && qp2.o(this.f, z01Var.f) && qp2.o(this.g, z01Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + l8.c(l8.c(l8.c(l8.c(l8.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        return "ContextMenuActions(onDismiss=" + this.a + ", onOpenStandard=" + this.b + ", onOpenPrivate=" + this.c + ", onOpenExternal=" + this.d + ", onDownload=" + this.e + ", onCopy=" + this.f + ", onShare=" + this.g + ")";
    }
}
