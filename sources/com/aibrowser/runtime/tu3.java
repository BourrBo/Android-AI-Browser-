package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tu3 {
    public final qu3 a;
    public final bt2 b;

    public tu3(qu3 qu3Var, bt2 bt2Var) {
        this.a = qu3Var;
        this.b = bt2Var;
    }

    public final boolean a(tu3 tu3Var) {
        return this.a.compareTo(tu3Var.a) >= 0;
    }

    public final void b() {
        this.b.a(new s02("Mutation interrupted"));
    }
}
