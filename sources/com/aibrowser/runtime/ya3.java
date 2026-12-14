package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ya3 extends fo2 {
    public final ht3 b = new ht3();

    public ya3(k82 k82Var) {
        k82Var.A(this);
    }

    public static void M(ya3 ya3Var, p82 p82Var) {
        ya3Var.b.a(1, new xa3(null, new t4((byte) 28), new mv0(-857469575, true, new i6(p82Var, (byte) 5))));
    }

    public final void N(int i, k82 k82Var, k82 k82Var2, mv0 mv0Var) {
        this.b.a(i, new xa3(k82Var, k82Var2, mv0Var));
    }

    @Override // com.aibrowser.runtime.fo2
    public final ht3 t() {
        return this.b;
    }
}
