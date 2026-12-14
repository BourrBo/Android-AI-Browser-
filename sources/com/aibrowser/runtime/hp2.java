package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hp2 {
    public final int a;
    public final int b;
    public final t93 c;

    public hp2(int i, int i2, t93 t93Var) {
        this.a = i;
        this.b = i2;
        this.c = t93Var;
        if (i < 0) {
            ul2.a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        ul2.a("size should be > 0");
    }
}
