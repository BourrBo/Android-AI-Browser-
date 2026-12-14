package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k73 extends fo2 {
    public static final xv0 e = new xv0((byte) 21);
    public final z73 b = new z73(this);
    public final ht3 c = new ht3();
    public boolean d;

    public k73(k82 k82Var) {
        k82Var.A(this);
    }

    public static void M(k73 k73Var, xn5 xn5Var, mv0 mv0Var, int i) {
        if ((i & 2) != 0) {
            xn5Var = null;
        }
        k73Var.c.a(1, new i73(null, xn5Var != null ? new j73(xn5Var, (byte) 0) : e, new t4((byte) 28), new mv0(-291643851, true, new eh(mv0Var, (byte) 2))));
        if (xn5Var != null) {
            k73Var.d = true;
        }
    }

    @Override // com.aibrowser.runtime.fo2
    public final ht3 t() {
        return this.c;
    }
}
