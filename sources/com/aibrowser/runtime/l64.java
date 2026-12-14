package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l64 {
    public final int a;
    public final int b;

    public /* synthetic */ l64(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public void a(zr0 zr0Var, dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        eu5Var.a(zr0Var.b(0));
    }

    public t92 b(zr0 zr0Var) {
        return null;
    }

    public final String toString() {
        String strC = f35.a.b(getClass()).C();
        return strC == null ? "" : strC;
    }

    public l64(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
