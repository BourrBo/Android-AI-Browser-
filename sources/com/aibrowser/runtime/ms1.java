package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ms1 {
    public final k82 a;
    public final k82 b;
    public final rk1 c;
    public final k82 d;
    public final k82 e;

    public ms1(k82 k82Var, k82 k82Var2, rk1 rk1Var, k82 k82Var3, k82 k82Var4) {
        k82Var.getClass();
        k82Var2.getClass();
        k82Var4.getClass();
        this.a = k82Var;
        this.b = k82Var2;
        this.c = rk1Var;
        this.d = k82Var3;
        this.e = k82Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ms1) {
            ms1 ms1Var = (ms1) obj;
            if (qp2.o(this.a, ms1Var.a) && qp2.o(this.b, ms1Var.b) && this.c == ms1Var.c && this.d.equals(ms1Var.d) && qp2.o(this.e, ms1Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + l8.c((this.c.hashCode() + l8.c(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d);
    }

    public final String toString() {
        return "EngineEventCallbacks(onExternalNavigation=" + this.a + ", onContextMenu=" + this.b + ", onFileChooser=" + this.c + ", onOpenPdf=" + this.d + ", onShowFullscreen=" + this.e + ")";
    }
}
