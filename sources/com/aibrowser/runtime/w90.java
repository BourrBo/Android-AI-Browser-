package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w90 {
    public final g84 a;
    public final g84 b;
    public final g84 c;
    public final j84 d;

    public w90(g84 g84Var, g84 g84Var2, g84 g84Var3, j84 j84Var) {
        g84Var.getClass();
        g84Var2.getClass();
        g84Var3.getClass();
        j84Var.getClass();
        this.a = g84Var;
        this.b = g84Var2;
        this.c = g84Var3;
        this.d = j84Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w90)) {
            return false;
        }
        w90 w90Var = (w90) obj;
        return qp2.o(this.a, w90Var.a) && qp2.o(this.b, w90Var.b) && qp2.o(this.c, w90Var.c) && qp2.o(this.d, w90Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "BrowserFileLaunchers(files=" + this.a + ", camera=" + this.b + ", cameraPermission=" + this.c + ", operation=" + this.d + ")";
    }
}
